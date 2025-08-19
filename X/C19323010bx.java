package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10bx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19323010bx {
    public int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public int LJ;
    public final float LJFF;
    public int LJI;
    public boolean LJII;

    public C19323010bx() {
        this(0, 0, 63);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Float.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19323010bx) {
            return CheckNpe.checkEqual(((C19323010bx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RelationPostAwemeConfig$PostUIConfig:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C19323010bx(int i, int i2, int i3) {
        int iRoundToInt;
        int iRoundToInt2;
        float f;
        if ((i3 & 1) != 0) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = 0;
        }
        if ((i3 & 2) != 0) {
            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt2 = 0;
        }
        i = (i3 & 4) != 0 ? 0 : i;
        i2 = (i3 & 8) != 0 ? 0 : i2;
        int iRoundToInt3 = (i3 & 16) != 0 ? MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) : 0;
        if ((i3 & 32) != 0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.LIZ = iRoundToInt;
        this.LIZIZ = iRoundToInt2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = iRoundToInt3;
        this.LJFF = f;
        this.LJI = -1;
    }
}
