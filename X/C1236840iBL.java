package X;

import com.bytedance.squirtle.security.jump.api.ReturnType;
import java.util.Map;

/* renamed from: X.0iBL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1236840iBL implements InterfaceC1235320i8t {
    @Override // X.InterfaceC1235320i8t
    public final boolean LIZ() {
        return false;
    }

    @Override // X.InterfaceC1235320i8t
    public void onJumpEvent(C1236380iAb c1236380iAb) {
    }

    public C1236840iBL() {
        C1236620iAz.LIZIZ.LIZIZ.add(new InterfaceC1236890iBQ() { // from class: X.0iBP
            @Override // X.InterfaceC1236890iBQ
            public final void LIZ(C1236380iAb c1236380iAb, boolean z) {
                this.LIZ.onJumpEvent(c1236380iAb);
            }
        });
    }

    public static boolean LIZIZ(C1236380iAb c1236380iAb) {
        ReturnType returnType;
        String str;
        C1236830iBK c1236830iBK = c1236380iAb.LJII;
        if (c1236830iBK == null || (returnType = c1236830iBK.LIZIZ) == null) {
            return false;
        }
        Map<String, String> map = c1236830iBK.LJ;
        if (map != null) {
            str = map.get("pending_traffic_session");
        } else {
            str = null;
        }
        if (returnType != ReturnType.PENDING || str == null || str.length() == 0) {
            return false;
        }
        return true;
    }
}
