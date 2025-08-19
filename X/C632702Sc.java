package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Sc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C632702Sc {
    public final int LIZ;
    public final Object LIZIZ;
    public final List<Object> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C632702Sc)) {
            return false;
        }
        C632702Sc c632702Sc = (C632702Sc) obj;
        return this.LIZ == c632702Sc.LIZ && Intrinsics.areEqual(this.LIZIZ, c632702Sc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c632702Sc.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Object obj = this.LIZIZ;
        int iHashCode = (i + (obj == null ? 0 : obj.hashCode())) * 31;
        List<Object> list = this.LIZJ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectionData(type=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", listData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C632702Sc(int i, FeedItemList feedItemList, List list) {
        this.LIZ = i;
        this.LIZIZ = feedItemList;
        this.LIZJ = list;
    }
}
