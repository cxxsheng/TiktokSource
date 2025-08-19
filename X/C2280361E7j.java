package X;

import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1E7j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2280361E7j {
    public Map<String, C2280421E7p> LIZ;
    public final /* synthetic */ C2280321E7f LIZIZ;

    public final C1ERC LIZ() {
        C2280321E7f c2280321E7f = this.LIZIZ;
        if (c2280321E7f.LIZ != null) {
            return new C1ERC(c2280321E7f);
        }
        throw new IllegalArgumentException("No KFImage provided!");
    }

    public C2280361E7j(C2280321E7f c2280321E7f) {
        this.LIZIZ = c2280321E7f;
    }

    public final void LIZIZ(Pair... pairArr) {
        this.LIZ = new HashMap();
        for (Pair pair : pairArr) {
            Map<String, C2280421E7p> map = this.LIZ;
            Object obj = pair.first;
            Pair pair2 = (Pair) pair.second;
            ((HashMap) map).put(obj, new C2280421E7p((Drawable) pair2.first, (Matrix) pair2.second));
        }
    }
}
