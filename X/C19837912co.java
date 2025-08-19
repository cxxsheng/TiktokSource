package X;

import android.text.TextUtils;
import java.util.List;
import java.util.Map;

/* renamed from: X.12co, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19837912co implements InterfaceC19838412ct {
    public InterfaceC19838312cs LIZ;
    public Map<String, List<String>> LIZIZ;

    public final void LIZ(C19838012cp c19838012cp) {
        if (c19838012cp.LIZIZ != null && TextUtils.equals("200", c19838012cp.LIZ)) {
            InterfaceC19838312cs interfaceC19838312cs = this.LIZ;
            if (interfaceC19838312cs != null) {
                c19838012cp.LJ = this.LIZIZ;
                interfaceC19838312cs.LIZ(c19838012cp);
                return;
            }
            return;
        }
        InterfaceC19838312cs interfaceC19838312cs2 = this.LIZ;
        if (interfaceC19838312cs2 == null) {
            return;
        }
        interfaceC19838312cs2.LIZIZ(c19838012cp);
    }
}
