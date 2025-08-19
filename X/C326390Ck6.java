package X;

import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonVO;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryVO;
import com.bytedance.android.shopping.anchorv4.nav.controls.TopRightControlsVO;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ck6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326390Ck6 {
    public final List<ISlcAdapterItem> LIZ;
    public final BottomButtonVO LIZIZ;
    public final TopRightControlsVO LIZJ;
    public final GalleryVO LIZLLL;

    public C326390Ck6() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C326390Ck6)) {
            return false;
        }
        C326390Ck6 c326390Ck6 = (C326390Ck6) obj;
        return Intrinsics.areEqual(this.LIZ, c326390Ck6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c326390Ck6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c326390Ck6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c326390Ck6.LIZLLL);
    }

    public final int hashCode() {
        List<ISlcAdapterItem> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        BottomButtonVO bottomButtonVO = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bottomButtonVO == null ? 0 : bottomButtonVO.hashCode())) * 31;
        TopRightControlsVO topRightControlsVO = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (topRightControlsVO == null ? 0 : topRightControlsVO.hashCode())) * 31;
        GalleryVO galleryVO = this.LIZLLL;
        return iHashCode3 + (galleryVO != null ? galleryVO.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefreshFrameData(componentVOS=");
        sb.append(this.LIZ);
        sb.append(", bottomButtonVO=");
        sb.append(this.LIZIZ);
        sb.append(", topRightControlsVO=");
        sb.append(this.LIZJ);
        sb.append(", galleryVO=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C326390Ck6(List list, BottomButtonVO bottomButtonVO, GalleryVO galleryVO) {
        this.LIZ = list;
        this.LIZIZ = bottomButtonVO;
        this.LIZJ = null;
        this.LIZLLL = galleryVO;
    }
}
