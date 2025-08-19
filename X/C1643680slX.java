package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.platform.core.model.GiftSearchConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0slX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643680slX {
    public IImageModel LIZ;
    public C1643810slk LIZIZ;
    public List<? extends C1644710snC> LIZJ;
    public GiftSearchConfig LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1643680slX)) {
            return false;
        }
        C1643680slX c1643680slX = (C1643680slX) obj;
        return Intrinsics.areEqual(this.LIZ, c1643680slX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1643680slX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1643680slX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1643680slX.LIZLLL);
    }

    public final int hashCode() {
        IImageModel iImageModel = this.LIZ;
        int iHashCode = (iImageModel == null ? 0 : iImageModel.hashCode()) * 31;
        C1643810slk c1643810slk = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (c1643810slk == null ? 0 : c1643810slk.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        GiftSearchConfig giftSearchConfig = this.LIZLLL;
        return iHashCode2 + (giftSearchConfig != null ? giftSearchConfig.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftInfoCacheModel(giftEntranceIcon=");
        sb.append(this.LIZ);
        sb.append(", mExtraParam=");
        sb.append(this.LIZIZ);
        sb.append(", giftComboInfoList=");
        sb.append(this.LIZJ);
        sb.append(", giftSearchConfig=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1643680slX(List giftComboInfoList) {
        Intrinsics.checkNotNullParameter(giftComboInfoList, "giftComboInfoList");
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = giftComboInfoList;
        this.LIZLLL = null;
    }
}
