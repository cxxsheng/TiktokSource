package X;

import android.content.Context;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0JHx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC493780JHx implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ IAppInfo a;
    public final /* synthetic */ Context b;

    public RunnableC493780JHx(Context context, IAppInfo iAppInfo) {
        this.a = iAppInfo;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String deviceId = HostAppInfoUtil.getHostInfo().getDeviceId(this.a.getAppId());
        String appId = HostAppInfoUtil.getHostInfo().getAppId();
        C483410Iqm.LIZ().getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://i.snssdk.com/ttgame/mgplatform/activity/");
        sb.append("report_jump?device_platform=android&app_id=");
        sb.append(this.a.getAppId());
        sb.append("&aid=");
        sb.append(appId);
        sb.append("&device_id=");
        sb.append(deviceId);
        BdpNetResponse bdpNetResponseLIZ = C0JI1.LIZ(this.b, StringBuilderCache.release(sb));
        if (bdpNetResponseLIZ.isSuccessful()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("reportJump request  successful ");
            sb2.append(bdpNetResponseLIZ.getCode());
            BdpLogger.i("ShareLaunchConfigHelper", StringBuilderCache.release(sb2));
            JSONObject jSONObject = new JSONObject(bdpNetResponseLIZ.stringBody());
            int iOptInt = jSONObject.optInt("status_code");
            String strOptString = jSONObject.optString("message");
            if (iOptInt != 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("reportJump request ,not ok  ");
                sb3.append(iOptInt);
                sb3.append("   message: ");
                sb3.append(strOptString);
                BdpLogger.i("ShareLaunchConfigHelper", StringBuilderCache.release(sb3));
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("reportJump  sccessful  ");
            sb4.append(iOptInt);
            sb4.append("   message: ");
            sb4.append(strOptString);
            BdpLogger.i("ShareLaunchConfigHelper", StringBuilderCache.release(sb4));
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("reportJump request fail !!");
        sb5.append(bdpNetResponseLIZ.getMessage());
        BdpLogger.i("ShareLaunchConfigHelper", StringBuilderCache.release(sb5));
    }
}
