package X;

import Y.ARunnableS347S0100000_11;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ttvideoengine.EngineGlobalConfig;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0IO8, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IO8 {
    public static C0IO8 LJI;
    public final Context LIZ;
    public final TransmitHandler LIZIZ;
    public C0IO9 LIZLLL;
    public volatile boolean LJFF;
    public final List<InterfaceC469490IMm> LIZJ = new ArrayList();
    public volatile int LJ = 65280;

    public final boolean LIZIZ() {
        if (this.LJ == 65280) {
            this.LJ = LIZ(this.LIZ);
        }
        if ((this.LJ & 1) != 0) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        if (this.LJ == 65280) {
            this.LJ = LIZ(this.LIZ);
        }
        if ((this.LJ & 2) != 0) {
            return true;
        }
        return false;
    }

    public final void LJII() {
        if (this.LJFF) {
            return;
        }
        this.LJFF = true;
        C1C7B.LIZ(new ARunnableS347S0100000_11(this, 53), false);
        if (this.LIZLLL == null) {
            Context context = this.LIZ;
            IntentFilter intentFilter = new IntentFilter("android.intent.action.HEADSET_PLUG");
            intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
            C0IO9 c0io9 = new C0IO9(this);
            this.LIZLLL = c0io9;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, c0io9, intentFilter);
        }
    }

    public C0IO8(Context context) {
        this.LIZ = context.getApplicationContext();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "HeadsetStateMonitor_<init>_mHandler");
        this.LIZIZ = transmitHandler;
    }

    public final void LJ(int i) {
        boolean z;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onConnected, ");
            sb.append(i);
            TTVideoEngineLog.d("HeadsetStateMonitor", StringBuilderCache.release(sb));
        }
        if (this.LJ == 65280) {
            this.LJ = LIZ(this.LIZ);
        }
        int i2 = this.LJ | i;
        if (i2 == this.LJ) {
            return;
        }
        this.LJ = i2;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        LIZLLL(z);
    }

    public final void LJFF(int i) {
        TTVideoEngineLog.d("HeadsetStateMonitor", "onDisconnected");
        if (this.LJ == 65280) {
            this.LJ = LIZ(this.LIZ);
        }
        int i2 = (~i) & this.LJ;
        if (i2 == this.LJ) {
            return;
        }
        this.LJ = i2;
        LIZLLL(LIZJ());
    }

    public final void LIZLLL(boolean z) {
        boolean z2;
        if (((ArrayList) this.LIZJ).isEmpty()) {
            return;
        }
        for (int i = 0; i < ((ArrayList) this.LIZJ).size(); i++) {
            try {
                InterfaceC469490IMm interfaceC469490IMm = (InterfaceC469490IMm) ((ArrayList) this.LIZJ).get(i);
                if (interfaceC469490IMm != null) {
                    if (!LIZIZ() && !LIZJ()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    interfaceC469490IMm.LIZ(z2, z);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.log.hea9", "nosta1cha1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
    }

    public final int LIZ(Context context) {
        if (C0HKT.LJ(EngineGlobalConfig.getInstance().LJIIL, 4L) && !this.LJFF) {
            return 1;
        }
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager == null) {
                TTVideoEngineLog.e("HeadsetStateMonitor", "AudioManager is null");
                return 65280;
            }
            if (Build.VERSION.SDK_INT == 25) {
                boolean zIsWiredHeadsetOn = audioManager.isWiredHeadsetOn();
                if (!audioManager.isBluetoothScoOn() && !audioManager.isBluetoothA2dpOn()) {
                    return zIsWiredHeadsetOn ? 1 : 0;
                }
                return (zIsWiredHeadsetOn ? 1 : 0) | 2;
            }
            AudioDeviceInfo[] devices = audioManager.getDevices(2);
            int i = 0;
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                if (audioDeviceInfo.getType() == 3 || audioDeviceInfo.getType() == 4) {
                    i |= 1;
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        TTVideoEngineLog.d("HeadsetStateMonitor", "wired device: " + ((Object) audioDeviceInfo.getProductName()));
                    }
                }
                if (audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 7) {
                    i |= 2;
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        TTVideoEngineLog.d("HeadsetStateMonitor", "bluetooth device: " + ((Object) audioDeviceInfo.getProductName()));
                    }
                }
            }
            return i;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.log.hea9", "ghea3sta1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return 65280;
        }
    }

    public static void LJI(TransmitHandler transmitHandler, Runnable runnable) {
        if (Looper.myLooper() == transmitHandler.getLooper()) {
            runnable.run();
        } else {
            transmitHandler.post(runnable);
        }
    }
}
