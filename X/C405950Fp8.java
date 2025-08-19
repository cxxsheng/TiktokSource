package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fp8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405950Fp8 {
    public final int LIZ;
    public final String LIZIZ;

    public C405950Fp8() {
        this(0);
    }

    public static C405950Fp8 LIZ(int i, String expireTimeStr) {
        Intrinsics.checkNotNullParameter(expireTimeStr, "expireTimeStr");
        return new C405950Fp8(i, expireTimeStr);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C405950Fp8) {
            return CheckNpe.checkEqual(((C405950Fp8) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExpireTimeUi:%s,%s", LIZIZ());
    }

    public /* synthetic */ C405950Fp8(int i) {
        this(8, "");
    }

    public C405950Fp8(int i, String expireTimeStr) {
        Intrinsics.checkNotNullParameter(expireTimeStr, "expireTimeStr");
        this.LIZ = i;
        this.LIZIZ = expireTimeStr;
    }
}
