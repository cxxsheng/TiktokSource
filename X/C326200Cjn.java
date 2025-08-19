package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cjn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326200Cjn {
    public final C326220Cjp LIZ;
    public final Object LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C326200Cjn) {
            return CheckNpe.checkEqual(((C326200Cjn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CacheValue:%s,%s", LIZ());
    }

    public C326200Cjn(C326220Cjp card, Object cacheId) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(cacheId, "cacheId");
        this.LIZ = card;
        this.LIZIZ = cacheId;
    }
}
