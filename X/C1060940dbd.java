package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.CommentEmoji;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dbd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1060940dbd {
    public final String LIZ;
    public final CommentEmoji LIZIZ;
    public final int LIZJ;
    public boolean LIZLLL = false;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1060940dbd)) {
            return false;
        }
        C1060940dbd c1060940dbd = (C1060940dbd) obj;
        return Intrinsics.areEqual(this.LIZ, c1060940dbd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1060940dbd.LIZIZ) && this.LIZJ == c1060940dbd.LIZJ && this.LIZLLL == c1060940dbd.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CommentEmoji commentEmoji = this.LIZIZ;
        return ((((iHashCode + (commentEmoji != null ? commentEmoji.hashCode() : 0)) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FastEmoji(aid=");
        sb.append(this.LIZ);
        sb.append(", emoji=");
        sb.append(this.LIZIZ);
        sb.append(", position=");
        sb.append(this.LIZJ);
        sb.append(", isMob=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1060940dbd(String str, CommentEmoji commentEmoji, int i) {
        this.LIZ = str;
        this.LIZIZ = commentEmoji;
        this.LIZJ = i;
    }
}
