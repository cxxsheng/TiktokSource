package X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kQC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1322930kQC {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 1) {
                return "小灿";
            }
            if (num.intValue() == 2) {
                return "好友";
            }
            return "";
        }
        return "";
    }

    public static void LIZIZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("my_flame_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.view.delegate.FlameNoticeOptDelegate", "com.ss.android.ugc.aweme.socialnotice.view.delegate.FlameNoticeOptDelegate", "logMyFlameBtnEvent", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("send_back_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.view.delegate.FlameNoticeOptDelegate", "com.ss.android.ugc.aweme.socialnotice.view.delegate.FlameNoticeOptDelegate", "logSendBackBtnEvent", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("send_TA_flame", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.view.delegate.FlameNoticeOptDelegate", "com.ss.android.ugc.aweme.socialnotice.view.delegate.FlameNoticeOptDelegate", "logSendTaFlameEvent", "(Ljava/lang/String;)V", "0");
    }

    public static void LJ(C2242841Cjf c2242841Cjf, final C2242301Cin c2242301Cin, final DuxTextView duxTextView) {
        String string;
        if (!TextUtils.isEmpty(c2242841Cjf.LJIIIIZZ())) {
            string = c2242841Cjf.LJIIIIZZ();
        } else {
            string = duxTextView.getContext().getString(R.string.__res_0x7f110b9f);
        }
        duxTextView.setText(string);
        duxTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        duxTextView.setPadding(UnitUtils.dp2px(10.0d), 0, UnitUtils.dp2px(10.0d), 0);
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.__res_0x7f061514));
        C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(duxTextView);
        c1317904z0LIZ.LIZJ.setCornerRadius(UnitUtils.dp2px(12.0d));
        c1317904z0LIZ.LIZ(R.color.__res_0x7f06001d);
        c1317904z0LIZ.LIZJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new DebounceOnClickListener() { // from class: X.0kQB
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View v) {
                String uid;
                String secUid;
                Intrinsics.checkNotNullParameter(v, "v");
                Uri.Builder builderBuildUpon = Uri.parse(C022M.LIZ().LIZJ()).buildUpon();
                User user = c2242301Cin.getUser();
                String str = "";
                if (user == null || (uid = user.getUid()) == null) {
                    uid = "";
                }
                Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("to_user_id", uid);
                User user2 = c2242301Cin.getUser();
                if (user2 != null && (secUid = user2.getSecUid()) != null) {
                    str = secUid;
                }
                SmartRouter.buildRoute(duxTextView.getContext(), builderAppendQueryParameter.appendQueryParameter("to_sec_user_id", str).appendQueryParameter("enter_from", "flame_notification_message_inner_message").appendQueryParameter("enter_way", "send_TA_btn").appendQueryParameter("enable_vibrate", "0").build().toString()).open();
                C1322930kQC.LIZLLL("click");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "flame_notification_message_inner_message");
                eventMapBuilderNewBuilder.appendParam("enter_way", "send_TA_btn");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_flame_board_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.view.delegate.FlameNoticeOptDelegate", "com.ss.android.ugc.aweme.socialnotice.view.delegate.FlameNoticeOptDelegate", "logClickFlameEntranceEvent", "()V", "0");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1000L);
            }
        });
        LIZLLL("show");
    }
}
