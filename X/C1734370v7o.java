package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.model.GifReplyBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v7o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1734370v7o {
    public final List<GifReplyBean> LIZ;
    public final boolean LIZIZ = false;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1734370v7o)) {
            return false;
        }
        C1734370v7o c1734370v7o = (C1734370v7o) obj;
        return Intrinsics.areEqual(this.LIZ, c1734370v7o.LIZ) && this.LIZIZ == c1734370v7o.LIZIZ && this.LIZJ == c1734370v7o.LIZJ;
    }

    public final int hashCode() {
        List<GifReplyBean> list = this.LIZ;
        return ((((list == null ? 0 : list.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataEvent(data=");
        sb.append(this.LIZ);
        sb.append(", loadMore=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1734370v7o(List list, boolean z) {
        this.LIZ = list;
        this.LIZJ = z;
    }
}
