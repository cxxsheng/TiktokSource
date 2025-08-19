package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dxe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1074590dxe {
    public final C1074600dxf LIZ;
    public final C409850FvQ LIZIZ;
    public final C1074640dxj LIZJ;
    public final C1074620dxh LIZLLL;
    public final C853750XUk LJ;
    public final C1074630dxi LJFF;
    public final C1074650dxk LJI;
    public final C859560Xh1 LJII;
    public final C409860FvR LJIIIIZZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1074590dxe) {
            return CheckNpe.checkEqual(((C1074590dxe) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Value:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1074590dxe(C1074600dxf containerView, C409850FvQ headIcon, C1074640dxj prefixText, C1074620dxh delimiter1, C853750XUk word, C1074630dxi delimiter2, C1074650dxk suffixText, C859560Xh1 tailText, C409860FvR tailIcon) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(headIcon, "headIcon");
        Intrinsics.checkNotNullParameter(prefixText, "prefixText");
        Intrinsics.checkNotNullParameter(delimiter1, "delimiter1");
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(delimiter2, "delimiter2");
        Intrinsics.checkNotNullParameter(suffixText, "suffixText");
        Intrinsics.checkNotNullParameter(tailText, "tailText");
        Intrinsics.checkNotNullParameter(tailIcon, "tailIcon");
        this.LIZ = containerView;
        this.LIZIZ = headIcon;
        this.LIZJ = prefixText;
        this.LIZLLL = delimiter1;
        this.LJ = word;
        this.LJFF = delimiter2;
        this.LJI = suffixText;
        this.LJII = tailText;
        this.LJIIIIZZ = tailIcon;
    }
}
