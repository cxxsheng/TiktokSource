package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.IMShareChannelModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eAS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1082530eAS {
    public final long LIZ;
    public final ShareChannelModel LIZIZ;
    public final List<IMShareChannelModel> LIZJ;
    public final List<IMContact> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1082530eAS)) {
            return false;
        }
        C1082530eAS c1082530eAS = (C1082530eAS) obj;
        return this.LIZ == c1082530eAS.LIZ && Intrinsics.areEqual(this.LIZIZ, c1082530eAS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1082530eAS.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1082530eAS.LIZLLL);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        List<IMContact> list = this.LIZLLL;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpDateData(dialogKey=");
        sb.append(this.LIZ);
        sb.append(", subModel=");
        sb.append(this.LIZIZ);
        sb.append(", viewList=");
        sb.append(this.LIZJ);
        sb.append(", blackContactList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1082530eAS(long j, ShareChannelModel subModel, List<? extends IMShareChannelModel> viewList, List<? extends IMContact> list) {
        Intrinsics.checkNotNullParameter(subModel, "subModel");
        Intrinsics.checkNotNullParameter(viewList, "viewList");
        this.LIZ = j;
        this.LIZIZ = subModel;
        this.LIZJ = viewList;
        this.LIZLLL = list;
    }
}
