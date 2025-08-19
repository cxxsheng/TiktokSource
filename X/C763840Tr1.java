package X;

import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tr1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C763840Tr1 {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final Drawable LJ;
    public final int LJFF;
    public final boolean LJI;
    public final Drawable LJII;
    public final int LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C763840Tr1)) {
            return false;
        }
        C763840Tr1 c763840Tr1 = (C763840Tr1) obj;
        return Intrinsics.areEqual(this.LIZ, c763840Tr1.LIZ) && this.LIZIZ == c763840Tr1.LIZIZ && this.LIZJ == c763840Tr1.LIZJ && Intrinsics.areEqual(this.LIZLLL, c763840Tr1.LIZLLL) && Intrinsics.areEqual(this.LJ, c763840Tr1.LJ) && this.LJFF == c763840Tr1.LJFF && this.LJI == c763840Tr1.LJI && Intrinsics.areEqual(this.LJII, c763840Tr1.LJII) && this.LJIIIIZZ == c763840Tr1.LJIIIIZZ;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31;
        Drawable drawable = this.LJ;
        int iHashCode2 = (((((iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31) + this.LJFF) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        Drawable drawable2 = this.LJII;
        return ((iHashCode2 + (drawable2 != null ? drawable2.hashCode() : 0)) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniBottomBarStates(name=");
        sb.append(this.LIZ);
        sb.append(", shouldHideNextStep=");
        sb.append(this.LIZIZ);
        sb.append(", shouldHideQuickPublish=");
        sb.append(this.LIZJ);
        sb.append(", quickPublishText=");
        sb.append(this.LIZLLL);
        sb.append(", quickPublishBackground=");
        sb.append(this.LJ);
        sb.append(", quickPublishTextColor=");
        sb.append(this.LJFF);
        sb.append(", changeQuickPublishButtonClick=");
        sb.append(this.LJI);
        sb.append(", nextStepBackground=");
        sb.append(this.LJII);
        sb.append(", nextStepTextColor=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C763840Tr1 LIZ(C763840Tr1 c763840Tr1, boolean z, boolean z2, String str, int i) {
        String name;
        Drawable drawable;
        int i2;
        boolean z3;
        int i3;
        String quickPublishText = str;
        boolean z4 = z2;
        boolean z5 = z;
        Drawable drawable2 = null;
        if ((i & 1) != 0) {
            name = c763840Tr1.LIZ;
        } else {
            name = null;
        }
        if ((i & 2) != 0) {
            z5 = c763840Tr1.LIZIZ;
        }
        if ((i & 4) != 0) {
            z4 = c763840Tr1.LIZJ;
        }
        if ((i & 8) != 0) {
            quickPublishText = c763840Tr1.LIZLLL;
        }
        if ((i & 16) != 0) {
            drawable = c763840Tr1.LJ;
        } else {
            drawable = null;
        }
        if ((i & 32) != 0) {
            i2 = c763840Tr1.LJFF;
        } else {
            i2 = 0;
        }
        if ((i & 64) != 0) {
            z3 = c763840Tr1.LJI;
        } else {
            z3 = false;
        }
        if ((i & 128) != 0) {
            drawable2 = c763840Tr1.LJII;
        }
        if ((i & 256) != 0) {
            i3 = c763840Tr1.LJIIIIZZ;
        } else {
            i3 = 0;
        }
        c763840Tr1.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(quickPublishText, "quickPublishText");
        return new C763840Tr1(name, z5, z4, quickPublishText, drawable, i2, z3, drawable2, i3);
    }

    public C763840Tr1(String name, boolean z, boolean z2, String quickPublishText, Drawable drawable, int i, boolean z3, Drawable drawable2, int i2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(quickPublishText, "quickPublishText");
        this.LIZ = name;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = quickPublishText;
        this.LJ = drawable;
        this.LJFF = i;
        this.LJI = z3;
        this.LJII = drawable2;
        this.LJIIIIZZ = i2;
    }
}
