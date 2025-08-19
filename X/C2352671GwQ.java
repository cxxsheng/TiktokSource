package X;

import com.bytedance.jedi.arch.ext.list.Payload;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GwQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2352671GwQ<T> {
    public final List<T> LIZ;
    public final Payload LIZIZ;
    public final LogPbBean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2352671GwQ)) {
            return false;
        }
        C2352671GwQ c2352671GwQ = (C2352671GwQ) obj;
        return Intrinsics.areEqual(this.LIZ, c2352671GwQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2352671GwQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2352671GwQ.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        LogPbBean logPbBean = this.LIZJ;
        return iHashCode + (logPbBean == null ? 0 : logPbBean.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QuickGifWidgetData(dataList=");
        sb.append(this.LIZ);
        sb.append(", payload=");
        sb.append(this.LIZIZ);
        sb.append(", logPb=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2352671GwQ(List<T> dataList, Payload payload, LogPbBean logPbBean) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.LIZ = dataList;
        this.LIZIZ = payload;
        this.LIZJ = logPbBean;
    }
}
