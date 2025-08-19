package X;

import com.bytedance.android.shopping.mall.homepage.card.headercard.model.CampaignInfo;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ECProductStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N5O, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N5O {
    public static final String LIZIZ(Integer num, List list) {
        List listSubList;
        ECProductStruct eCProductStruct;
        ECProductStruct.Extra extra;
        ECProductStruct.SecKillProductCampaignType secKillProductCampaignType = ECProductStruct.SecKillProductCampaignType.SECKILL;
        int value = secKillProductCampaignType.getValue();
        if (num != null && num.intValue() == value && list != null && !list.isEmpty()) {
            listSubList = list.subList(0, 1);
        } else {
            listSubList = list;
        }
        String strJoinToString$default = null;
        if (listSubList != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listSubList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS368S0000000_14.get$arr$(124), 30, null);
        }
        if (list != null && (eCProductStruct = (ECProductStruct) CollectionsKt___CollectionsKt.firstOrNull(list)) != null && (extra = eCProductStruct.getExtra()) != null && extra.getNYuanMPiece() != null) {
            int value2 = secKillProductCampaignType.getValue();
            if (num != null && num.intValue() == value2) {
                return eCProductStruct.getWysiwygParam();
            }
            return strJoinToString$default;
        }
        return strJoinToString$default;
    }

    public static final String LIZ(Integer num, Integer num2, List list) {
        Integer campaignType;
        CampaignInfo campaignInfo;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ECProductStruct eCProductStruct = (ECProductStruct) obj;
            int value = ECProductStruct.SecKillProductCampaignType.SECKILL.getValue();
            if (num2 == null || num2.intValue() != value) {
                if (eCProductStruct != null && (campaignInfo = eCProductStruct.getCampaignInfo()) != null) {
                    campaignType = campaignInfo.getCampaignType();
                } else {
                    campaignType = null;
                }
                if (Intrinsics.areEqual(campaignType, num2)) {
                }
            }
            arrayList.add(obj);
        }
        if (arrayList.isEmpty()) {
            return "";
        }
        if (num != null && num.intValue() >= 0) {
            return LIZIZ(num2, CollectionsKt__CollectionsJVMKt.listOf(CollectionsKt___CollectionsKt.getOrNull(arrayList, num.intValue())));
        }
        return LIZIZ(num2, arrayList);
    }
}
