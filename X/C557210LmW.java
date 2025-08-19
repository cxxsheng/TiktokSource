package X;

import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.internal.IMessageListService;
import com.ss.android.ugc.aweme.im.sdk.group.review.EnterGroupReviewActivity;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LmW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C557210LmW {
    @JvmStatic
    public static void LIZ(Activity activity, String str, String str2) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        IMessageListService iMessageListServiceLJI = C1754270vdu.LJI();
        if (conversationLJII != null) {
            lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
        } else {
            lValueOf = null;
        }
        iMessageListServiceLJI.LJIIJJI(lValueOf);
        C1865790yXm.LJIJJ();
        C557220LmX.LIZ.getClass();
        C1865810yXo.LIZIZ();
        C1865790yXm.LJIJI();
        Intent intent = new Intent(activity, (Class<?>) EnterGroupReviewActivity.class);
        intent.putExtra("my_fan_group_list", str2);
        if (str == null) {
            str = "";
        }
        intent.putExtra("conversation_id", str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        String str3 = C1848800y6N.LIZ;
        C1866710yZG.LJFF("im_enter_apply_enter_group", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", str2)));
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", str2);
        C1866710yZG.LJFF("click_group_apply_entry", c1849320y7D.builder());
    }
}
