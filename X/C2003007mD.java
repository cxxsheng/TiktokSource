package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07mD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2003007mD {
    public final List<Aweme> LIZ;
    public final boolean LIZIZ = true;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2003007mD)) {
            return false;
        }
        C2003007mD c2003007mD = (C2003007mD) obj;
        return Intrinsics.areEqual(this.LIZ, c2003007mD.LIZ) && this.LIZIZ == c2003007mD.LIZIZ;
    }

    public final int hashCode() {
        List<Aweme> list = this.LIZ;
        return ((list == null ? 0 : list.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadWatchHistoryResult(list=");
        sb.append(this.LIZ);
        sb.append(", loadingFinish=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2003007mD(List list) {
        this.LIZ = list;
    }
}
