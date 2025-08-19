package X;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0xLN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1819660xLN implements InterfaceC1819680xLP {
    public static final C1819660xLN LIZ = new C1819660xLN();
    public static BluetoothHeadset LIZIZ;

    public static List LIZLLL(BluetoothHeadset bluetoothHeadset) {
        if (HeliosOptimize.shouldSkip(104108, bluetoothHeadset)) {
            return bluetoothHeadset.getConnectedDevices();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104108, bluetoothHeadset, objArr)) {
            return bluetoothHeadset.getConnectedDevices();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(-2141154482);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104108, "android/bluetooth/BluetoothHeadset", "getConnectedDevices", bluetoothHeadset, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : bluetoothHeadset.getConnectedDevices();
    }

    @Override // X.InterfaceC1819680xLP
    public final void LIZ() {
    }

    @Override // X.InterfaceC1819680xLP
    public final void LIZIZ(boolean z) {
    }

    @Override // X.InterfaceC1819680xLP
    public final void LIZJ() {
    }

    static {
        BluetoothAdapter.getDefaultAdapter();
        new BluetoothProfile.ServiceListener() { // from class: X.0xLO
            public static List LIZ(BluetoothHeadset bluetoothHeadset) {
                if (HeliosOptimize.shouldSkip(104108, bluetoothHeadset)) {
                    return bluetoothHeadset.getConnectedDevices();
                }
                Object[] objArr = new Object[0];
                if (HeliosOptimize.shouldSkip(104108, bluetoothHeadset, objArr)) {
                    return bluetoothHeadset.getConnectedDevices();
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
                extraInfo.setHashTokenValue(131388589);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(104108, "android/bluetooth/BluetoothHeadset", "getConnectedDevices", bluetoothHeadset, objArr, "java.util.List", extraInfo);
                return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : bluetoothHeadset.getConnectedDevices();
            }

            @Override // android.bluetooth.BluetoothProfile.ServiceListener
            public final void onServiceDisconnected(int i) {
                if (i == 1) {
                    C1819660xLN.LIZ.getClass();
                    C1819660xLN.LIZIZ = null;
                }
            }

            @Override // android.bluetooth.BluetoothProfile.ServiceListener
            public final void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
                List listLIZ;
                BluetoothHeadset bluetoothHeadset;
                if (i == 1) {
                    C1819660xLN c1819660xLN = C1819660xLN.LIZ;
                    if (bluetoothProfile instanceof BluetoothHeadset) {
                        bluetoothHeadset = (BluetoothHeadset) bluetoothProfile;
                    } else {
                        bluetoothHeadset = null;
                    }
                    c1819660xLN.getClass();
                    C1819660xLN.LIZIZ = bluetoothHeadset;
                }
                try {
                    C1819660xLN c1819660xLN2 = C1819660xLN.LIZ;
                    c1819660xLN2.getClass();
                    Objects.toString(C1819660xLN.LIZIZ);
                    c1819660xLN2.getClass();
                    BluetoothHeadset bluetoothHeadset2 = C1819660xLN.LIZIZ;
                    if (bluetoothHeadset2 != null && (listLIZ = LIZ(bluetoothHeadset2)) != null) {
                        listLIZ.size();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.x.ut.XrBluetoothManager$BLUETOOTH_HEADSET_LISTENER$1", "onServiceConnected", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
    }
}
