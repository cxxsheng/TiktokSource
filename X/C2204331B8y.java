package X;

import android.graphics.Rect;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B8y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2204331B8y implements C1B94 {
    public final WeakHashMap<C2204291B8u, Float> LIZ = new WeakHashMap<>();

    public final float LIZJ(C2204291B8u c2204291B8u) {
        Float f = this.LIZ.get(c2204291B8u);
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    @Override // X.C1B94
    public final C2204291B8u LIZIZ(OScrollStateHelper recyclerViewScrollStateHelper, C1B99 focusParent, List<C2204291B8u> focusableCards) {
        Object next;
        Object next2;
        Object next3;
        Intrinsics.checkNotNullParameter(recyclerViewScrollStateHelper, "recyclerViewScrollStateHelper");
        Intrinsics.checkNotNullParameter(focusParent, "focusParent");
        Intrinsics.checkNotNullParameter(focusableCards, "focusableCards");
        Rect rectLIZ = focusParent.LIZ();
        for (C2204291B8u c2204291B8u : focusableCards) {
            WeakHashMap<C2204291B8u, Float> weakHashMap = this.LIZ;
            int[] iArr = C848670XAw.LIZ;
            weakHashMap.put(c2204291B8u, Float.valueOf(C848670XAw.LJ(rectLIZ, recyclerViewScrollStateHelper.v, c2204291B8u.LIZ())));
        }
        Iterator<T> it = focusableCards.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C2204291B8u) next).a instanceof C09KG) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C2204291B8u c2204291B8u2 = (C2204291B8u) next;
        if (c2204291B8u2 != null && Math.abs(LIZJ(c2204291B8u2) - 1.0f) < 0.001f) {
            return c2204291B8u2;
        }
        Iterator<T> it2 = focusableCards.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                C2204291B8u c2204291B8u3 = (C2204291B8u) next2;
                if (!(c2204291B8u3.a instanceof C09KG) && Math.abs(LIZJ(c2204291B8u3) - 1.0f) < 0.001f) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        C2204291B8u c2204291B8u4 = (C2204291B8u) next2;
        if (c2204291B8u4 != null) {
            return c2204291B8u4;
        }
        if (c2204291B8u2 != null && LIZJ(c2204291B8u2) > 0.5f) {
            return c2204291B8u2;
        }
        Iterator<T> it3 = focusableCards.iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                C2204291B8u c2204291B8u5 = (C2204291B8u) next3;
                if (!(c2204291B8u5.a instanceof C09KG) && LIZJ(c2204291B8u5) > 0.5f) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        C2204291B8u c2204291B8u6 = (C2204291B8u) next3;
        if (c2204291B8u6 == null) {
            return null;
        }
        return c2204291B8u6;
    }

    @Override // X.C1B94
    public final C2204291B8u LIZ(OScrollStateHelper oScrollStateHelper, C1B99 c1b99, List<C2204291B8u> list, CardContextState cardContextState) {
        return C1B92.LIZ(this, oScrollStateHelper, c1b99, list, cardContextState);
    }
}
