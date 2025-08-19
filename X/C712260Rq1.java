package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rq1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C712260Rq1 {
    public final String LIZ;
    public final float LIZIZ;
    public final float LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C712260Rq1) {
            return CheckNpe.checkEqual(((C712260Rq1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BeautyParams$Tag:%s,%s,%s", LIZ());
    }

    public C712260Rq1(String key, float f, float f2) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
        this.LIZIZ = f;
        this.LIZJ = f2;
    }
}
