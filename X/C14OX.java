package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14OX, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14OX {
    public int LIZ;
    public final ArrayList<Integer> LIZIZ;
    public final ArrayList<String> LIZJ;

    public C14OX() {
        this(0, null, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14OX) {
            return CheckNpe.checkEqual(((C14OX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProfileNaviEditorCategoryListAdapter$ColorTitleInfo:%s,%s,%s", LIZ());
    }

    public C14OX(int i, ArrayList colorList, int i2) {
        ArrayList<Integer> colorProgresses;
        i = (i2 & 1) != 0 ? -1 : i;
        if ((i2 & 2) != 0) {
            colorProgresses = new ArrayList<>();
        } else {
            colorProgresses = null;
        }
        colorList = (i2 & 4) != 0 ? new ArrayList() : colorList;
        Intrinsics.checkNotNullParameter(colorProgresses, "colorProgresses");
        Intrinsics.checkNotNullParameter(colorList, "colorList");
        this.LIZ = i;
        this.LIZIZ = colorProgresses;
        this.LIZJ = colorList;
    }
}
