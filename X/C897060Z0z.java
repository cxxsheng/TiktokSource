package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z0z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C897060Z0z {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C897060Z0z) {
            return CheckNpe.checkEqual(((C897060Z0z) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchAiOriginalStatusModuleConfig:%s,%s,%s", LIZ());
    }

    public C897060Z0z(String docKey, String authorId, String enterFrom) {
        Intrinsics.checkNotNullParameter(docKey, "docKey");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = docKey;
        this.LIZIZ = authorId;
        this.LIZJ = enterFrom;
    }
}
