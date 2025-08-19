package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.gamora.editor.beauty.bean.EditPageBeautyInfo;
import com.ss.ugc.aweme.creative.BeautyModel;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0TQl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750800TQl {
    public static BeautyModel LIZ(BeautyModel beautyModel) {
        EditPageBeautyInfo editPageBeautyInfo;
        if (beautyModel != null) {
            if (beautyModel.getEditPageBeautyInfo() != null && (editPageBeautyInfo = (EditPageBeautyInfo) GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), beautyModel.getEditPageBeautyInfo(), EditPageBeautyInfo.class)) != null) {
                beautyModel.setCategoryId(editPageBeautyInfo.getCategoryId());
                beautyModel.setSelectedBeautyMap(editPageBeautyInfo.getSelectedBeautyMap());
                beautyModel.setBeautyValueMap(editPageBeautyInfo.getBeautyValueMap());
                beautyModel.setSelectedAlbumMap(editPageBeautyInfo.getSelectedAlbumMap());
                beautyModel.setBeautyPanelType(editPageBeautyInfo.getBeautyPanelType());
                List<String> appliedEffectIds = editPageBeautyInfo.getAppliedEffectIds();
                if (appliedEffectIds == null) {
                    appliedEffectIds = new ArrayList<>();
                }
                beautyModel.setAppliedEffectIds(appliedEffectIds);
            }
            return beautyModel;
        }
        return null;
    }
}
