package X;

import com.bytedance.android.live.revlink.impl.multianchor.ui.UILayout;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16k5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20902216k5 {
    public final InterfaceC20896516jA LIZ;
    public final InterfaceC20901816k1 LIZIZ;

    public final InterfaceC20941316qO LIZ() {
        InterfaceC20872216fF interfaceC20872216fFO0;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 == null || (interfaceC20872216fFO0 = interfaceC20901816k1.O0()) == null) {
            return null;
        }
        return interfaceC20872216fFO0.getLinkUserCenter();
    }

    public final boolean LIZJ() {
        if (!LJ() && !LJFF()) {
            return false;
        }
        return true;
    }

    public final boolean LIZLLL() {
        if (LJIIIZ() > 4) {
            return true;
        }
        return false;
    }

    public final UILayout LIZIZ() {
        InterfaceC20902316k6 interfaceC20902316k6LLZZ;
        UILayout uILayoutLJI;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 == null || (interfaceC20902316k6LLZZ = interfaceC20901816k1.LLZZ()) == null || (uILayoutLJI = interfaceC20902316k6LLZZ.LJI()) == null) {
            return UILayout.Normal;
        }
        return uILayoutLJI;
    }

    public final boolean LJ() {
        InterfaceC20887716hk interfaceC20887716hkO;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 != null && (interfaceC20887716hkO = interfaceC20901816k1.O()) != null && interfaceC20887716hkO.LJLJJLL(64)) {
            return true;
        }
        return false;
    }

    public final boolean LJFF() {
        InterfaceC20887716hk interfaceC20887716hkO;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 != null && (interfaceC20887716hkO = interfaceC20901816k1.O()) != null && interfaceC20887716hkO.LJLJJLL(4)) {
            return true;
        }
        return false;
    }

    public final int LJIIIIZZ() {
        List<IAnchorLinkUser> onlineUserList;
        InterfaceC20941316qO interfaceC20941316qOLIZ = LIZ();
        if (interfaceC20941316qOLIZ != null && (onlineUserList = interfaceC20941316qOLIZ.getOnlineUserList()) != null) {
            return onlineUserList.size();
        }
        return 0;
    }

    public final int LJIIIZ() {
        InterfaceC20902416k7 interfaceC20902416k7LLLJIL;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 != null && (interfaceC20902416k7LLLJIL = interfaceC20901816k1.LLLJIL()) != null) {
            return interfaceC20902416k7LLLJIL.aj();
        }
        return 0;
    }

    public final boolean LJII() {
        InterfaceC20896516jA interfaceC20896516jA;
        NextLiveData<Boolean> nextLiveDataIF0;
        NextLiveData<Boolean> nextLiveDataZN0;
        if (!LJFF()) {
            return false;
        }
        InterfaceC20896516jA interfaceC20896516jA2 = this.LIZ;
        if ((interfaceC20896516jA2 == null || (nextLiveDataZN0 = interfaceC20896516jA2.zN0()) == null || !Intrinsics.areEqual(nextLiveDataZN0.getValue(), Boolean.TRUE)) && ((interfaceC20896516jA = this.LIZ) == null || (nextLiveDataIF0 = interfaceC20896516jA.IF0()) == null || !Intrinsics.areEqual(nextLiveDataIF0.getValue(), Boolean.TRUE))) {
            return false;
        }
        return true;
    }

    public static boolean LJI(C20902216k5 c20902216k5) {
        InterfaceC20907116ks interfaceC20907116ksQ0;
        C20880916ge c20880916geLLLLZLL;
        InterfaceC20901816k1 interfaceC20901816k1 = c20902216k5.LIZIZ;
        String strLJ = null;
        if (interfaceC20901816k1 != null && (c20880916geLLLLZLL = interfaceC20901816k1.LLLLZLL()) != null) {
            strLJ = c20880916geLLLLZLL.LJ();
        }
        InterfaceC20901816k1 interfaceC20901816k12 = c20902216k5.LIZIZ;
        if (interfaceC20901816k12 != null && (interfaceC20907116ksQ0 = interfaceC20901816k12.q0()) != null) {
            return interfaceC20907116ksQ0.LLILLJJLI(strLJ);
        }
        return false;
    }

    public C20902216k5(InterfaceC20896516jA interfaceC20896516jA, C20900616jp c20900616jp) {
        this.LIZ = interfaceC20896516jA;
        this.LIZIZ = c20900616jp;
    }
}
