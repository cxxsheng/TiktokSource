package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10SJ, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10SJ {
    public final int LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final String LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileTabItemState(tabType=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", showSortIcon=");
        sb.append(this.LIZJ);
        sb.append(", showLockIcon=");
        sb.append(this.LIZLLL);
        sb.append(", showQuickToTop=");
        sb.append(this.LJ);
        sb.append(", quickToTopAnim=");
        sb.append(this.LJFF);
        sb.append(", hintText=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int i;
        int i2;
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        int i3 = 1231;
        if (this.LIZJ) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i4 = (iHashCode + i) * 31;
        if (this.LIZLLL) {
            i2 = 1231;
        } else {
            i2 = 1237;
        }
        int i5 = (i4 + i2) * 31;
        if (!this.LJ) {
            i3 = 1237;
        }
        return i5 + i3;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C10SJ.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabItemState");
        C10SJ c10sj = (C10SJ) obj;
        if (this.LIZ == c10sj.LIZ && Intrinsics.areEqual(this.LIZIZ, c10sj.LIZIZ) && this.LIZJ == c10sj.LIZJ && this.LIZLLL == c10sj.LIZLLL && this.LJ == c10sj.LJ && Intrinsics.areEqual(this.LJI, c10sj.LJI)) {
            return true;
        }
        return false;
    }

    public C10SJ(String title, String hintText, boolean z, boolean z2, int i, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        this.LIZ = i;
        this.LIZIZ = title;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = z4;
        this.LJI = hintText;
    }

    public static C10SJ LIZ(C10SJ c10sj, int i, String str, boolean z, boolean z2, boolean z3, String str2, int i2) {
        boolean z4;
        String hintText = str2;
        boolean z5 = z3;
        boolean z6 = z2;
        boolean z7 = z;
        String title = str;
        int i3 = i;
        if ((i2 & 1) != 0) {
            i3 = c10sj.LIZ;
        }
        if ((i2 & 2) != 0) {
            title = c10sj.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            z7 = c10sj.LIZJ;
        }
        if ((i2 & 8) != 0) {
            z6 = c10sj.LIZLLL;
        }
        if ((i2 & 16) != 0) {
            z5 = c10sj.LJ;
        }
        if ((i2 & 32) != 0) {
            z4 = c10sj.LJFF;
        } else {
            z4 = false;
        }
        if ((i2 & 64) != 0) {
            hintText = c10sj.LJI;
        }
        c10sj.getClass();
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        return new C10SJ(title, hintText, z7, z6, i3, z5, z4);
    }
}
