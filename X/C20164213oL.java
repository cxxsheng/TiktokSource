package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.Process;
import android.provider.Settings;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.douyin.janna.api.CapabilityType;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.NetworkBoost.MiuiNetworkCallback;
import com.xiaomi.NetworkBoost.NetworkBoostManager;
import com.xiaomi.NetworkBoost.ServiceCallback;
import java.util.HashSet;
import java.util.List;

/* renamed from: X.13oL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20164213oL extends AbstractC20163113oA {
    public final int LJIJ;
    public final String LJIJI;
    public NetworkBoostManager LJIJJ;
    public C20164313oM LJIJJLI;
    public final C20165013oT LJIL;
    public final BinderC20164913oS LJJ;

    @Override // X.AbstractC20163113oA
    public final int LJ() {
        int i = Settings.System.getInt(this.LIZ.getContentResolver(), "power_mode_level", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get xm oem power save mode from setting:");
        sb.append(i);
        C1282260jMb.LIZIZ("XMProcessor", StringBuilderCache.release(sb));
        return i;
    }

    @Override // X.AbstractC20163113oA
    public final void LJIIJJI() {
        int i;
        if (LJ() > 0) {
            i = 1;
        } else {
            i = 0;
        }
        this.LJFF = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("oem power save mode get:");
        sb.append(this.LJFF);
        C1282260jMb.LIZIZ("XMProcessor", StringBuilderCache.release(sb));
        LJIIJ(AbstractC20163113oA.LIZIZ(this.LJFF));
    }

    @Override // X.AbstractC20163113oA
    public final void LJIIIIZZ() {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        String str = this.LJIJI;
        if (str != null && str.contains("janna")) {
            String str2 = this.LJIJI;
            int i = this.LJIJ;
            try {
                zBooleanValue2 = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C20164713oQ.LIZIZ, C20164713oQ.LJIIJ, new Object[]{this.LIZ, str2, Integer.valueOf(i), "61E01E3EF56867303A78DAF1DAA92DA1"})).booleanValue();
            } catch (Exception unused) {
                zBooleanValue2 = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkDebugPermission : ");
            sb.append(zBooleanValue2);
            C1282260jMb.LIZ("XMProcessor", StringBuilderCache.release(sb));
            this.LIZJ = zBooleanValue2;
        } else {
            try {
                zBooleanValue = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C20164713oQ.LIZ, C20164713oQ.LJIIJ, new Object[]{this.LJIJI, Integer.valueOf(this.LJIJ)})).booleanValue();
            } catch (Exception unused2) {
                zBooleanValue = false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkPermission : ");
            sb2.append(zBooleanValue);
            C1282260jMb.LIZ("XMProcessor", StringBuilderCache.release(sb2));
            this.LIZJ = zBooleanValue;
        }
        if (this.LIZJ) {
            ((HashSet) this.LJII).add(CapabilityType.SET_FPS);
            ((HashSet) this.LJII).add(CapabilityType.CANCEL_FPS);
            ((HashSet) this.LJII).add(CapabilityType.APP_LONG_BOOST);
            ((HashSet) this.LJII).add(CapabilityType.APP_SHORT_BOOST);
            ((HashSet) this.LJII).add(CapabilityType.GPU_BOOST);
            ((HashSet) this.LJII).add(CapabilityType.DDR_BOOST);
            ((HashSet) this.LJII).add(CapabilityType.SET_IMPORTANT_THREAD);
            LJIIJ(new C20037413Ll(0, null));
        }
        NetworkBoostManager networkBoostManager = new NetworkBoostManager(this.LIZ, this.LJIL);
        this.LJIJJ = networkBoostManager;
        networkBoostManager.bindService();
    }

    @Override // X.AbstractC20163113oA
    public final void LJIILJJIL(int i) {
        this.LJIJJ.sendMediaPlayerPolicyEvent(1, i, "");
        C1282260jMb.LIZ("XMProcessor", "sendMediaPlayerPolicyEvent called");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.13oT] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.13oS] */
    public C20164213oL(Context context) {
        super(context);
        this.LJIL = new ServiceCallback() { // from class: X.13oT
            @Override // com.xiaomi.NetworkBoost.ServiceCallback
            public final void onServiceDisconnected() {
            }

            @Override // com.xiaomi.NetworkBoost.ServiceCallback
            public final void onServiceConnected() {
                C20164213oL c20164213oL = this.LIZ;
                boolean zRegisterCallback = c20164213oL.LJIJJ.registerCallback(c20164213oL.LJJ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" res = ");
                sb.append(zRegisterCallback);
                C1282260jMb.LIZ("XMProcessor", StringBuilderCache.release(sb));
            }
        };
        this.LJJ = new MiuiNetworkCallback() { // from class: X.13oS
            @Override // com.xiaomi.NetworkBoost.MiuiNetworkCallback, com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback
            public final void mediaPlayerPolicyNotify(int i, int i2, int i3) {
                super.mediaPlayerPolicyNotify(i, i2, i3);
                C1282260jMb.LIZ("XMProcessor", " mediaPlayerPolicyNotify called ~");
                C20164213oL c20164213oL = this.a;
                c20164213oL.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("weak_net_type", i);
                bundle.putInt("weak_net_duration", i2);
                c20164213oL.LJIIJ(new C20037413Ll(1000, bundle));
            }
        };
        this.LJIJ = Process.myUid();
        this.LJIJI = this.LIZ.getPackageName();
        ((HashSet) this.LJII).add(CapabilityType.SET_REFRESH_RATE);
    }

    @Override // X.AbstractC20163113oA
    public final int LIZ(String str) {
        int iLIZ = C20164713oQ.LIZ(this.LJIJ, 0, this.LJIJI);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelSetAppFps scene:");
        sb.append(str);
        sb.append(",ret:");
        sb.append(iLIZ);
        C1282260jMb.LIZ("XMProcessor", StringBuilderCache.release(sb));
        return iLIZ;
    }

    @Override // X.AbstractC20163113oA
    public final int LJIIZILJ(long j) {
        int iIntValue;
        if (!this.LIZJ) {
            return -1;
        }
        int i = 0;
        try {
            iIntValue = ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C20164713oQ.LIZJ, C20164713oQ.LJIIJ, new Object[]{Integer.valueOf(Process.myUid()), 1, Integer.valueOf(Long.valueOf(j / 1000).intValue())})).intValue();
        } catch (Exception unused) {
        }
        if (iIntValue != 0) {
            i = -2;
            if (-2 != iIntValue) {
                return -1;
            }
        }
        return i;
    }

    @Override // X.AbstractC20163113oA
    public final int LJIJ(long j) {
        int iIntValue;
        if (!this.LIZJ) {
            return -1;
        }
        int i = 0;
        try {
            iIntValue = ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C20164713oQ.LJ, C20164713oQ.LJIIJ, new Object[]{Integer.valueOf(Process.myUid()), 1, Integer.valueOf(Long.valueOf(j / 1000).intValue())})).intValue();
        } catch (Exception unused) {
        }
        if (iIntValue != 0) {
            i = -2;
            if (-2 != iIntValue) {
                return -1;
            }
        }
        return i;
    }

    @Override // X.AbstractC20163113oA
    public final int LJIJI(long j) {
        int iIntValue;
        if (!this.LIZJ) {
            return -1;
        }
        int i = 0;
        try {
            iIntValue = ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C20164713oQ.LIZLLL, C20164713oQ.LJIIJ, new Object[]{Integer.valueOf(Process.myUid()), 1, Integer.valueOf(Long.valueOf(j / 1000).intValue())})).intValue();
        } catch (Exception unused) {
        }
        if (iIntValue != 0) {
            i = -2;
            if (-2 != iIntValue) {
                return -1;
            }
        }
        return i;
    }

    @Override // X.AbstractC20163113oA
    public final void LJIJJ(InterfaceC20165613oZ interfaceC20165613oZ, List<Integer> list) {
        super.LJIJJ(interfaceC20165613oZ, list);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.13oM] */
    @Override // X.AbstractC20163113oA
    public final void LJIIL(InterfaceC20165613oZ interfaceC20165613oZ, List<Integer> list) {
        int i;
        super.LJIIL(interfaceC20165613oZ, list);
        if (list.contains(11)) {
            if (this.LJIILJJIL == null) {
                this.LJIILJJIL = (PowerManager) this.LIZ.getSystemService("power");
            }
            C1282260jMb.LIZIZ("XMProcessor", "registerXMPowerSaveMode for test");
            if (this.LJIILJJIL != null && this.LJIJJLI == null) {
                IntentFilter intentFilter = new IntentFilter("hyper.os.POWER_MODE_LEVEL");
                this.LJIJJLI = new BroadcastReceiver() { // from class: X.13oM
                    public AsyncContext _async_context;

                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context, Intent intent) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            LIZ(intent);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    public final void LIZ(Intent intent) {
                        int i2;
                        String str;
                        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                        LocationManagerLancet.dealWithLocationEnableChanged(intent);
                        if (!AppMonitor.INSTANCE.isAppBackground()) {
                            if (intent != null) {
                                if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                    PlayerJatoHelper.onReceiverReceive();
                                }
                            } else {
                                return;
                            }
                        } else if (intent == null) {
                            return;
                        }
                        if ("hyper.os.POWER_MODE_LEVEL".equals(intent.getAction())) {
                            int intExtra = intent.getIntExtra("power_level", -1);
                            int iLJ = this.LIZ.LJ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("receive xm oem power save mode changed, new level:");
                            sb.append(intExtra);
                            sb.append(",settingMode:");
                            sb.append(iLJ);
                            C1282260jMb.LIZIZ("XMProcessor", StringBuilderCache.release(sb));
                            C20164213oL c20164213oL = this.LIZ;
                            if (intExtra > 0) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            c20164213oL.LJFF = i2;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("trigger oem power save mode changed to ");
                            if (intExtra > 0) {
                                str = "open";
                            } else {
                                str = "close";
                            }
                            sb2.append(str);
                            C1282260jMb.LIZIZ("XMProcessor", StringBuilderCache.release(sb2));
                            C20164213oL c20164213oL2 = this.LIZ;
                            c20164213oL2.LJIIJ(AbstractC20163113oA.LIZIZ(c20164213oL2.LJFF));
                        }
                    }
                };
                if (LJ() > 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                this.LJFF = i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.LIZ, this.LJIJJLI, intentFilter, "hyper.permission.POWER_MODE_LEVEL", null);
            }
            int i2 = this.LJFF;
            if (i2 == 1) {
                interfaceC20165613oZ.onEvent(AbstractC20163113oA.LIZIZ(i2));
            }
        }
    }

    @Override // X.AbstractC20163113oA
    public final int LJIILIIL(String str, int i) {
        int iLIZIZ;
        if (i > 60) {
            iLIZIZ = 10203;
            if (C1290030jZ8.LIZ.LIZJ) {
                iLIZIZ = C468450IIm.LIZIZ("debug.janna.scene", 10203);
            }
        } else {
            iLIZIZ = 0;
        }
        int iLIZ = C20164713oQ.LIZ(this.LJIJ, iLIZIZ, this.LJIJI);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestSetAppFps scene:");
        sb.append(str);
        sb.append(" fps:");
        sb.append(i);
        sb.append(",ret:");
        sb.append(iLIZ);
        C1282260jMb.LIZ("XMProcessor", StringBuilderCache.release(sb));
        return iLIZ;
    }
}
