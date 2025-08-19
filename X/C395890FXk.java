package X;

import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.abtest.GroupUpgradeConfig;
import com.ss.android.ugc.aweme.im.abtest.ImGroupUpgradeSetting;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupUpgradeActivity;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupUpgradeActivity2;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FXk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395890FXk {
    @JvmStatic
    public static void LIZ(Activity context, Conversation conversation) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (((GroupUpgradeConfig) ImGroupUpgradeSetting.LIZIZ.getValue()).getUpgradePage() == 1) {
            String conversationId = conversation.getConversationId();
            Intent intent = new Intent(context, (Class<?>) GroupUpgradeActivity2.class);
            intent.putExtra("conversation_id", conversationId);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            return;
        }
        Intent intent2 = new Intent(context, (Class<?>) GroupUpgradeActivity.class);
        intent2.putExtra("conversation", conversation);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(context, intent2, 0);
    }
}
