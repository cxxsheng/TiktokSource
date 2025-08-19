package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.dialog.WechatWorkMasterGuideDialogFragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.model.WechatPanelData;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.08xF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2326208xF {
    @JvmStatic
    public static void LIZ(String str, String str2, WechatPanelData wechatPanelData, List list, String str3) {
        FragmentActivity fragmentActivity;
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if ((validTopActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) validTopActivity) != null) {
            WechatWorkMasterGuideDialogFragment wechatWorkMasterGuideDialogFragment = new WechatWorkMasterGuideDialogFragment();
            wechatWorkMasterGuideDialogFragment.setToSecUid(str);
            wechatWorkMasterGuideDialogFragment.setSource(str2);
            wechatWorkMasterGuideDialogFragment.setPanelData(wechatPanelData);
            wechatWorkMasterGuideDialogFragment.setList(list);
            wechatWorkMasterGuideDialogFragment.setExtString(str3);
            wechatWorkMasterGuideDialogFragment.show(fragmentActivity.getSupportFragmentManager(), "WechatWorkMasterGuideDialogFragment");
        }
    }
}
