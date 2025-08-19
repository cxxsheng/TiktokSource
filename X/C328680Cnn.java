package X;

import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.shopping.anchorv4.components.PendantsComponentVO;
import com.bytedance.android.shopping.anchorv4.components.ShopFloatEntryVO;
import com.bytedance.android.shopping.anchorv4.components.SmallVideoWindowVO;
import com.bytedance.android.shopping.anchorv4.components.topbanner.HalfStrandVO;
import com.bytedance.android.shopping.anchorv4.dto.PendantContainer;
import com.bytedance.android.shopping.anchorv4.dto.QuestionnaireEntrance;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryVO;
import com.bytedance.android.shopping.anchorv4.dto.business.HeadMoreVideo;
import com.bytedance.android.shopping.anchorv4.floatwidget.replay.PlayBackEntryVO;
import com.bytedance.android.shopping.anchorv4.leftpan.LeftPanGuideVO;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cnn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328680Cnn {
    public final List<ISlcAdapterItem> LIZ;
    public final HalfStrandVO LIZIZ;
    public final SmallVideoWindowVO LIZJ;
    public final ShopFloatEntryVO LIZLLL;
    public final PlayBackEntryVO LJ;
    public final Map<String, PendantsComponentVO> LJFF;
    public final LeftPanGuideVO LJI;
    public final QuestionnaireEntrance LJII;
    public final PendantContainer LJIIIIZZ;
    public final GalleryVO LJIIIZ;
    public final HeadMoreVideo LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C328680Cnn)) {
            return false;
        }
        C328680Cnn c328680Cnn = (C328680Cnn) obj;
        return Intrinsics.areEqual(this.LIZ, c328680Cnn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c328680Cnn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c328680Cnn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c328680Cnn.LIZLLL) && Intrinsics.areEqual(this.LJ, c328680Cnn.LJ) && Intrinsics.areEqual(this.LJFF, c328680Cnn.LJFF) && Intrinsics.areEqual(this.LJI, c328680Cnn.LJI) && Intrinsics.areEqual(this.LJII, c328680Cnn.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c328680Cnn.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c328680Cnn.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c328680Cnn.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        HalfStrandVO halfStrandVO = this.LIZIZ;
        int iHashCode2 = (iHashCode + (halfStrandVO == null ? 0 : halfStrandVO.hashCode())) * 31;
        SmallVideoWindowVO smallVideoWindowVO = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (smallVideoWindowVO == null ? 0 : smallVideoWindowVO.hashCode())) * 31;
        ShopFloatEntryVO shopFloatEntryVO = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (shopFloatEntryVO == null ? 0 : shopFloatEntryVO.hashCode())) * 31;
        PlayBackEntryVO playBackEntryVO = this.LJ;
        int iHashCode5 = (iHashCode4 + (playBackEntryVO == null ? 0 : playBackEntryVO.hashCode())) * 31;
        Map<String, PendantsComponentVO> map = this.LJFF;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        LeftPanGuideVO leftPanGuideVO = this.LJI;
        int iHashCode7 = (iHashCode6 + (leftPanGuideVO == null ? 0 : leftPanGuideVO.hashCode())) * 31;
        QuestionnaireEntrance questionnaireEntrance = this.LJII;
        int iHashCode8 = (iHashCode7 + (questionnaireEntrance == null ? 0 : questionnaireEntrance.hashCode())) * 31;
        PendantContainer pendantContainer = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (pendantContainer == null ? 0 : pendantContainer.hashCode())) * 31;
        GalleryVO galleryVO = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (galleryVO == null ? 0 : galleryVO.hashCode())) * 31;
        HeadMoreVideo headMoreVideo = this.LJIIJ;
        return iHashCode10 + (headMoreVideo != null ? headMoreVideo.hashCode() : 0);
    }

    public final String toString() {
        return "LaterScreenData(componentVOS=" + this.LIZ + ", halfStrandVO=" + this.LIZIZ + ", smallVideoWindowVO=" + this.LIZJ + ", shopFloatEntry=" + this.LIZLLL + ", playBackEntryVO=" + this.LJ + ", pendantsVOS=" + this.LJFF + ", leftPanGuideVO=" + this.LJI + ", questionnaireEntrance=" + this.LJII + ", pendantContainer=" + this.LJIIIIZZ + ", galleryVO=" + this.LJIIIZ + ", moreVideo=" + this.LJIIJ + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C328680Cnn(List<? extends ISlcAdapterItem> componentVOS, HalfStrandVO halfStrandVO, SmallVideoWindowVO smallVideoWindowVO, ShopFloatEntryVO shopFloatEntryVO, PlayBackEntryVO playBackEntryVO, Map<String, PendantsComponentVO> map, LeftPanGuideVO leftPanGuideVO, QuestionnaireEntrance questionnaireEntrance, PendantContainer pendantContainer, GalleryVO galleryVO, HeadMoreVideo headMoreVideo) {
        Intrinsics.checkNotNullParameter(componentVOS, "componentVOS");
        this.LIZ = componentVOS;
        this.LIZIZ = halfStrandVO;
        this.LIZJ = smallVideoWindowVO;
        this.LIZLLL = shopFloatEntryVO;
        this.LJ = playBackEntryVO;
        this.LJFF = map;
        this.LJI = leftPanGuideVO;
        this.LJII = questionnaireEntrance;
        this.LJIIIIZZ = pendantContainer;
        this.LJIIIZ = galleryVO;
        this.LJIIJ = headMoreVideo;
    }
}
