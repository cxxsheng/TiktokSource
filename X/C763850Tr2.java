package X;

import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tr2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C763850Tr2 {
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final Drawable LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C763850Tr2)) {
            return false;
        }
        C763850Tr2 c763850Tr2 = (C763850Tr2) obj;
        return Intrinsics.areEqual(this.LIZ, c763850Tr2.LIZ) && this.LIZIZ == c763850Tr2.LIZIZ && Intrinsics.areEqual(this.LIZJ, c763850Tr2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c763850Tr2.LIZLLL) && this.LJ == c763850Tr2.LJ && this.LJFF == c763850Tr2.LJFF && Intrinsics.areEqual(this.LJI, c763850Tr2.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31;
        Drawable drawable = this.LIZLLL;
        int iHashCode2 = (((((iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31) + this.LJ) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        String str = this.LJI;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniBottomBarPublishQuickStoryStates(name=");
        sb.append(this.LIZ);
        sb.append(", shouldHideQuickPublish=");
        sb.append(this.LIZIZ);
        sb.append(", quickPublishText=");
        sb.append(this.LIZJ);
        sb.append(", quickPublishBackground=");
        sb.append(this.LIZLLL);
        sb.append(", quickPublishTextColor=");
        sb.append(this.LJ);
        sb.append(", changeQuickPublishButtonClick=");
        sb.append(this.LJFF);
        sb.append(", shootWay=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C763850Tr2 LIZ(C763850Tr2 c763850Tr2, boolean z, String str, int i) {
        String name;
        Drawable drawable;
        int i2;
        boolean z2;
        String quickPublishText = str;
        boolean z3 = z;
        String str2 = null;
        if ((i & 1) != 0) {
            name = c763850Tr2.LIZ;
        } else {
            name = null;
        }
        if ((i & 2) != 0) {
            z3 = c763850Tr2.LIZIZ;
        }
        if ((i & 4) != 0) {
            quickPublishText = c763850Tr2.LIZJ;
        }
        if ((i & 8) != 0) {
            drawable = c763850Tr2.LIZLLL;
        } else {
            drawable = null;
        }
        if ((i & 16) != 0) {
            i2 = c763850Tr2.LJ;
        } else {
            i2 = 0;
        }
        if ((i & 32) != 0) {
            z2 = c763850Tr2.LJFF;
        } else {
            z2 = false;
        }
        if ((i & 64) != 0) {
            str2 = c763850Tr2.LJI;
        }
        c763850Tr2.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(quickPublishText, "quickPublishText");
        return new C763850Tr2(name, z3, quickPublishText, drawable, i2, z2, str2);
    }

    public C763850Tr2(String name, boolean z, String quickPublishText, Drawable drawable, int i, boolean z2, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(quickPublishText, "quickPublishText");
        this.LIZ = name;
        this.LIZIZ = z;
        this.LIZJ = quickPublishText;
        this.LIZLLL = drawable;
        this.LJ = i;
        this.LJFF = z2;
        this.LJI = str;
    }
}
