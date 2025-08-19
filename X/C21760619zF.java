package X;

import O.O;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.api.location.ByteLocationClientOption;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.callback.LocationUploadCallback;
import com.bytedance.bdlocation.entity.LocationExtraBean;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.network.model.LocationUploadExtra;
import com.bytedance.bdlocation.thread.AppExecutors;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;

/* renamed from: X.19zF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21760619zF {
    public final Context LIZ;
    public final C21761019zJ LIZIZ = new C21761019zJ(AppExecutors.getInstance());
    public LocationManager LIZJ;
    public final HandlerC21760719zG LIZLLL;
    public volatile ByteLocationClientOption LJ;
    public C21760219zB LJFF;
    public C21759819z7 LJI;
    public C21759919z8 LJII;

    public final void LIZLLL() {
        try {
            Logger.i("ByteLocationManagerImpl: stopLocation() is executed.");
            QmiHandler.removeCallbacksAndMessages2(this.LIZLLL, null);
            if (this.LJ != null) {
                LIZJ();
                this.LJ.LIZJ = 6;
                this.LJ = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.api.loc2.se.ByteLocationManagerImpl", "stopLocation", "java/lang/Exception", ProfileManager.VERSION);
            Logger.i(O.C("ByteLocationManagerImpl: stopLocation() throw an exception! The message is ", e.getMessage()));
        }
    }

    public final void LIZJ() {
        C21759919z8 c21759919z8;
        LocationManager locationManager = this.LIZJ;
        if (locationManager != null) {
            try {
                C21760219zB c21760219zB = this.LJFF;
                if (c21760219zB != null) {
                    locationManager.removeUpdates(c21760219zB);
                    this.LJFF = null;
                }
                C21759819z7 c21759819z7 = this.LJI;
                if (c21759819z7 != null) {
                    this.LIZJ.removeGpsStatusListener(c21759819z7);
                    this.LJI = null;
                }
                if (Build.VERSION.SDK_INT >= 24 && (c21759919z8 = this.LJII) != null) {
                    this.LIZJ.unregisterGnssStatusCallback(c21759919z8);
                    this.LJII = null;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.api.loc2.se.ByteLocationManagerImpl", "removeGPSLocationListener", "java/lang/Exception", ProfileManager.VERSION);
                Logger.i(O.C("ByteLocationManagerImpl: removeGPSLocationListener() throw an exception! The message is ", e.getMessage()));
            }
        }
    }

    public C21760619zF(Context context) {
        this.LIZ = context;
        this.LIZJ = (LocationManager) context.getSystemService("location");
        TransmitHandler transmitHandler = new TransmitHandler(this) { // from class: X.19zG
            public final WeakReference<C21760619zF> r;

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            {
                super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                this.r = new WeakReference<>(this);
            }

            public final void LJI(Message message) {
                super.handleMessage(message);
                C21760619zF c21760619zF = this.r.get();
                if (c21760619zF == null) {
                    Logger.i("ByteLocationManagerImpl: ByteLocationManagerImpl reference is null.");
                    return;
                }
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            QmiHandler.removeMessages2(this, 3);
                            c21760619zF.LIZJ();
                            return;
                        }
                        return;
                    }
                    QmiHandler.removeMessages2(this, 2);
                    ByteLocationClientOption byteLocationClientOption = (ByteLocationClientOption) message.obj;
                    byteLocationClientOption.LIZJ = 1;
                    C21760619zF.LIZ(byteLocationClientOption, new C21760919zI(c21760619zF, byteLocationClientOption));
                    Logger.i("ByteLocationManagerImpl TimerHandler2");
                    return;
                }
                QmiHandler.removeMessages2(this, 1);
                ByteLocationClientOption byteLocationClientOption2 = (ByteLocationClientOption) message.obj;
                Logger.i("ByteLocationManagerImpl: startLocationInternalForBatterySaving() is executed.");
                byteLocationClientOption2.LIZJ = 1;
                C21760619zF.LIZ(byteLocationClientOption2, new C21760819zH(c21760619zF, byteLocationClientOption2, C21760619zF.LJ(null)));
            }
        };
        QmiHandler.setName2(transmitHandler, "ByteLocationManagerImpl_<init>_mTimerHandler");
        this.LIZLLL = (HandlerC21760719zG) transmitHandler;
    }

    public static BDLocation LJ(Location location) {
        BDLocation bDLocation;
        if (location != null) {
            bDLocation = new BDLocation(location, "ByteLocation");
            bDLocation.setLocationType(1);
        } else {
            bDLocation = new BDLocation("network", "ByteLocation");
            bDLocation.setLocationType(2);
        }
        bDLocation.setGeocodeSDKName("ByteLocation");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ByteLocationManagerImpl: transform() is executed and the result is ");
        sb.append(bDLocation);
        Logger.i(StringBuilderCache.release(sb));
        return bDLocation;
    }

    public final void LIZIZ(ByteLocationClientOption byteLocationClientOption) {
        if (!byteLocationClientOption.LJIIJJI) {
            sendMessageDelayed(Message.obtain(this.LIZLLL, 2, byteLocationClientOption), byteLocationClientOption.LIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ByteLocationManagerImpl performNextLocationIfNecessary2 interval:");
            sb.append(byteLocationClientOption.LIZ);
            Logger.i(StringBuilderCache.release(sb));
        }
    }

    public static void LIZ(ByteLocationClientOption byteLocationClientOption, LocationUploadCallback locationUploadCallback) {
        Logger.i("ByteLocationManagerImpl: doLocationUpload() is executed.");
        LocationUploadExtra locationUploadExtra = new LocationUploadExtra();
        locationUploadExtra.locationOption = byteLocationClientOption.LIZIZ;
        locationUploadExtra.setUploadInterval(byteLocationClientOption.LJI);
        locationUploadExtra.setUploadSource(byteLocationClientOption.LJII);
        locationUploadExtra.setTriggerType(byteLocationClientOption.LJIIJ);
        locationUploadExtra.setStartLocationTime(byteLocationClientOption.LJIILJJIL);
        LocationExtraBean locationExtraBean = byteLocationClientOption.LJIIIIZZ;
        if (locationExtraBean != null) {
            locationUploadExtra.setLogIdCache(locationExtraBean.getLogIdCacheEntity());
            locationUploadExtra.setBleList(byteLocationClientOption.LJIIIIZZ.getBleInfoList());
        }
        locationUploadExtra.setLatestAdminVersion(byteLocationClientOption.LJIIL);
        locationUploadExtra.setBpeaCert(byteLocationClientOption.LJIILIIL);
        locationUploadExtra.setExtra(byteLocationClientOption.LJIIIZ);
        locationUploadExtra.setLocationTraceLogger(byteLocationClientOption.LJIILL);
        locationUploadExtra.setLocateId(byteLocationClientOption.LJIILLIIL);
        locationUploadExtra.setLocationExtraDataServer(byteLocationClientOption.LJIIZILJ);
        LocationUtil.startGetLocate(locationUploadExtra, locationUploadCallback);
    }
}
