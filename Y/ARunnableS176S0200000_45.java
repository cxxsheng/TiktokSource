package Y;

import X.AbstractC2177011A1w;
import X.C1A1R;
import X.C1A1U;
import X.C21761019zJ;
import X.C21761219zL;
import X.C21761319zM;
import X.C21761519zO;
import X.C21762219zV;
import android.content.Context;
import android.graphics.Typeface;
import android.hardware.SensorEvent;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.callback.BDLocationCallback;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.client.LocationOption;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.network.response.LocInfoRspData;
import com.bytedance.bdlocation.service.BDLocationExtrasService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public class ARunnableS176S0200000_45 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void run$3(ARunnableS176S0200000_45 aRunnableS176S0200000_45) {
        ((AbstractC2177011A1w) aRunnableS176S0200000_45.l0).lambda$callbackSuccessAsync$0((Typeface) aRunnableS176S0200000_45.l1);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS176S0200000_45 aRunnableS176S0200000_45) {
        ((C21761019zJ) aRunnableS176S0200000_45.l0).LIZ((BDLocation) aRunnableS176S0200000_45.l1);
    }

    public static final void run$1(ARunnableS176S0200000_45 aRunnableS176S0200000_45) {
        ((C21761019zJ) aRunnableS176S0200000_45.l0).LIZIZ((BDLocationException) aRunnableS176S0200000_45.l1);
    }

    public static final void run$4(ARunnableS176S0200000_45 aRunnableS176S0200000_45) {
        ((BDLocationCallback) aRunnableS176S0200000_45.l0).onLocationChanged((BDLocation) aRunnableS176S0200000_45.l1);
    }

    public static final void run$5(ARunnableS176S0200000_45 aRunnableS176S0200000_45) {
        ((BDLocationCallback) aRunnableS176S0200000_45.l0).onLocationChanged((BDLocation) aRunnableS176S0200000_45.l1);
    }

    public static final void run$6(ARunnableS176S0200000_45 aRunnableS176S0200000_45) {
        C21761219zL c21761219zL = (C21761219zL) aRunnableS176S0200000_45.l0;
        c21761219zL.LIZ.onLocationChanged((BDLocation) aRunnableS176S0200000_45.l1);
    }

    public static final void run$7(ARunnableS176S0200000_45 aRunnableS176S0200000_45) {
        ((BDLocationCallback) aRunnableS176S0200000_45.l0).onError((BDLocationException) aRunnableS176S0200000_45.l1);
    }

    public static final void run$8(ARunnableS176S0200000_45 aRunnableS176S0200000_45) {
        C21761219zL c21761219zL = (C21761219zL) aRunnableS176S0200000_45.l0;
        c21761219zL.LIZ.onError((BDLocationException) aRunnableS176S0200000_45.l1);
    }

    public static final void run$2(ARunnableS176S0200000_45 aRunnableS176S0200000_45) {
        int iRound;
        C1A1U c1a1u = (C1A1U) aRunnableS176S0200000_45.l0;
        SensorEvent sensorEvent = (SensorEvent) aRunnableS176S0200000_45.l1;
        c1a1u.getClass();
        float[] fArr = sensorEvent.values;
        float f = -fArr[0];
        float f2 = -fArr[1];
        float f3 = -fArr[2];
        if (((f * f) + (f2 * f2)) * 4.0f >= f3 * f3) {
            iRound = 90 - Math.round(((float) Math.atan2(-f2, f)) * 57.29578f);
            while (iRound >= 360) {
                iRound -= 360;
            }
            while (iRound < 0) {
                iRound += 360;
            }
        } else {
            iRound = -1;
        }
        C1A1R c1a1r = c1a1u.b;
        if (iRound != c1a1r.LIZ) {
            c1a1r.LIZ = iRound;
            c1a1r.LIZIZ(f3, iRound);
        }
    }

    public static final void run$9(ARunnableS176S0200000_45 aRunnableS176S0200000_45) {
        C21761519zO c21761519zO = (C21761519zO) aRunnableS176S0200000_45.l0;
        Context context = (Context) aRunnableS176S0200000_45.l1;
        c21761519zO.getClass();
        LocationUtil.startGetDimLocation(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("boot upload Location:");
        sb.append(BDLocationConfig.isReportLocationAtStart());
        Logger.d(StringBuilderCache.release(sb));
        if (ProfileManager.VERSION.equals(LocationUtil.allowUseLocation(true))) {
            LocInfoRspData locInfoRspDataUploadDeviceStatus = LocationUtil.uploadDeviceStatus("bdlocation_boot_upload_device_info", 0);
            if (locInfoRspDataUploadDeviceStatus != null && locInfoRspDataUploadDeviceStatus.isLocate) {
                LocationOption locationOption = new LocationOption();
                locationOption.setUploadSource("bdlocation_boot_upload_location_info");
                locationOption.setMaxCacheTime(BDLocationConfig.getUploadInterval());
                locationOption.setTriggerType(0);
                locationOption.setUpload(true);
                locationOption.setLocationTimeOutMs(30000L);
                locationOption.setLocateType(BDLocationConfig.getLocateType());
                locationOption.setBpeaCert(BDLocationConfig.getBpeaCert("coldstart_cert"));
                locationOption.setBpeaAction("getLocation");
                locationOption.setMode(BDLocationConfig.getLocationMode());
                BDLocation bDLocationLJIIJJI = C21761319zM.LJII().LJIIJJI(locationOption, null);
                C21761319zM.LJII().getClass();
                if (!C21761319zM.LIZJ(bDLocationLJIIJJI, locationOption, null, true)) {
                    C21762219zV.LIZIZ(locationOption);
                }
            }
        } else {
            LocationUtil.uploadDeviceStatus("bdlocation_boot_upload_device_info", 0);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("init extra service enable traceroute:");
        sb2.append(BDLocationConfig.enableTraceroute());
        Logger.i(StringBuilderCache.release(sb2));
        if (BDLocationConfig.enableTraceroute() && !BDLocationConfig.isRestrictedModeOn()) {
            BDLocationExtrasService.getTraceRouteManager().init();
        }
    }

    public ARunnableS176S0200000_45(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
