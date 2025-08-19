package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FyL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411660FyL implements C039G {
    public final List<Aweme> LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C411660FyL)) {
            return false;
        }
        C411660FyL c411660FyL = (C411660FyL) obj;
        return Intrinsics.areEqual(this.LIZ, c411660FyL.LIZ) && this.LIZIZ == c411660FyL.LIZIZ;
    }

    public final int hashCode() {
        List<Aweme> list = this.LIZ;
        return ((list == null ? 0 : list.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabRefreshResultPayload(list=");
        sb.append(this.LIZ);
        sb.append(", isMyProfile=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C411660FyL(List<Aweme> list, boolean z) {
        this.LIZ = list;
        this.LIZIZ = z;
    }
}
