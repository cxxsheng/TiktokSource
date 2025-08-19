package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sCQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1621910sCQ implements InterfaceC969270bDm<Object> {
    public static final /* synthetic */ int LIZLLL = 0;
    public final String LIZ;
    public final Map<String, Object> LIZIZ = new LinkedHashMap();
    public boolean LIZJ;

    @Override // X.InterfaceC969270bDm
    public final Map<String, Object> getParams() {
        return this.LIZIZ;
    }

    public C1621910sCQ(String str) {
        this.LIZ = str;
    }

    public final void LIZ(Pair... pairs) {
        Object second;
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        for (Pair pair : pairs) {
            if (pair != null && (second = pair.getSecond()) != null) {
                C969280bDn.LIZ(this, (String) pair.getFirst(), second);
            }
        }
    }
}
