package X;

import Y.ARunnableS167S0000000_45;
import Y.ARunnableS381S0100000_45;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.scan.networklistener.NetworkManager;
import com.bytedance.bdlocation.sensor.SensorInfoManager;
import com.bytedance.bdlocation.utils.background.BackgroundProvider;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.19zU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21762119zU implements BackgroundProvider.Callback {
    public final /* synthetic */ C21761519zO LIZ;

    public C21762119zU(C21761519zO c21761519zO) {
        this.LIZ = c21761519zO;
    }

    @Override // com.bytedance.bdlocation.utils.background.BackgroundProvider.Callback
    public final void onAppBackgroundSwitch(boolean z) {
        Logger.i("onAppBackgroundSwitch isEnterBackground:" + z + "--coldBootBackground：" + this.LIZ.LJFF);
        C21761519zO c21761519zO = this.LIZ;
        if (c21761519zO.LJFF) {
            c21761519zO.LJFF = false;
            c21761519zO.LJ(c21761519zO.LIZIZ);
            return;
        }
        if (z) {
            Logger.i("enter background");
            BDLocationConfig.setRequestLocation(false);
            if (!BDLocationConfig.enableBackgroundLocation()) {
                C21762019zT.LIZ().LJI();
                c21761519zO.LJFF();
                NetworkManager.getInstance().unRegisterObserver(c21761519zO.LIZIZ);
                C21761319zM c21761319zMLJII = C21761319zM.LJII();
                c21761319zMLJII.getClass();
                TransmitHandler transmitHandler = C21761319zM.LJIIL;
                transmitHandler.post(new RunnableC21763919zm(c21761319zMLJII));
                C21761319zM c21761319zMLJII2 = C21761319zM.LJII();
                c21761319zMLJII2.getClass();
                transmitHandler.post(new RunnableC21762819zb(c21761319zMLJII2));
                SensorInfoManager.getInstance().unregisterListener(5);
                return;
            }
            return;
        }
        c21761519zO.LIZ.post(new ARunnableS381S0100000_45(this, 9));
        C21761519zO c21761519zO2 = this.LIZ;
        c21761519zO2.getClass();
        Logger.i("enter foreground");
        BDLocationConfig.setFirstRequestLocation(true);
        BDLocationConfig.setRequestLocation(false);
        c21761519zO2.LIZ.postDelayed(new ARunnableS167S0000000_45(10), BDLocationConfig.getBootLegitimateTime());
        c21761519zO2.LIZLLL();
        c21761519zO2.LIZ.post(new ARunnableS381S0100000_45(c21761519zO2, 8));
    }
}
