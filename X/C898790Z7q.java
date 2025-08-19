package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashSet;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z7q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C898790Z7q {
    public final String LIZ;
    public final HashSet<String> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C898790Z7q) {
            return CheckNpe.checkEqual(((C898790Z7q) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreloadCacheHitStatus:%s,%s", LIZ());
    }

    public C898790Z7q(HashSet hitStatus, String cardTypeName) {
        Intrinsics.checkNotNullParameter(cardTypeName, "cardTypeName");
        Intrinsics.checkNotNullParameter(hitStatus, "hitStatus");
        this.LIZ = cardTypeName;
        this.LIZIZ = hitStatus;
    }
}
