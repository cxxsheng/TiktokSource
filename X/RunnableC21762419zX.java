package X;

import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.callback.LightLocationCallback;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.monitor.LocationMonitor;
import com.bytedance.bdlocation.network.model.LocationUploadExtra;
import com.bytedance.bdlocation.network.response.LocationResp;
import com.bytedance.bdlocation.notification.SubmitNotification;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;

/* renamed from: X.19zX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class RunnableC21762419zX implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Object a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ long e;
    public final /* synthetic */ C21761319zM f;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        try {
            LocationUtil.checkBpeaCertNull("getLightLocation", this.a);
            LocationUploadExtra locationUploadExtra = new LocationUploadExtra();
            if (this.f.LIZIZ(this.a)) {
                this.f.LJI.checkAndTranslateCert(this.a, "getLightLocation");
                locationUploadExtra.setUploadSource(this.f.LJI.getBpeaToken(this.a));
            } else {
                locationUploadExtra.setUploadSource(this.b);
            }
            locationUploadExtra.setStartLocationTime(this.c);
            LocationUtil.startLightLocationUpload(this.d, locationUploadExtra, this.a, new LightLocationCallback() { // from class: X.19zY
                @Override // com.bytedance.bdlocation.callback.LightLocationCallback
                public final void onError(String str, String str2) throws JSONException {
                    boolean z;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getLightLocation parseLocInfoRsp:");
                    sb.append(str2);
                    sb.append("--code:");
                    sb.append(str);
                    Logger.i(StringBuilderCache.release(sb));
                    if ("128".equals(str) && BDLocationConfig.enableLightLocationNewPolicy()) {
                        SubmitNotification.getInstance().executeLightLocationSubmitNotification();
                        z = true;
                    } else {
                        z = false;
                    }
                    LocationMonitor.doLightLocationError(str, str2, this.LIZ.d, z);
                }

                @Override // com.bytedance.bdlocation.callback.LightLocationCallback
                public final void onSuccess(LocationResp locationResp, LocationUploadExtra locationUploadExtra2) throws JSONException {
                    if (locationResp == null) {
                        LocationMonitor.doLightLocationError("120", "LocationResp is null", this.LIZ.d, false);
                        Logger.i("getLightLocation parseLocInfoRsp error : result is null");
                        return;
                    }
                    int i = locationResp.resultCode;
                    if (i != 0) {
                        LocationMonitor.doLightLocationError(String.valueOf(i), locationResp.resultMsg, this.LIZ.d, false);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getLightLocation parseLocInfoRsp error:");
                        sb.append(locationResp.toString());
                        Logger.i(StringBuilderCache.release(sb));
                        return;
                    }
                    SubmitNotification.getInstance().executeLightLocationSubmitNotification();
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ.c;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getLightLocation total Duration：");
                    sb2.append(jCurrentTimeMillis);
                    sb2.append("--geCellDuration:");
                    sb2.append(locationUploadExtra2.getCurrentStationDuration());
                    sb2.append("--submitDuration:");
                    sb2.append(locationUploadExtra2.getLightSubmitDuration());
                    sb2.append("--appColdBootToStartLocationDuration:");
                    sb2.append(this.LIZ.e);
                    Logger.i(StringBuilderCache.release(sb2));
                    LocationMonitor.doLightLocation(this.LIZ.e, jCurrentTimeMillis, locationUploadExtra2.getCurrentStationDuration(), locationUploadExtra2.getLightSubmitDuration(), true, "200", "", this.LIZ.d, true);
                }
            });
        } catch (BDLocationException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl2.se.BDLocationService$13", "ru", "com/bytedance/bdlocation/exception/BDLocationException", ProfileManager.VERSION);
            LocationMonitor.doLightLocationError(e.getCode(), e.getMessage(), this.d, false);
        }
    }

    public RunnableC21762419zX(C21761319zM c21761319zM, Object obj, String str, long j, boolean z, long j2) {
        this.f = c21761319zM;
        this.a = obj;
        this.b = str;
        this.c = j;
        this.d = z;
        this.e = j2;
    }
}
