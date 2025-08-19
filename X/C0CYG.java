package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv4.voavhs.head.ScrollMoreText;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYG, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CYG implements C0CWR {
    public final List<ECUrlModel> LIZ;
    public final List<String> LIZIZ;
    public final ScrollMoreText LIZJ;
    public final boolean LIZLLL;
    public final List<String> LJ;

    @Override // X.C0CWR
    public final ECUrlModel LIZ() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CYG)) {
            return false;
        }
        C0CYG c0cyg = (C0CYG) obj;
        return Intrinsics.areEqual(this.LIZ, c0cyg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cyg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0cyg.LIZJ) && this.LIZLLL == c0cyg.LIZLLL && Intrinsics.areEqual(this.LJ, c0cyg.LJ);
    }

    @Override // X.C0CWR
    public final String getDescription() {
        return null;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        ScrollMoreText scrollMoreText = this.LIZJ;
        return ((((iHashCode + (scrollMoreText == null ? 0 : scrollMoreText.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuVO(skuImageList=");
        sb.append(this.LIZ);
        sb.append(", skuTitleList=");
        sb.append(this.LIZIZ);
        sb.append(", scrollMoreText=");
        sb.append(this.LIZJ);
        sb.append(", fullscreen=");
        sb.append(this.LIZLLL);
        sb.append(", findSameGoodsSchemaList=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0CWR
    public final List<ECUrlModel> LIZIZ() {
        return this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0CYG(List<? extends ECUrlModel> skuImageList, List<String> skuTitleList, ScrollMoreText scrollMoreText, boolean z, List<String> findSameGoodsSchemaList) {
        Intrinsics.checkNotNullParameter(skuImageList, "skuImageList");
        Intrinsics.checkNotNullParameter(skuTitleList, "skuTitleList");
        Intrinsics.checkNotNullParameter(findSameGoodsSchemaList, "findSameGoodsSchemaList");
        this.LIZ = skuImageList;
        this.LIZIZ = skuTitleList;
        this.LIZJ = scrollMoreText;
        this.LIZLLL = z;
        this.LJ = findSameGoodsSchemaList;
    }
}
