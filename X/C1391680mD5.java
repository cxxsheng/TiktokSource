package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.core.BeautyCategoryGender;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0mD5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1391680mD5 {
    public final C1390790mBe LIZ;
    public final C1391920mDT LIZIZ;
    public final List<C1391640mD1> LIZJ;
    public final List<C1391680mD5> LIZLLL;
    public final C1391690mD6 LJ;

    public C1391680mD5() {
        this(null, null, null, 31);
    }

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1391680mD5) {
            return CheckNpe.checkEqual(((C1391680mD5) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CXCategoryBeauty:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LJ() {
        String strLIZLLL;
        String strLIZJ = this.LIZIZ.LIZJ();
        if (strLIZJ == null || StringsKt__StringsKt.isBlank(strLIZJ) || (strLIZLLL = this.LIZIZ.LIZLLL()) == null || StringsKt__StringsKt.isBlank(strLIZLLL)) {
            return false;
        }
        return true;
    }

    public final void LIZ() {
        Iterator<T> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            ((C1391640mD1) it.next()).LIZIZ();
        }
        Iterator<T> it2 = this.LIZLLL.iterator();
        while (it2.hasNext()) {
            ((C1391680mD5) it2.next()).LIZ();
        }
        this.LJ.LIZ = false;
    }

    public final C1391640mD1 LIZIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = this.LIZJ.iterator();
        while (true) {
            Object obj = null;
            if (it.hasNext()) {
                C1391640mD1 c1391640mD1 = (C1391640mD1) it.next();
                if (Intrinsics.areEqual(c1391640mD1.LJI(), id)) {
                    return c1391640mD1;
                }
                if (c1391640mD1.LJIIJJI()) {
                    Iterator<T> it2 = c1391640mD1.LIZJ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        if (Intrinsics.areEqual(((C1391640mD1) next).LJI(), id)) {
                            obj = next;
                            break;
                        }
                    }
                    C1391640mD1 c1391640mD12 = (C1391640mD1) obj;
                    if (c1391640mD12 != null) {
                        return c1391640mD12;
                    }
                }
            } else {
                Iterator<T> it3 = this.LIZLLL.iterator();
                while (it3.hasNext()) {
                    C1391640mD1 c1391640mD1LIZIZ = ((C1391680mD5) it3.next()).LIZIZ(id);
                    if (c1391640mD1LIZIZ != null) {
                        return c1391640mD1LIZIZ;
                    }
                }
                return null;
            }
        }
    }

    public static final C1391680mD5 LIZJ(C1391680mD5 c1391680mD5, String str) {
        Object next;
        Iterator<T> it = c1391680mD5.LIZLLL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C1391680mD5) next).LIZ.LIZIZ, str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1391680mD5 c1391680mD52 = (C1391680mD5) next;
        if (c1391680mD52 != null) {
            return c1391680mD52;
        }
        Iterator<T> it2 = c1391680mD5.LIZLLL.iterator();
        while (it2.hasNext()) {
            C1391680mD5 c1391680mD5LIZJ = LIZJ((C1391680mD5) it2.next(), str);
            if (c1391680mD5LIZJ != null) {
                return c1391680mD5LIZJ;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1391680mD5(C1390790mBe c1390790mBe, C1391920mDT c1391920mDT, List list, int i) {
        ArrayList categoryChildren;
        C1390790mBe categoryInfo = c1390790mBe;
        List items = list;
        C1391920mDT categoryBeautyExtra = c1391920mDT;
        categoryInfo = (i & 1) != 0 ? new C1390790mBe((String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), 7) : categoryInfo;
        categoryBeautyExtra = (i & 2) != 0 ? new C1391920mDT(ProfileManager.VERSION, false, false, false, BeautyCategoryGender.MALE.getFlag(), false, false, "", "", "", "", false) : categoryBeautyExtra;
        items = (i & 4) != 0 ? new ArrayList() : items;
        if ((i & 8) != 0) {
            categoryChildren = new ArrayList();
        } else {
            categoryChildren = null;
        }
        C1391690mD6 uiState = (i & 16) != 0 ? new C1391690mD6() : null;
        Intrinsics.checkNotNullParameter(categoryInfo, "categoryInfo");
        Intrinsics.checkNotNullParameter(categoryBeautyExtra, "categoryBeautyExtra");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(categoryChildren, "categoryChildren");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        this.LIZ = categoryInfo;
        this.LIZIZ = categoryBeautyExtra;
        this.LIZJ = items;
        this.LIZLLL = categoryChildren;
        this.LJ = uiState;
    }
}
