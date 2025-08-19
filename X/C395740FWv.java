package X;

import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.EnterAiDoubleListPageParams;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAddedAiDoubleActivity;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.PageType;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FWv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395740FWv extends CommonSettingTextBlock<C393810FPk> {
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        DuxTextView duxTextViewLJJIJLIJ;
        super.LJJIIZI();
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        if (GroupConfigsManager.LIZIZ(LJJIJIIJI()) && (duxTextViewLJJIJLIJ = LJJIJLIJ()) != null) {
            String str = "群聊 AI 分身";
            String stringValue = SettingsManager.getInstance().getStringValue("im_group_aidouble_invite_strategy_opt_item_name", "群聊 AI 分身");
            if (stringValue != null) {
                str = stringValue;
            }
            duxTextViewLJJIJLIJ.setText(str);
        }
        C1722940upN.LIZLLL("group_setting_item_show", LJJIJIIJI(), "invite_ai_role", null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
    public final void LJJIZ() {
        String str = this.f3733t;
        PageType pageType = PageType.MANAGE;
        HashMap map = new HashMap();
        map.put("enter_from", "chat_setting");
        map.put("enter_method", "click_setting_page");
        map.put("source", "chat_setting");
        EnterAiDoubleListPageParams enterAiDoubleListPageParams = new EnterAiDoubleListPageParams(str, pageType, map);
        Context context = LJIILJJIL().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Intent intent = new Intent(context, (Class<?>) GroupAddedAiDoubleActivity.class);
        intent.putExtra("enterParams", enterAiDoubleListPageParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        C1722940upN.LIZLLL("group_setting_item_click", LJJIJIIJI(), "invite_ai_role", null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C395740FWv(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }
}
