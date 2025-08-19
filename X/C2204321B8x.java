package X;

import android.graphics.Rect;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B8x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2204321B8x implements C1B94 {
    public final WeakHashMap<C2204291B8u, Float> LIZ = new WeakHashMap<>();
    public String LIZIZ = "";
    public int LIZJ = -1;
    public boolean LIZLLL;

    public static boolean LJ(C2204291B8u c2204291B8u) {
        C09L0 c09l0;
        Object obj = c2204291B8u.a;
        if ((obj instanceof C09L0) && (c09l0 = (C09L0) obj) != null) {
            return c09l0.b;
        }
        return false;
    }

    public static int LIZJ(C2204291B8u c2204291B8u) {
        C09L0 c09l0;
        Object obj = c2204291B8u.a;
        if ((obj instanceof C09L0) && (c09l0 = (C09L0) obj) != null) {
            return c09l0.T();
        }
        return -1;
    }

    public final float LIZLLL(C2204291B8u c2204291B8u) {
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
        C09L0 c09l0;
        C09L0 c09l02;
        C09L0 c09l03;
        C09L0 c09l04;
        C10BM c10bm;
        Intrinsics.checkNotNullParameter(recyclerViewScrollStateHelper, "recyclerViewScrollStateHelper");
        Intrinsics.checkNotNullParameter(focusParent, "focusParent");
        Intrinsics.checkNotNullParameter(focusableCards, "focusableCards");
        if (this.LIZLLL) {
            return null;
        }
        Rect rectLIZ = focusParent.LIZ();
        ArrayList arrayList = new ArrayList();
        for (Object obj : focusableCards) {
            C1B93 c1b93 = ((C2204291B8u) obj).a;
            if ((c1b93 instanceof C09L0) || ((c1b93 instanceof C10BM) && (c10bm = (C10BM) c1b93) != null && c10bm.LLLLLJIL())) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            C109X.LIZIZ("PadLVTFocusStrategy", "no focusCard found");
            return null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C2204291B8u c2204291B8u = (C2204291B8u) it.next();
            WeakHashMap<C2204291B8u, Float> weakHashMap = this.LIZ;
            int[] iArr = C848670XAw.LIZ;
            weakHashMap.put(c2204291B8u, Float.valueOf(C848670XAw.LJ(rectLIZ, recyclerViewScrollStateHelper.v, c2204291B8u.LIZ())));
            if (this.LIZJ > 0 && LIZJ(c2204291B8u) == this.LIZJ && LIZLLL(c2204291B8u) < 0.7f) {
                this.LIZIZ = "";
                this.LIZJ = -1;
            }
        }
        if (this.LIZJ > 0 && (LIZJ((C2204291B8u) CollectionsKt___CollectionsKt.last((List) arrayList)) < this.LIZJ || LIZJ((C2204291B8u) CollectionsKt___CollectionsKt.first((List) arrayList)) > this.LIZJ)) {
            this.LIZIZ = "";
            this.LIZJ = -1;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C2204291B8u c2204291B8u2 = (C2204291B8u) it2.next();
            if (LIZJ(c2204291B8u2) < this.LIZJ && !LJ(c2204291B8u2) && LIZLLL(c2204291B8u2) >= 0.5f) {
                Object obj2 = c2204291B8u2.a;
                if ((obj2 instanceof C09L0) && (c09l04 = (C09L0) obj2) != null) {
                    c09l04.b = true;
                }
            }
            if ((LJ(c2204291B8u2) && LIZLLL(c2204291B8u2) < 0.5f) || LIZJ(c2204291B8u2) > this.LIZJ) {
                Object obj3 = c2204291B8u2.a;
                if ((obj3 instanceof C09L0) && (c09l03 = (C09L0) obj3) != null) {
                    c09l03.b = false;
                }
            }
        }
        Iterator it3 = arrayList.iterator();
        while (true) {
            if (it3.hasNext()) {
                next = it3.next();
                C2204291B8u c2204291B8u3 = (C2204291B8u) next;
                if (!LJ(c2204291B8u3)) {
                    Object obj4 = c2204291B8u3.a;
                    if (!(obj4 instanceof C09L0) || (c09l02 = (C09L0) obj4) == null || !c09l02.c) {
                        if (Intrinsics.areEqual(c2204291B8u3.LJJIJIIJI(), this.LIZIZ)) {
                            if (Math.abs(LIZLLL(c2204291B8u3) - 1.0f) < 0.001f) {
                                break;
                            }
                            Object obj5 = c2204291B8u3.a;
                            if ((obj5 instanceof C09L0) && (c09l0 = (C09L0) obj5) != null && c09l0.d) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            } else {
                next = null;
                break;
            }
        }
        C2204291B8u c2204291B8u4 = (C2204291B8u) next;
        if (c2204291B8u4 != null) {
            return c2204291B8u4;
        }
        Iterator it4 = arrayList.iterator();
        while (true) {
            if (it4.hasNext()) {
                next2 = it4.next();
                C2204291B8u c2204291B8u5 = (C2204291B8u) next2;
                if (!LJ(c2204291B8u5) && Math.abs(LIZLLL(c2204291B8u5) - 1.0f) < 0.001f) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        C2204291B8u c2204291B8u6 = (C2204291B8u) next2;
        if (c2204291B8u6 != null) {
            return c2204291B8u6;
        }
        Iterator it5 = arrayList.iterator();
        while (true) {
            if (it5.hasNext()) {
                next3 = it5.next();
                C2204291B8u c2204291B8u7 = (C2204291B8u) next3;
                if (!LJ(c2204291B8u7) && LIZLLL(c2204291B8u7) > 0.5f) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        C2204291B8u c2204291B8u8 = (C2204291B8u) next3;
        if (c2204291B8u8 == null) {
            return null;
        }
        return c2204291B8u8;
    }

    @Override // X.C1B94
    public final C2204291B8u LIZ(OScrollStateHelper oScrollStateHelper, C1B99 c1b99, List<C2204291B8u> list, CardContextState cardContextState) {
        return C1B92.LIZ(this, oScrollStateHelper, c1b99, list, cardContextState);
    }
}
