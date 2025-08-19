package X;

import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sFf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1623920sFf implements InterfaceC1623930sFg {
    public final C1616760s47<C0ZSH> LIZ = C1616770s48.LIZ();
    public final C1616760s47<C1623590sF8> LIZIZ = C1616770s48.LIZ();
    public final C1616760s47<C1625340sHx> LIZJ = C1616770s48.LIZ();
    public final C1616760s47<C1625320sHv> LIZLLL = C1616770s48.LIZ();
    public final C1616760s47<C1625330sHw> LJ = C1616770s48.LIZ();
    public final Map<C0AE5, Map<MsgWindowPosition, C1616760s47<C1626410sJg>>> LJFF = new LinkedHashMap();

    @Override // X.InterfaceC1623930sFg
    public final C1616760s47 LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1623930sFg
    public final C1616760s47<C1626410sJg> LIZ(C0AE5 c0ae5, MsgWindowPosition position) {
        C1616760s47<C1626410sJg> c1616760s47LIZ;
        Intrinsics.checkNotNullParameter(position, "position");
        if (c0ae5 == null) {
            return null;
        }
        Map map = (Map) ((LinkedHashMap) this.LJFF).get(c0ae5);
        if (map == null || (c1616760s47LIZ = (C1616760s47) map.get(position)) == null) {
            c1616760s47LIZ = C1616770s48.LIZ();
            if (((LinkedHashMap) this.LJFF).get(c0ae5) == null) {
                this.LJFF.put(c0ae5, new LinkedHashMap());
            }
            Map map2 = (Map) ((LinkedHashMap) this.LJFF).get(c0ae5);
            if (map2 != null) {
                map2.put(position, c1616760s47LIZ);
            }
        }
        return c1616760s47LIZ;
    }
}
