package X;

import com.bytedance.android.ec.model.response.anchorv3.PromotionBottomButtonStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductAuthorEntriesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductShopEntryStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStoreEntryStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D9p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338740D9p {
    public static final C338760D9r LIZIZ(PromotionProductStruct promotionProductStruct) {
        PromotionProductStoreEntryStruct storeEntry;
        String strLIZJ;
        PromotionProductShopEntryStruct shopEntry;
        PromotionBottomButtonStruct shopEntry2;
        String schema;
        PromotionBottomButtonStruct shopEntry3;
        Intrinsics.checkNotNullParameter(promotionProductStruct, "<this>");
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        String navLink = null;
        if (!eCAppInfoService.isAweme() && !eCAppInfoService.isSaas()) {
            PromotionProductExtraStruct extraInfo = promotionProductStruct.getExtraInfo();
            if (extraInfo == null || (shopEntry3 = extraInfo.getShopEntry()) == null || (strLIZJ = shopEntry3.getText()) == null) {
                strLIZJ = C333640Cvn.LIZJ(R.string.__res_0x7f1118f3);
            }
            PromotionProductExtraStruct extraInfo2 = promotionProductStruct.getExtraInfo();
            if (extraInfo2 != null && (shopEntry2 = extraInfo2.getShopEntry()) != null && (schema = shopEntry2.getSchema()) != null) {
                navLink = schema;
            } else {
                PromotionProductAuthorEntriesStruct entryInfo = promotionProductStruct.getEntryInfo();
                if (entryInfo != null && (shopEntry = entryInfo.getShopEntry()) != null) {
                    navLink = shopEntry.getNavLink();
                }
            }
            return new C338760D9r(strLIZJ, navLink);
        }
        String strLIZJ2 = C333640Cvn.LIZJ(R.string.__res_0x7f1127e0);
        PromotionProductAuthorEntriesStruct entryInfo2 = promotionProductStruct.getEntryInfo();
        if (entryInfo2 != null && (storeEntry = entryInfo2.getStoreEntry()) != null) {
            navLink = storeEntry.getNavLink();
        }
        return new C338760D9r(strLIZJ2, navLink);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C338750D9q LIZ(com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r27) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C338740D9p.LIZ(com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct):X.0D9q");
    }
}
