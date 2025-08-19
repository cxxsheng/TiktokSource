package X;

import com.ss.android.ugc.aweme.comment.root.ICommentGroupData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dNN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052100dNN implements ICommentGroupData {
    public final String LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1052100dNN) {
            return CheckNpe.checkEqual(((C1052100dNN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HotSpotViewPointGroupData:%s,%s", LIZ());
    }

    @Override // com.ss.android.ugc.aweme.comment.root.ICommentGroupData
    public final String getGroupId() {
        return this.LIZ;
    }

    public C1052100dNN(String sentenceId, long j) {
        Intrinsics.checkNotNullParameter(sentenceId, "sentenceId");
        this.LIZ = sentenceId;
        this.LIZIZ = j;
    }
}
