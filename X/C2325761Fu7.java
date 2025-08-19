package X;

import android.content.Context;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content.HistoryChatCard;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.DataUtil;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fu7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2325761Fu7 {
    public static List LIZ(ShoppingGuideViewModel shoppingGuideViewModel, long j, HistoryChatCard it, C2324921Fsl c2324921Fsl, Context context) {
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        Integer cardType = it.getCardType();
        String lynxData = it.getLynxData();
        if (lynxData != null && cardType != null) {
            Lazy lazy = DataUtil.LIZ;
            AbstractC2301711EwQ abstractC2301711EwQLIZJ = DataUtil.LIZJ(shoppingGuideViewModel, lynxData, cardType.intValue(), it.getSearchId(), c2324921Fsl, context, j);
            if (abstractC2301711EwQLIZJ != null) {
                arrayList.add(abstractC2301711EwQLIZJ);
            }
        }
        return arrayList;
    }
}
