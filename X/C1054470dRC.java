package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dRC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054470dRC {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL), this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1054470dRC) {
            return CheckNpe.checkEqual(((C1054470dRC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CmtPicDeleteParams:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1054470dRC(String enterFrom, String groupId, String authorId, boolean z, String type, String pageId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        this.LIZ = enterFrom;
        this.LIZIZ = groupId;
        this.LIZJ = authorId;
        this.LIZLLL = z;
        this.LJ = type;
        this.LJFF = pageId;
    }
}
