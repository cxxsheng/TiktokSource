package com.bytedance.android.ec.common.api;

import com.bytedance.android.ec.model.live.LiveListSkinConfig;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public interface ILiveListSkinHelper {

    public static final class DefaultImpls {
        public static boolean canShowModule(ILiveListSkinHelper iLiveListSkinHelper, NewPromotionListItemModuleName moduleName) {
            Intrinsics.checkNotNullParameter(moduleName, "moduleName");
            return true;
        }

        public static PromotionListItemUIConfigModel getAreaImageUIConfigModel(ILiveListSkinHelper iLiveListSkinHelper) {
            return null;
        }

        public static PromotionListItemUIConfigModel getBackgroundUIConfigModel(ILiveListSkinHelper iLiveListSkinHelper) {
            return null;
        }
    }

    boolean canShowModule(NewPromotionListItemModuleName newPromotionListItemModuleName);

    PromotionListItemUIConfigModel getAreaImageUIConfigModel();

    PromotionListItemUIConfigModel getBackgroundUIConfigModel();

    String getCurrentSkinType();

    LiveListSkinConfig getCurrentViewAllUIProperty(List<Pair<String, Integer>> list);

    int getLiteListSkinType();

    String getSkinAnimResource(String str);

    Float getSkinBkgRadius(String str);

    String getSkinColor(String str);

    List<String> getSkinColors(String str);

    Integer getSkinViewFontSize(String str);

    boolean shouldChangeListSkin();
}
