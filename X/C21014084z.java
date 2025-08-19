package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.084z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21014084z implements InterfaceC941860aVZ {
    public final float LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21014084z) {
            return CheckNpe.checkEqual(((C21014084z) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GridTriptychBannerConfig:%s,%s,%s", LIZ());
    }

    @Override // X.InterfaceC941860aVZ
    public final float getTitleTextSize() {
        return this.LIZ;
    }

    public C21014084z(int i, float f) {
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LIZ = f;
        this.LIZIZ = i;
        this.LIZJ = iRoundToInt;
    }
}
