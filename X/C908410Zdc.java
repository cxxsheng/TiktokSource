package X;

import com.bytedance.android.live.gift.GiftType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Zdc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908410Zdc {
    public static final C0QHE LIZ() {
        return ((InterfaceC926160a6F) C658270Pl8.LIZ(InterfaceC926160a6F.class)).getCurrentClient();
    }

    public static final InterfaceC907550ZcE LIZIZ() {
        InterfaceC1702406ep<InterfaceC20946216rB> liveStream;
        InterfaceC20946216rB value;
        C630860Oi1 c630860Oi1LJII;
        C17G4 c17g4LIZLLL = C1641370sho.LIZLLL();
        if (c17g4LIZLLL == null || (liveStream = c17g4LIZLLL.getLiveStream()) == null || (value = liveStream.getValue()) == null || (c630860Oi1LJII = value.LJII()) == null) {
            return null;
        }
        return c630860Oi1LJII.LJIJ();
    }

    public static final C0QHB LIZJ() {
        C907560ZcF c907560ZcFLIZ = C907560ZcF.LIZ();
        return (C0QHB) ((HashMap) c907560ZcFLIZ.LIZ).get(GiftType.STICKER_GIFT);
    }

    public static final boolean LIZLLL() {
        if (!LJ()) {
            return false;
        }
        if (LJI()) {
            InterfaceC907550ZcE interfaceC907550ZcELIZIZ = LIZIZ();
            if (interfaceC907550ZcELIZIZ == null) {
                return false;
            }
            return interfaceC907550ZcELIZIZ.isEnable();
        }
        C0QHE c0qheLIZ = LIZ();
        if (c0qheLIZ == null) {
            return false;
        }
        return c0qheLIZ.C();
    }

    public static final boolean LJ() {
        if (LJI()) {
            InterfaceC907550ZcE interfaceC907550ZcELIZIZ = LIZIZ();
            if (interfaceC907550ZcELIZIZ == null) {
                return false;
            }
            int status = interfaceC907550ZcELIZIZ.getStatus();
            InterfaceC907550ZcE.LLLL.getClass();
            if (status != 1) {
                return false;
            }
            return true;
        }
        C0QHE c0qheLIZ = LIZ();
        if (c0qheLIZ == null) {
            return false;
        }
        return c0qheLIZ.isEffectInited();
    }

    public static final boolean LJI() {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        C17G4 c17g4LIZLLL = C1641370sho.LIZLLL();
        if (c17g4LIZLLL != null && (interfaceC1702306eoIsAnchor = c17g4LIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            return true;
        }
        InterfaceC20905216kZ interfaceC20905216kZ = (InterfaceC20905216kZ) C658270Pl8.LIZ(InterfaceC20905216kZ.class);
        if (interfaceC20905216kZ != null && interfaceC20905216kZ.isInSelfAnchorLink()) {
            return true;
        }
        return false;
    }

    public static final List<String> LJFF(List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt__StringsJVMKt.replace$default((String) it.next(), "file://", "", false, 4, (Object) null));
            }
        }
        return arrayList;
    }
}
