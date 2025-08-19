package X;

import com.ss.android.ugc.aweme.im.proto.InsertNoticeContent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bFH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970200bFH {
    public final long LIZ;
    public final String LIZIZ;
    public final List<InsertNoticeContent> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C970200bFH) {
            return CheckNpe.checkEqual(((C970200bFH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PushInsertNoticeEvent:%s,%s,%s", LIZ());
    }

    public C970200bFH(long j, String conversationId, List<InsertNoticeContent> insertNotices) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(insertNotices, "insertNotices");
        this.LIZ = j;
        this.LIZIZ = conversationId;
        this.LIZJ = insertNotices;
    }
}
