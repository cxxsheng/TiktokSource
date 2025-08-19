package X;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.AddKeyWordReplyActivity;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.model.KeyWordReplyInfo;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09F1, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09F1 {
    public static void LIZ(FragmentActivity fragmentActivity, KeyWordReplyInfo keyWordReplyInfo, HashSet otherKeyWord, String enterFrom) {
        Intrinsics.checkNotNullParameter(otherKeyWord, "otherKeyWord");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (fragmentActivity == null) {
            return;
        }
        Intent intent = new Intent(fragmentActivity, (Class<?>) AddKeyWordReplyActivity.class);
        if (keyWordReplyInfo != null) {
            intent.putExtra("key_word_reply_info", keyWordReplyInfo);
        }
        intent.putExtra("other_key_word", otherKeyWord);
        intent.putExtra("enter_from", enterFrom);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(fragmentActivity, intent, 1);
    }
}
