package X;

import com.bytedance.android.livesdk.livecommerce.iron.category.enums.NativeCategoryUniqueIndex;
import com.bytedance.android.livesdk.livecommerce.model.CategoryInfo;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345571Gky {
    public static boolean LIZIZ(String str) {
        if (str != null && !Intrinsics.areEqual(str, "")) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(String str) {
        return Intrinsics.areEqual(str, NativeCategoryUniqueIndex.JUST_SEARCH_TAB_UNIQUE_INDEX.getUniqueIndex());
    }

    public static PromotionCategory LIZ(CategoryInfo categoryInfo) {
        Intrinsics.checkNotNullParameter(categoryInfo, "categoryInfo");
        PromotionCategory promotionCategory = new PromotionCategory();
        promotionCategory.setId(String.valueOf(categoryInfo.id));
        String str = categoryInfo.name;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        promotionCategory.setName(str);
        String str3 = categoryInfo.uniqueIndex;
        if (str3 != null) {
            str2 = str3;
        }
        promotionCategory.setUniqueIndex(str2);
        promotionCategory.setCategoryType(String.valueOf(categoryInfo.categoryType));
        promotionCategory.setNeedReload(categoryInfo.needReload);
        promotionCategory.setDisableAppend(categoryInfo.disableAppend);
        return promotionCategory;
    }
}
