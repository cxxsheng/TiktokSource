package X;

import com.ss.android.ugc.aweme.goldbooster_api.model.PopType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WJ2, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WJ2 {
    public final PopType LIZ;
    public final String LIZIZ;
    public int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0WJ2) {
            return CheckNpe.checkEqual(((C0WJ2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DialogInfo:%s,%s,%s", LIZ());
    }

    public C0WJ2(PopType popType, String key, int i) {
        Intrinsics.checkNotNullParameter(popType, "popType");
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = popType;
        this.LIZIZ = key;
        this.LIZJ = i;
    }
}
