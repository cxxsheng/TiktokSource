package X;

import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.19zS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class RunnableC21761919zS implements Runnable {
    public CallbackRunnable _d_p;
    public long a;
    public volatile boolean b = true;
    public long c;
    public String d;
    public final /* synthetic */ C21762019zT e;

    @Override // java.lang.Runnable
    public final void run() {
        Object bpeaCert;
        String str;
        if (!BDLocationConfig.isRestrictedModeOn() && !LocationUtil.checkBackground()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BDLocation_LocationScheduler_pollupload:ControllerTask intervalMs:");
            sb.append(this.c);
            sb.append("---currentTimeMs:");
            sb.append(jCurrentTimeMillis);
            sb.append("---lastScheduleTimeMs:");
            sb.append(this.a);
            Logger.i(StringBuilderCache.release(sb));
            if (jCurrentTimeMillis - this.a < this.c) {
                Logger.i("BDLocation_LocationScheduler_pollupload:ControllerTask is exception");
                QmiHandler.removeCallbacksAndMessages2(this.e.LIZJ, null);
            }
            if (!this.b) {
                String str2 = this.d;
                synchronized (this) {
                    if (System.currentTimeMillis() - C21762019zT.LJFF < 55000) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("BDLocation_UploadScheduleController_pollupload lastUploadTime:");
                        sb2.append(C21762019zT.LJFF);
                        Logger.i(StringBuilderCache.release(sb2));
                    } else {
                        C21762019zT.LJFF = System.currentTimeMillis();
                        if (BDLocationConfig.isUpload() && BDLocationConfig.isPollingUpload() && !BDLocationConfig.isRestrictedModeOn()) {
                            try {
                                if (!BDLocationConfig.isUploadLocation()) {
                                    Logger.i("BDLocation_UploadScheduleController_pollupload:uploadDeviceStatus1");
                                    LocationUtil.uploadDeviceStatus("bdlocation_upload_internal_polling", 0);
                                } else if (LocationUtil.isLocationEnabled() && LocationUtil.needLocate()) {
                                    Logger.i("BDLocation_UploadScheduleController_pollupload:getLocationAsync");
                                    if ("network_change_cert".equals(str2)) {
                                        bpeaCert = BDLocationConfig.getBpeaCert("network_change_cert");
                                        str = "bdlocation_upload_network_change";
                                    } else {
                                        bpeaCert = BDLocationConfig.getBpeaCert("poll_cert");
                                        str = "bdlocation_upload_internal_polling";
                                    }
                                    C21762219zV.LIZJ(str, bpeaCert);
                                } else {
                                    Logger.i("BDLocation_UploadScheduleController_pollupload:uploadDeviceStatus2 no Permission");
                                    LocationUtil.uploadDeviceStatus("bdlocation_upload_internal_polling", 0);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.bdl2.col.PollingUploadManager$ControllerTask", "requestUploadLocation", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("BDLocation_UploadScheduleController_pollupload:");
                                sb3.append(e.getMessage());
                                Logger.e(StringBuilderCache.release(sb3));
                            }
                        } else {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(":---isPollingUpload:");
                            sb4.append(BDLocationConfig.isPollingUpload());
                            Logger.i(StringBuilderCache.release(sb4));
                        }
                    }
                }
                this.d = "";
                this.a = jCurrentTimeMillis;
            }
            this.b = false;
            long jLIZIZ = this.e.LIZIZ();
            this.c = jLIZIZ;
            this.e.LIZJ.postDelayed(this, jLIZIZ);
            return;
        }
        Logger.i("BDLocation_LocationScheduler_pollupload:ControllerTask is return");
        Logger.i("BDLocation_LocationScheduler_pollupload:onCancel");
        this.b = true;
        QmiHandler.removeCallbacksAndMessages2(this.e.LIZJ, null);
    }

    public RunnableC21761919zS(C21762019zT c21762019zT) {
        this.e = c21762019zT;
        this.c = c21762019zT.LIZIZ();
    }
}
