package X;

import com.bytedance.android.gamecp.business.comment.data.CommentEntranceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11i7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19616011i7 {
    public static final /* synthetic */ int LIZLLL = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final CommentEntranceInfo LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19616011i7)) {
            return false;
        }
        C19616011i7 c19616011i7 = (C19616011i7) obj;
        return Intrinsics.areEqual(this.LIZ, c19616011i7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19616011i7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19616011i7.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CommentEntranceInfo commentEntranceInfo = this.LIZJ;
        return iHashCode2 + (commentEntranceInfo != null ? commentEntranceInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentEditorPagePreloadData(gameId=");
        sb.append(this.LIZ);
        sb.append(", lastScoreEvaluationId=");
        sb.append(this.LIZIZ);
        sb.append(", entranceInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19616011i7(String gameId, String str, CommentEntranceInfo commentEntranceInfo) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        this.LIZ = gameId;
        this.LIZIZ = str;
        this.LIZJ = commentEntranceInfo;
    }
}
