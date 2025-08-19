package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.LogPbBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WrF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C840420WrF {
    public final Integer LIZ;
    public final String LIZIZ;
    public final UrlModel LIZJ;
    public final transient LogPbBean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C840420WrF)) {
            return false;
        }
        C840420WrF c840420WrF = (C840420WrF) obj;
        return Intrinsics.areEqual(this.LIZ, c840420WrF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c840420WrF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c840420WrF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c840420WrF.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        UrlModel urlModel = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        LogPbBean logPbBean = this.LIZLLL;
        return iHashCode3 + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAiIdeaItemData(index=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(", image=");
        sb.append(this.LIZJ);
        sb.append(", logPb=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C840420WrF(Integer num, String str, UrlModel urlModel, LogPbBean logPbBean) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = urlModel;
        this.LIZLLL = logPbBean;
    }
}
