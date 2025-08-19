package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.dialog.WechatWorkGuestGuideDialogFragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.model.WechatPanelData;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.JvmStatic;

/* renamed from: X.08xG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2326308xG {
    @JvmStatic
    public static void LIZ(WechatPanelData wechatPanelData, String str) {
        FragmentActivity fragmentActivity;
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if ((validTopActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) validTopActivity) != null) {
            WechatWorkGuestGuideDialogFragment wechatWorkGuestGuideDialogFragment = new WechatWorkGuestGuideDialogFragment();
            wechatWorkGuestGuideDialogFragment.setPanelData(wechatPanelData);
            wechatWorkGuestGuideDialogFragment.setSchema(str);
            wechatWorkGuestGuideDialogFragment.show(fragmentActivity.getSupportFragmentManager(), "WechatWorkGuestGuideDialogFragment");
        }
    }
}
