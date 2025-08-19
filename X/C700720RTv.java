package X;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RTv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700720RTv {
    public static Context LIZ;
    public static C0WOK LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;
    public static boolean LJI;
    public static boolean LJII;
    public static final ArrayList<C0RTF> LJIIIIZZ = new ArrayList<>();
    public static boolean LJIIIZ = true;

    public static void LIZJ() {
        if (!LIZJ || !LJIIIZ) {
            return;
        }
        try {
            Context context = LIZ;
            if (context != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, LIZIZ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ae.hea19", "rel", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LIZJ = false;
        LIZIZ = null;
        LIZ = null;
        LIZLLL = false;
        LJ = false;
        LJFF = false;
        LJI = false;
        LJII = false;
        LJIIIIZZ.clear();
    }

    public static void LIZLLL() {
        boolean z;
        if (!LIZLLL && !LJ) {
            if (LJFF) {
                Iterator<C0RTF> it = LJIIIIZZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(LJ);
                }
            }
            z = false;
        } else {
            if (!LJFF) {
                Iterator<C0RTF> it2 = LJIIIIZZ.iterator();
                while (it2.hasNext()) {
                    it2.next().LIZIZ(LJ);
                }
            }
            z = true;
        }
        LJFF = z;
    }

    public static void LIZ(C0RTF listener) {
        boolean z;
        BluetoothAdapter defaultAdapter;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (LJII) {
            BluetoothAdapter defaultAdapter2 = BluetoothAdapter.getDefaultAdapter();
            boolean z2 = false;
            if ((defaultAdapter2 != null && 2 == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState(defaultAdapter2, 1)) || ((defaultAdapter = BluetoothAdapter.getDefaultAdapter()) != null && 1 == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState(defaultAdapter, 1))) {
                z2 = true;
            }
            LJ = z2;
        }
        ArrayList<C0RTF> arrayList = LJIIIIZZ;
        if (!arrayList.contains(listener)) {
            if (LIZJ) {
                if (!LIZLLL && !(z = LJ)) {
                    listener.LIZ(z);
                } else {
                    listener.LIZIZ(LJ);
                }
            }
            arrayList.add(listener);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0WOK] */
    public static void LIZIZ(Context context) {
        String str;
        boolean zIsWiredHeadsetOn;
        BluetoothManager bluetoothManager;
        BluetoothAdapter adapter;
        boolean z;
        boolean z2;
        BluetoothManager bluetoothManager2;
        BluetoothAdapter adapter2;
        BluetoothAdapter adapter3;
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZJ) {
            return;
        }
        boolean z3 = true;
        LIZJ = true;
        LIZ = context.getApplicationContext();
        LIZIZ = new BroadcastReceiver() { // from class: X.0WOK
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(context2, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public static void LIZ(Context context2, Intent intent) {
                boolean z4;
                BluetoothManager bluetoothManager3;
                BluetoothAdapter adapter4;
                BluetoothAdapter adapter5;
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                boolean z5 = false;
                if (!C700720RTv.LJI) {
                    C700720RTv.LJI = true;
                    if (C700720RTv.LJII) {
                        Object systemService = context2.getSystemService("bluetooth");
                        if ((systemService instanceof BluetoothManager) && (bluetoothManager3 = (BluetoothManager) systemService) != null && (((adapter4 = bluetoothManager3.getAdapter()) != null && 2 == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState(adapter4, 1)) || ((adapter5 = bluetoothManager3.getAdapter()) != null && 1 == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState(adapter5, 1)))) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        C700720RTv.LJ = z4;
                    }
                }
                String action = intent.getAction();
                if (action != null) {
                    int iHashCode = action.hashCode();
                    if (iHashCode != -1676458352) {
                        if (iHashCode == 545516589 && action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED") && C700720RTv.LJII) {
                            int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0);
                            if (intExtra == 1 || intExtra == 2) {
                                z5 = true;
                            }
                            C700720RTv.LJ = z5;
                        }
                    } else if (action.equals("android.intent.action.HEADSET_PLUG") && intent.hasExtra("state")) {
                        if (intent.getIntExtra("state", 0) == 1) {
                            z5 = true;
                        }
                        C700720RTv.LIZLLL = z5;
                    }
                }
                C700720RTv.LIZLLL();
            }
        };
        Map<String, String> map = CreativePermissionManager.LIZ;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            str = "android.permission.BLUETOOTH_CONNECT";
        } else {
            str = "android.permission.BLUETOOTH";
        }
        LJII = CreativePermissionManager.LJIILJJIL(context, str);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.HEADSET_PLUG");
        intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = null;
        if (i >= 34) {
            Context context2 = LIZ;
            if (context2 != null) {
                intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context2, LIZIZ, intentFilter, 2);
            }
        } else {
            Context context3 = LIZ;
            if (context3 != null) {
                intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context3, LIZIZ, intentFilter);
            }
        }
        if (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver != null) {
            LJI = true;
            if (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("state", 0) == 1) {
                z = true;
            } else {
                z = false;
            }
            LIZLLL = z;
            if (LJII) {
                Object systemService = context.getSystemService("bluetooth");
                if ((systemService instanceof BluetoothManager) && (bluetoothManager2 = (BluetoothManager) systemService) != null && (((adapter2 = bluetoothManager2.getAdapter()) != null && 2 == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState(adapter2, 1)) || ((adapter3 = bluetoothManager2.getAdapter()) != null && 1 == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState(adapter3, 1)))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                LJ = z2;
            }
            LIZLLL();
        }
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager != null) {
            zIsWiredHeadsetOn = audioManager.isWiredHeadsetOn();
        } else {
            zIsWiredHeadsetOn = false;
        }
        LIZLLL = zIsWiredHeadsetOn;
        if (LJII) {
            Object systemService2 = context.getSystemService("bluetooth");
            if ((systemService2 instanceof BluetoothManager) && (bluetoothManager = (BluetoothManager) systemService2) != null && (adapter = bluetoothManager.getAdapter()) != null) {
                int iCom_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState(adapter, 1);
                if (iCom_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState != 2 && iCom_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState != 1) {
                    z3 = false;
                }
                LJ = z3;
            }
        }
        LIZLLL();
    }
}
