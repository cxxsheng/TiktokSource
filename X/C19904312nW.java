package X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.12nW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19904312nW {
    public final Map<String, String> LIZ = new HashMap();

    public final void LIZ(int i, String str) {
        LIZJ(str, String.valueOf(i));
    }

    public final void LIZIZ(long j, String str) {
        LIZJ(str, String.valueOf(j));
    }

    public final void LIZJ(String str, String str2) {
        C19904412nX c19904412nX = InterfaceC19904512nY.LIZ;
        ((HashMap) this.LIZ).put(str, c19904412nX.LIZ(str2));
    }
}
