package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ewo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301951Ewo {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2301951Ewo) {
            return CheckNpe.checkEqual(((C2301951Ewo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FamiliarNormalMobParam:%s,%s,%s,%s,%s", LIZ());
    }

    public C2301951Ewo(String shootWay, String creationId, String contentType, String contentSource, String enterFrom) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(contentSource, "contentSource");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = shootWay;
        this.LIZIZ = creationId;
        this.LIZJ = contentType;
        this.LIZLLL = contentSource;
        this.LJ = enterFrom;
    }
}
