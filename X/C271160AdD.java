package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AdD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C271160AdD {
    @JvmStatic
    public static C298690BgW LIZ() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C298690BgW.class);
        if (c1627510sLSLJFF instanceof C298690BgW) {
            return (C298690BgW) c1627510sLSLJFF;
        }
        return null;
    }

    @JvmStatic
    public static boolean LIZJ() {
        if (LIZIZ() == 1 || LIZIZ() == 2) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static int LIZIZ() {
        InterfaceC1702406ep<InterfaceC271150AdC> interfaceC1702406epZk1;
        InterfaceC271150AdC value;
        C298690BgW c298690BgWLIZ = LIZ();
        if (c298690BgWLIZ != null && (interfaceC1702406epZk1 = c298690BgWLIZ.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null) {
            return value.LJJJJI();
        }
        return 0;
    }

    @JvmStatic
    public static C269580Aaf LJIIJ() {
        InterfaceC1702406ep<InterfaceC271150AdC> interfaceC1702406epZk1;
        InterfaceC271150AdC value;
        C298690BgW c298690BgWLIZ = LIZ();
        if (c298690BgWLIZ != null && (interfaceC1702406epZk1 = c298690BgWLIZ.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null) {
            return value.qb();
        }
        return null;
    }

    @JvmStatic
    public static List LJIIJJI() {
        InterfaceC1702406ep<InterfaceC271150AdC> interfaceC1702406epZk1;
        InterfaceC271150AdC value;
        C298690BgW c298690BgWLIZ = LIZ();
        if (c298690BgWLIZ != null && (interfaceC1702406epZk1 = c298690BgWLIZ.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null) {
            return value.rb();
        }
        return null;
    }

    @JvmStatic
    public static boolean LIZLLL() {
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1;
        Integer value;
        C298690BgW c298690BgWLIZ = LIZ();
        if (c298690BgWLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c298690BgWLIZ.e.LIZ(c298690BgWLIZ, C298690BgW.g[1])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue()) {
            C650330PWa.n.getClass();
            C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
            if (c650330PWaLIZ != null && (interfaceC1162704ZyDl1 = c650330PWaLIZ.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null && value.intValue() == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static boolean LJ() {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        Map<String, String> anchorABMap;
        String str;
        int iIntValue = ((Number) C668970Q5s.u.getValue(null, C668970Q5s.LIZ[253])).intValue();
        if (iIntValue != 0) {
            if (iIntValue != 1 && iIntValue == 2) {
                return true;
            }
        } else {
            InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
            if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null && (anchorABMap = value.getAnchorABMap()) != null && (str = anchorABMap.get("linkmic_multi_chorus")) != null && Integer.parseInt(str) > 0) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static Disposable LJII(Consumer observer) {
        InterfaceC1162204Zt interfaceC1162204Zt;
        Observable observableOnValueChanged;
        Intrinsics.checkNotNullParameter(observer, "observer");
        C298690BgW c298690BgWLIZ = LIZ();
        if (c298690BgWLIZ != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) c298690BgWLIZ.e.LIZ(c298690BgWLIZ, C298690BgW.g[1])) != null && (observableOnValueChanged = interfaceC1162204Zt.onValueChanged()) != null) {
            return observableOnValueChanged.subscribe(observer);
        }
        return null;
    }

    @JvmStatic
    public static void LJIIIIZZ(LifecycleOwner lifecycleOwner, Observer observer) {
        InterfaceC1702406ep<InterfaceC271150AdC> interfaceC1702406epZk1;
        InterfaceC271150AdC value;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C298690BgW c298690BgWLIZ = LIZ();
        if (c298690BgWLIZ != null && (interfaceC1702406epZk1 = c298690BgWLIZ.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null) {
            value.tb(lifecycleOwner, observer);
        }
    }

    @JvmStatic
    public static void LJIIIZ(LifecycleOwner lifecycleOwner, Observer observer) {
        InterfaceC1702406ep<InterfaceC271150AdC> interfaceC1702406epZk1;
        InterfaceC271150AdC value;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C298690BgW c298690BgWLIZ = LIZ();
        if (c298690BgWLIZ != null && (interfaceC1702406epZk1 = c298690BgWLIZ.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null) {
            value.vb(lifecycleOwner, observer);
        }
    }

    @JvmStatic
    public static void LJFF(MusicPanel music, Function1 successCallback, Function1 failCallback) {
        InterfaceC1702406ep<InterfaceC271150AdC> interfaceC1702406epZk1;
        InterfaceC271150AdC value;
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        C298690BgW c298690BgWLIZ = LIZ();
        if (c298690BgWLIZ != null && (interfaceC1702406epZk1 = c298690BgWLIZ.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null) {
            value.Ad(music, successCallback, failCallback);
        }
    }

    @JvmStatic
    public static void LJI(MusicPanel music, Function1 successCallback, Function1 failCallback) {
        InterfaceC1702406ep<InterfaceC271150AdC> interfaceC1702406epZk1;
        InterfaceC271150AdC value;
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        C298690BgW c298690BgWLIZ = LIZ();
        if (c298690BgWLIZ != null && (interfaceC1702406epZk1 = c298690BgWLIZ.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null) {
            value.Id(music, successCallback, failCallback);
        }
    }
}
