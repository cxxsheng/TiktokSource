package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UcZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780360UcZ {
    public final Aweme LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C780360UcZ)) {
            return false;
        }
        C780360UcZ c780360UcZ = (C780360UcZ) obj;
        return Intrinsics.areEqual(this.LIZ, c780360UcZ.LIZ) && this.LIZIZ == c780360UcZ.LIZIZ && Intrinsics.areEqual(this.LIZJ, c780360UcZ.LIZJ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (((aweme == null ? 0 : aweme.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentListHiddenTriggerParam(aweme=");
        sb.append(this.LIZ);
        sb.append(", isCommentSuccess=");
        sb.append(this.LIZIZ);
        sb.append(", eventType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C780360UcZ(Aweme aweme, boolean z, String str) {
        this.LIZ = aweme;
        this.LIZIZ = z;
        this.LIZJ = str;
    }
}
