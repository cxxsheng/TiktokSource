package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv3.matchpurchase.model.CombinationVO;
import com.bytedance.android.shopping.anchorv4.dto.base.Link;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYD, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CYD {
    public final String LIZ;
    public final String LIZIZ;
    public final List<ECUrlModel> LIZJ;
    public final Link LIZLLL;
    public final CombinationVO LJ;
    public final ECUrlModel LJFF;

    public C0CYD() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CYD)) {
            return false;
        }
        C0CYD c0cyd = (C0CYD) obj;
        return Intrinsics.areEqual(this.LIZ, c0cyd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cyd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0cyd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0cyd.LIZLLL) && Intrinsics.areEqual(this.LJ, c0cyd.LJ) && Intrinsics.areEqual(this.LJFF, c0cyd.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        Link link = this.LIZLLL;
        int iHashCode2 = (iHashCode + (link == null ? 0 : link.hashCode())) * 31;
        CombinationVO combinationVO = this.LJ;
        int iHashCode3 = (iHashCode2 + (combinationVO == null ? 0 : combinationVO.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.LJFF;
        return iHashCode3 + (eCUrlModel != null ? eCUrlModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupImage(title=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", images=");
        sb.append(this.LIZJ);
        sb.append(", specialLink=");
        sb.append(this.LIZLLL);
        sb.append(", combinationVO=");
        sb.append(this.LJ);
        sb.append(", entryIcon=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CYD(String title, String type, List images, Link link, CombinationVO combinationVO, ECUrlModel eCUrlModel, int i) {
        link = (i & 8) != 0 ? null : link;
        combinationVO = (i & 16) != 0 ? null : combinationVO;
        eCUrlModel = (i & 32) != 0 ? null : eCUrlModel;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(images, "images");
        this.LIZ = title;
        this.LIZIZ = type;
        this.LIZJ = images;
        this.LIZLLL = link;
        this.LJ = combinationVO;
        this.LJFF = eCUrlModel;
    }
}
