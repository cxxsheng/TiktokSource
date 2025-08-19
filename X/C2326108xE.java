package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.dialog.WechatWorkMasterListDialogFragment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.08xE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2326108xE {
    @JvmStatic
    public static void LIZ(String str, String str2, List list, String str3) {
        FragmentActivity fragmentActivity;
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if ((validTopActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) validTopActivity) != null) {
            WechatWorkMasterListDialogFragment wechatWorkMasterListDialogFragment = new WechatWorkMasterListDialogFragment();
            wechatWorkMasterListDialogFragment.setToSecUid(str);
            wechatWorkMasterListDialogFragment.setSource(str2);
            wechatWorkMasterListDialogFragment.setList(list);
            wechatWorkMasterListDialogFragment.setExtString(str3);
            wechatWorkMasterListDialogFragment.show(fragmentActivity.getSupportFragmentManager(), "WechatWorkMasterListDialogFragment");
        }
    }
}
