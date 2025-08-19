package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ldy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C551910Ldy {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public int LJFF;
    public int LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C551910Ldy) {
            return CheckNpe.checkEqual(((C551910Ldy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GifSearchRequest:%s,%s,%s,%s,%s", LIZ());
    }

    public C551910Ldy(String keyword, String source, String targetUid, String conversationId, int i) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(targetUid, "targetUid");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = keyword;
        this.LIZIZ = source;
        this.LIZJ = targetUid;
        this.LIZLLL = conversationId;
        this.LJ = i;
    }
}
