package com.bytedance.android.ec.common.api;

import X.AbstractC623850OSe;
import X.C349330Dg0;

/* loaded from: classes53.dex */
public interface AddCartListener {
    public static final C349330Dg0 Companion = new Object() { // from class: X.0Dg0
    };

    AbstractC623850OSe liveAddCartSourcePage();

    boolean needHelperFailedToast();

    void onFailed();

    void onSuccess(int i, String str, String str2, String str3, Integer num, String str4, String str5, Integer num2, String str6);

    /* loaded from: classes7.dex */
    public static final class DefaultImpls {
        public static boolean needHelperFailedToast(AddCartListener addCartListener) {
            return true;
        }

        public static void onFailed(AddCartListener addCartListener) {
        }

        public static /* synthetic */ void onSuccess$default(AddCartListener addCartListener, int i, String str, String str2, String str3, Integer num, String str4, String str5, Integer num2, String str6, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 1) != 0) {
                    i = 0;
                }
                if ((i2 & 256) != 0) {
                    str6 = "normal_add";
                }
                addCartListener.onSuccess(i, str, str2, str3, num, str4, str5, num2, str6);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSuccess");
        }
    }
}
