package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zNA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1897650zNA {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1897650zNA) {
            return CheckNpe.checkEqual(((C1897650zNA) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChapterDetailContainerStates:%s,%s,%s", LIZIZ());
    }

    public C1897650zNA(String addDetailBtnText, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(addDetailBtnText, "addDetailBtnText");
        this.LIZ = addDetailBtnText;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }

    public static C1897650zNA LIZ(C1897650zNA c1897650zNA, String addDetailBtnText, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            addDetailBtnText = c1897650zNA.LIZ;
        }
        if ((i & 2) != 0) {
            z = c1897650zNA.LIZIZ;
        }
        if ((i & 4) != 0) {
            z2 = c1897650zNA.LIZJ;
        }
        c1897650zNA.getClass();
        Intrinsics.checkNotNullParameter(addDetailBtnText, "addDetailBtnText");
        return new C1897650zNA(addDetailBtnText, z, z2);
    }
}
