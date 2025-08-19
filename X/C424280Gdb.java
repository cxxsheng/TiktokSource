package X;

import com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType;
import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.setting.AigcUgcFusionInspireCardOperationalConfig;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gdb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424280Gdb {
    public static final boolean LIZ(MaterialDetail materialDetail) {
        String str;
        Intrinsics.checkNotNullParameter(materialDetail, "<this>");
        NewFaceStickerBean effect = materialDetail.getEffect();
        if (effect != null) {
            str = effect.id;
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, AigcUgcFusionInspireCardOperationalConfig.getOpreationalConfig().getId());
    }

    public static final String LIZJ(MaterialDetail materialDetail) {
        Intrinsics.checkNotNullParameter(materialDetail, "<this>");
        int type = materialDetail.getType();
        if (type != InspirationMaterialType.VideoTemplatePixel.getType() && type != InspirationMaterialType.ImageTemplate.getType()) {
            if (type != InspirationMaterialType.VideoTemplateVimo.getType() && type != InspirationMaterialType.UlikeVimoTemplate.getType()) {
                if (type == InspirationMaterialType.UlikeTemplate.getType()) {
                    return "jianying";
                }
                return "mv";
            }
            return "jianying_mv";
        }
        return "pixel_mv";
    }

    public static final boolean LIZIZ(MaterialDetail materialDetail) {
        Intrinsics.checkNotNullParameter(materialDetail, "<this>");
        if (materialDetail.getType() != InspirationMaterialType.VideoTemplatePixel.getType() && materialDetail.getType() != InspirationMaterialType.VideoTemplateVimo.getType() && materialDetail.getType() != InspirationMaterialType.VideoTemplateXingTu.getType() && materialDetail.getType() != InspirationMaterialType.UlikeTemplate.getType() && materialDetail.getType() != InspirationMaterialType.UlikeVimoTemplate.getType()) {
            return false;
        }
        return true;
    }

    public static final String LIZLLL(MaterialDetail materialDetail) {
        Intrinsics.checkNotNullParameter(materialDetail, "<this>");
        int type = materialDetail.getType();
        if (type == InspirationMaterialType.VideoTemplatePixel.getType()) {
            return "xiangsu_mv";
        }
        if (type == InspirationMaterialType.ImageTemplate.getType()) {
            return "pic_xiangsu_mv";
        }
        if (type != InspirationMaterialType.VideoTemplateVimo.getType() && type != InspirationMaterialType.UlikeVimoTemplate.getType() && type != InspirationMaterialType.UlikeTemplate.getType() && type != InspirationMaterialType.VideoTemplateXingTu.getType()) {
            return "";
        }
        return "jianying_mv";
    }
}
