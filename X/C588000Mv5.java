package X;

import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mv5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C588000Mv5 {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZ;
    public final HomePageDTO LIZIZ;
    public final ECHybridListDTO LIZJ;
    public final ECHybridListVO LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C588000Mv5)) {
            return false;
        }
        C588000Mv5 c588000Mv5 = (C588000Mv5) obj;
        return Intrinsics.areEqual(this.LIZ, c588000Mv5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c588000Mv5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c588000Mv5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c588000Mv5.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        HomePageDTO homePageDTO = this.LIZIZ;
        int iHashCode2 = (iHashCode + (homePageDTO == null ? 0 : homePageDTO.hashCode())) * 31;
        ECHybridListDTO eCHybridListDTO = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (eCHybridListDTO == null ? 0 : eCHybridListDTO.hashCode())) * 31;
        ECHybridListVO eCHybridListVO = this.LIZLLL;
        return iHashCode3 + (eCHybridListVO != null ? eCHybridListVO.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallSaasApiResult(originResult=");
        sb.append(this.LIZ);
        sb.append(", homepageDto=");
        sb.append(this.LIZIZ);
        sb.append(", listDto=");
        sb.append(this.LIZJ);
        sb.append(", listVo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C588000Mv5(String originResult, HomePageDTO homePageDTO, ECHybridListDTO eCHybridListDTO, ECHybridListVO eCHybridListVO) {
        Intrinsics.checkNotNullParameter(originResult, "originResult");
        this.LIZ = originResult;
        this.LIZIZ = homePageDTO;
        this.LIZJ = eCHybridListDTO;
        this.LIZLLL = eCHybridListVO;
    }
}
