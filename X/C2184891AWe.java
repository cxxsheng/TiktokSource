package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.incentive_social.sendgold.ui.CustomSendGoldFragment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1AWe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184891AWe {
    @JvmStatic
    public static CustomSendGoldFragment LIZ(Aweme aweme, C2184941AWj c2184941AWj, String str, int i, String str2, String str3, String str4, Function0 function0, InterfaceC2184951AWk interfaceC2184951AWk) {
        int iLIZIZ;
        CustomSendGoldFragment customSendGoldFragment = new CustomSendGoldFragment();
        customSendGoldFragment.mAweme = aweme;
        customSendGoldFragment.mDiyInfo = c2184941AWj;
        if (c2184941AWj != null) {
            iLIZIZ = c2184941AWj.LIZIZ();
        } else {
            iLIZIZ = 0;
        }
        customSendGoldFragment.mLimitScoreAmount = iLIZIZ;
        customSendGoldFragment.mIncomeDataDesc = str;
        customSendGoldFragment.mAccountBalance = i;
        customSendGoldFragment.mEventType = str2;
        customSendGoldFragment.mSendType = str4;
        customSendGoldFragment.mReceiveUid = str3;
        customSendGoldFragment.mSendGoldCallback = function0;
        customSendGoldFragment.mGiftPanelCallback = interfaceC2184951AWk;
        return customSendGoldFragment;
    }
}
