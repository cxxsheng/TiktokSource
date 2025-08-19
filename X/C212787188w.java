package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.188w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212787188w {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final List<C289810BHk> LJI;

    public C212787188w() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C212787188w) {
            return CheckNpe.checkEqual(((C212787188w) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnnounceDialogState:%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C212787188w(int i) {
        this(8, 0, 0, 0, "确认添加", new ArrayList(), true);
    }

    public static C212787188w LIZ(C212787188w c212787188w, List dataList) {
        int i = c212787188w.LIZJ;
        boolean z = c212787188w.LIZLLL;
        int i2 = c212787188w.LJ;
        String linkBtnText = c212787188w.LJFF;
        c212787188w.getClass();
        Intrinsics.checkNotNullParameter(linkBtnText, "linkBtnText");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        return new C212787188w(8, 0, i, i2, linkBtnText, dataList, z);
    }

    public C212787188w(int i, int i2, int i3, int i4, String linkBtnText, List dataList, boolean z) {
        Intrinsics.checkNotNullParameter(linkBtnText, "linkBtnText");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = z;
        this.LJ = i4;
        this.LJFF = linkBtnText;
        this.LJI = dataList;
    }
}
