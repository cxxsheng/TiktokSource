package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.139F, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C139F {
    public static final C139F LIZLLL = new C139F(-1, "Default", 1.0f);
    public final int LIZ;
    public final String LIZIZ;
    public final float LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C139F) {
            return CheckNpe.checkEqual(((C139F) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PredictState:%s,%s,%s", LIZ());
    }

    public C139F(int i, String name, float f) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = i;
        this.LIZIZ = name;
        this.LIZJ = f;
    }
}
