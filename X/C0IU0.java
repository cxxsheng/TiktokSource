package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IU0, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IU0 extends CommentChangeEvent {
    public final Map<String, List<AbstractC1046500dEL>> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0IU0) && Intrinsics.areEqual(this.LIZIZ, ((C0IU0) obj).LIZIZ);
    }

    public final int hashCode() {
        Map<String, List<AbstractC1046500dEL>> map = this.LIZIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChunkDataUpdateComment(changeData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0IU0(Map<String, ? extends List<AbstractC1046500dEL>> map) {
        super(null);
        this.LIZIZ = map;
    }
}
