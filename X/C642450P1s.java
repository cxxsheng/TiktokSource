package X;

import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.config.LIVE_LINK_SDK_ENABLE_FRAME_BUFFER_POOL;
import com.bytedance.android.livesdk.config.LIVE_LINK_SDK_ENABLE_TEXTURE_BUFFER_POOL;
import com.bytedance.android.livesdk.config.MULTI_LINK_AV_MONITOR_LOG_CONFIG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.livelink.kmp.impl.base.thread.ThreadManager;
import com.bytedance.live.livelink.kmp.impl.core.instance.LiveLinkService;
import com.bytedance.live.livelink.kmp.impl.core.sei.AndroidSeiManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.filter.IFilterManager;
import com.ss.avframework.livestreamv2.utils.ZlibCompressUtils;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.ALambdaS191S1100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0P1s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642450P1s implements InterfaceC630700Ohl, IFilterManager.FindContourListener {
    public final LiveLinkService LIZIZ;
    public final LiveCore LIZJ;
    public InterfaceC631650OjI LIZLLL;

    @Override // X.InterfaceC630700Ohl
    public final void dispose() {
        IFilterManager videoFilterMgr;
        C0P9S.LIZJ("AndroidInteractEngine", "dispose");
        LiveCore liveCore = this.LIZJ;
        if (liveCore != null && (videoFilterMgr = liveCore.getVideoFilterMgr()) != null) {
            videoFilterMgr.setFindContourListener(null);
        }
        LiveLinkService liveLinkService = this.LIZIZ;
        liveLinkService.getClass();
        ThreadManager threadManager = liveLinkService.LIZJ;
        if (threadManager != null) {
            threadManager.LIZIZ(0L, "LiveLinkService release", new ALambdaS191S1100000_15(liveLinkService, "AndroidInteractEngine dispose", 13));
        }
    }

    @Override // X.InterfaceC630700Ohl
    public final void LIZ(C644960PBj c644960PBj) {
        this.LIZLLL = c644960PBj;
    }

    public static C0P1M LIZIZ(C641020OyP c641020OyP) {
        C0P1M c0p1m = new C0P1M();
        c0p1m.LIZ = new C0P32(c641020OyP);
        Boolean value = LIVE_LINK_SDK_ENABLE_TEXTURE_BUFFER_POOL.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "LIVE_LINK_SDK_ENABLE_TEXTURE_BUFFER_POOL.value");
        c0p1m.LIZIZ = value.booleanValue();
        Boolean value2 = LIVE_LINK_SDK_ENABLE_FRAME_BUFFER_POOL.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "LIVE_LINK_SDK_ENABLE_FRAME_BUFFER_POOL.value");
        c0p1m.LIZJ = value2.booleanValue();
        MULTI_LINK_AV_MONITOR_LOG_CONFIG multi_link_av_monitor_log_config = MULTI_LINK_AV_MONITOR_LOG_CONFIG.INSTANCE;
        if (multi_link_av_monitor_log_config.getValue().enable) {
            c641020OyP.LJJLIIIJLJLI = true;
            c641020OyP.LJJLIIIJLLLLLLLZ = multi_link_av_monitor_log_config.getValue().stackTraceDepth;
        }
        return c0p1m;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0053  */
    /* JADX WARN: Type inference failed for: r0v31, types: [X.0P1P] */
    @Override // X.InterfaceC630700Ohl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.livelinksdk.Client LJLJJL(X.C641020OyP r16) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C642450P1s.LJLJJL(X.0OyP):com.bytedance.android.livelinksdk.Client");
    }

    public C642450P1s(LiveLinkService service, LiveCore liveCore) {
        IFilterManager videoFilterMgr;
        Intrinsics.checkNotNullParameter(service, "service");
        this.LIZIZ = service;
        this.LIZJ = liveCore;
        if (liveCore != null && (videoFilterMgr = liveCore.getVideoFilterMgr()) != null) {
            videoFilterMgr.setFindContourListener(this);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager.FindContourListener
    public final void onSendFindContourSei(ByteBuffer byteBuffer, long j, int i) throws JSONException {
        AndroidSeiManager androidSeiManager;
        if (byteBuffer != null) {
            if (i != 1) {
                if (i == 2 && (androidSeiManager = this.LIZIZ.LJIIIZ) != null) {
                    androidSeiManager.LIZJ(byteBuffer, "contour_info");
                    return;
                }
                return;
            }
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            byteBuffer.position(0);
            String strBytesToHexString = ZlibCompressUtils.bytesToHexString(bArr);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("data", strBytesToHexString);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.co.ins3.AndroidInteractEngine", "osenfincon45sei", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            AndroidSeiManager androidSeiManager2 = this.LIZIZ.LJIIIZ;
            if (androidSeiManager2 == null) {
                return;
            }
            androidSeiManager2.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "contour_info");
        }
    }
}
