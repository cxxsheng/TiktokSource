package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.ui.IncentiveShareIntroductionDialog;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.utils.IncentiveChatStorageUtils;

/* renamed from: X.0y1P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1845720y1P {
    public static Boolean LIZ() {
        boolean z = false;
        if (IncentiveChatStorageUtils.LIZ == null) {
            IncentiveChatStorageUtils.LIZ = Integer.valueOf(((Keva) IncentiveChatStorageUtils.LIZIZ.getValue()).getInt("share_introduction", 0));
        }
        Integer num = IncentiveChatStorageUtils.LIZ;
        if (num == null || num.intValue() < 3) {
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        IncentiveShareIntroductionDialog.shouldShowDialog = boolValueOf;
        return boolValueOf;
    }
}
