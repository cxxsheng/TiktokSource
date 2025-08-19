package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.service.plug.rtc.bytertc.RxScreenCaptureMainProcessService;
import com.bytedance.bdp.serviceapi.hostimpl.rtc.BdpRtcService;
import com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcNativeLibraryLoader;
import com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideo;
import com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcVideoEventHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.bytertc.base.media.screen.RXScreenCaptureService;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.data.EngineConfig;
import com.ss.bytertc.engine.loader.RTCNativeLibraryLoader;
import org.json.JSONObject;

/* renamed from: X.0xY2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1827510xY2 implements BdpRtcService {
    public C1827500xY1 a;
    public IBdpRtcNativeLibraryLoader b;
    public BdpRtcService.RtcVideoReleaseListener c;
    public String d;

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.BdpRtcService
    public final boolean isFeatureSupport() {
        return true;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.BdpRtcService
    public final void releaseRtcVideo() {
        C1827500xY1 c1827500xY1 = this.a;
        if (c1827500xY1 != null) {
            c1827500xY1.destroy();
            this.a = null;
            BdpRtcService.RtcVideoReleaseListener rtcVideoReleaseListener = this.c;
            if (rtcVideoReleaseListener != null) {
                rtcVideoReleaseListener.onRelease(this.d);
            }
            this.c = null;
            this.d = null;
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.BdpRtcService
    public final void setRtcNativeLibraryLoader(IBdpRtcNativeLibraryLoader iBdpRtcNativeLibraryLoader) {
        this.b = iBdpRtcNativeLibraryLoader;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.BdpRtcService
    public final void subscribeRtcVideoRelease(BdpRtcService.RtcVideoReleaseListener rtcVideoReleaseListener) {
        this.c = rtcVideoReleaseListener;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.BdpRtcService
    public final void startRtcScreenCaptureService(Activity activity, Intent intent) {
        Intent intent2 = new Intent();
        if (Build.VERSION.SDK_INT > 28) {
            intent2.putExtra("largei", R.drawable.__res_0x7f08002e);
            intent2.putExtra("largei", R.drawable.__res_0x7f08002e);
            intent2.putExtra("activity", activity.getClass().getName());
            intent2.putExtra("contentText", activity.getString(R.string.__res_0x7f110c80));
            intent2.putExtra("PermissionResult", intent);
            if (ProcessUtil.isMiniAppProcess(activity)) {
                activity.startForegroundService(RXScreenCaptureService.getServiceIntent(activity, 0, intent2));
            } else {
                activity.startForegroundService(RxScreenCaptureMainProcessService.LJIIIIZZ(activity, intent2));
            }
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.BdpRtcService
    public final synchronized IBdpRtcVideo createRtcVideo(Context context, String str, IBdpRtcVideoEventHandler iBdpRtcVideoEventHandler, JSONObject jSONObject) {
        String str2 = this.d;
        if (str2 != null && !str2.equals(str)) {
            releaseRtcVideo();
        }
        if (this.a == null) {
            if (this.b != null) {
                RTCEngine.setRtcNativeLibraryLoader(new RTCNativeLibraryLoader() { // from class: X.0xY3
                    @Override // com.ss.bytertc.engine.loader.RTCNativeLibraryLoader
                    public final boolean load(String str3) {
                        return this.LIZ.b.load(RTCEngine.class.getClassLoader(), str3);
                    }
                });
            }
            EngineConfig engineConfig = new EngineConfig();
            engineConfig.context = context;
            engineConfig.appID = str;
            engineConfig.parameters = jSONObject;
            RTCEngine rTCEngineCreateRTCEngine = RTCEngine.createRTCEngine(engineConfig, null);
            if (rTCEngineCreateRTCEngine == null) {
                return null;
            }
            this.a = new C1827500xY1(rTCEngineCreateRTCEngine);
        }
        this.d = str;
        this.a.clearVideoEventHandler();
        this.a.addVideoEventHandler(iBdpRtcVideoEventHandler);
        return this.a;
    }
}
