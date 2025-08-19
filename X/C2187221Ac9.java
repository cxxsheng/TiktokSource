package X;

import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ac9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2187221Ac9 {
    public ArrayList<C2187201Ac7> LIZ;
    public Map<String, String> LIZIZ;
    public boolean LIZJ;

    public C2187221Ac9(String categoryKey, int i) {
        ArrayList<C2187201Ac7> colors;
        if ((i & 1) != 0) {
            colors = new ArrayList<>();
        } else {
            colors = null;
        }
        categoryKey = (i & 2) != 0 ? "" : categoryKey;
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        this.LIZ = colors;
        this.LIZIZ = null;
        this.LIZJ = false;
    }
}
