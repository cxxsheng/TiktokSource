package X;

import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductButtonStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* renamed from: X.0DCk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339470DCk {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0aa1  */
    /* JADX WARN: Type inference failed for: r2v17, types: [X.0DCl] */
    /* JADX WARN: Type inference failed for: r2v23, types: [X.0DCl] */
    /* JADX WARN: Type inference failed for: r2v29, types: [X.0DCl] */
    /* JADX WARN: Type inference failed for: r2v35, types: [X.0DCl] */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO LIZJ(com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r40) {
        /*
            Method dump skipped, instructions count: 3029
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C339470DCk.LIZJ(com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct):com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO");
    }

    public static final boolean LIZIZ(PromotionProductStruct promotionProductStruct) {
        PromotionProductPrivilegesStruct privilegeInfo;
        PromotionProductActivitiesStruct activities;
        if (promotionProductStruct != null && (privilegeInfo = promotionProductStruct.getPrivilegeInfo()) != null && (activities = privilegeInfo.getActivities()) != null && activities.getNGroupInfoActivity() != null && LIZJ(promotionProductStruct).getActivityType() == 6) {
            return true;
        }
        return false;
    }

    public static final String LIZ(PromotionProductStruct promotionProductStruct) {
        List<PromotionProductButtonStruct> buyButtonInfos;
        PromotionProductButtonStruct promotionProductButtonStruct;
        PromotionProductButtonStruct promotionProductButtonStruct2;
        String text = null;
        if (!LIZIZ(promotionProductStruct) || promotionProductStruct == null || (buyButtonInfos = promotionProductStruct.getBuyButtonInfos()) == null || buyButtonInfos.size() <= 0) {
            return null;
        }
        List<PromotionProductButtonStruct> buyButtonInfos2 = promotionProductStruct.getBuyButtonInfos();
        if (buyButtonInfos2 != null && (promotionProductButtonStruct = buyButtonInfos2.get(0)) != null && promotionProductButtonStruct.getGrayButton()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unavaiable_");
            List<PromotionProductButtonStruct> buyButtonInfos3 = promotionProductStruct.getBuyButtonInfos();
            if (buyButtonInfos3 != null && (promotionProductButtonStruct2 = buyButtonInfos3.get(0)) != null) {
                text = promotionProductButtonStruct2.getText();
            }
            sb.append(text);
            return StringBuilderCache.release(sb);
        }
        List<PromotionProductButtonStruct> buyButtonInfos4 = promotionProductStruct.getBuyButtonInfos();
        if (buyButtonInfos4 != null && buyButtonInfos4.size() > 1) {
            return "unpurchased";
        }
        return "invitation";
    }
}
