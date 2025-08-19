package X;

import com.bytedance.android.ec.hybrid.list.entity.ECHybridListStyleVO;
import com.bytedance.android.shopping.store.moments.dto.StyleDTO;

/* renamed from: X.0MyE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C589950MyE {
    public static ECHybridListStyleVO LIZ(StyleDTO styleDTO) {
        if (styleDTO == null) {
            return null;
        }
        ECHybridListStyleVO eCHybridListStyleVO = new ECHybridListStyleVO();
        eCHybridListStyleVO.setBackgroundColor(styleDTO.getBackgroundColor());
        eCHybridListStyleVO.setBackgroundImageUri(styleDTO.getBackgroundImg());
        eCHybridListStyleVO.setMarginLeft(Double.valueOf(styleDTO.getMarginLeft()));
        eCHybridListStyleVO.setMarginTop(Double.valueOf(styleDTO.getMarginTop()));
        eCHybridListStyleVO.setMarginRight(Double.valueOf(styleDTO.getMarginRight()));
        eCHybridListStyleVO.setMarginBottom(Double.valueOf(styleDTO.getMarginBottom()));
        eCHybridListStyleVO.setItemGapH(Double.valueOf(styleDTO.getItemGapH()));
        eCHybridListStyleVO.setItemGapV(Double.valueOf(styleDTO.getItemGapV()));
        return eCHybridListStyleVO;
    }
}
