package X;

import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CIx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C315680CIx {
    public final long LIZ;
    public final List<ILinkPlayerInfoBridge> LIZIZ;
    public final SeiAppData LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C315680CIx)) {
            return false;
        }
        C315680CIx c315680CIx = (C315680CIx) obj;
        return this.LIZ == c315680CIx.LIZ && Intrinsics.areEqual(this.LIZIZ, c315680CIx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c315680CIx.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31;
        SeiAppData seiAppData = this.LIZJ;
        return iHashCode + (seiAppData == null ? 0 : seiAppData.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiLinkFeedStoreDataV2(roomId=");
        sb.append(this.LIZ);
        sb.append(", linkPlayerInfoList=");
        sb.append(this.LIZIZ);
        sb.append(", seiAppData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C315680CIx(long j, List<? extends ILinkPlayerInfoBridge> linkPlayerInfoList, SeiAppData seiAppData) {
        Intrinsics.checkNotNullParameter(linkPlayerInfoList, "linkPlayerInfoList");
        this.LIZ = j;
        this.LIZIZ = linkPlayerInfoList;
        this.LIZJ = seiAppData;
    }
}
