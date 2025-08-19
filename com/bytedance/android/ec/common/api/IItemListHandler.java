package com.bytedance.android.ec.common.api;

import X.C0OP6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public interface IItemListHandler {

    public static final class DefaultImpls {
        public static void getPromotionById(IItemListHandler iItemListHandler, String promotionId, int i, boolean z) {
            Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        }
    }

    void LLLZIIL(C0OP6 c0op6);

    void getPromotionById(String str, int i, boolean z);

    void refreshItem(String str);
}
