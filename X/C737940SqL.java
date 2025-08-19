package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SqL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C737940SqL {
    public final boolean LIZ;
    public final C737920SqJ LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C737940SqL) {
            return CheckNpe.checkEqual(((C737940SqL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TextStickerInputLayoutV3$EnterMobData:%s,%s", LIZ());
    }

    public C737940SqL(boolean z, C737920SqJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = z;
        this.LIZIZ = params;
    }
}
