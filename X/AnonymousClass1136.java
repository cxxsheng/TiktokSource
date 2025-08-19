package X;

import X.AnonymousClass1136;
import X.C1225270hsg;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.brand.JXBrandExposeService;
import com.ss.android.ugc.aweme.ml.video.channel.brand.JXBrandExposeServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.1136, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1136 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, User user, String str, String str2) {
        String aid;
        IAccountUserService iAccountUserServiceUserService;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        String curUserId = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("friend_user_id", user.getUid());
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        if (iAccountServiceLIZLLL != null && (iAccountUserServiceUserService = iAccountServiceLIZLLL.userService()) != null) {
            curUserId = iAccountUserServiceUserService.getCurUserId();
        }
        eventMapBuilderNewBuilder.appendParam("user_id", curUserId);
        eventMapBuilderNewBuilder.appendParam("button_type", str2);
        eventMapBuilderNewBuilder.appendParam("recommend_from_appid", "568863");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_select_pop_butten_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommend.ui.FamiliarRecommendDialogManager", "com.ss.android.ugc.aweme.feed.recommend.ui.FamiliarRecommendDialogManager", "mobClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, android.app.Dialog, com.bytedance.dux.dialog.base.AbstractDialog] */
    public static void LIZIZ(final String previousPageInner, final Aweme aweme, final User user, final Context context, final String enterFrom) {
        String curUserId;
        IAccountUserService iAccountUserServiceUserService;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(previousPageInner, "previousPageInner");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(user, "user");
        if (aweme == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        if (iAccountServiceLIZLLL != null && (iAccountUserServiceUserService = iAccountServiceLIZLLL.userService()) != null) {
            curUserId = iAccountUserServiceUserService.getCurUserId();
        } else {
            curUserId = null;
        }
        eventMapBuilderNewBuilder.appendParam("user_id", curUserId);
        eventMapBuilderNewBuilder.appendParam("friend_user_id", user.getUid());
        eventMapBuilderNewBuilder.appendParam("recommend_from_appid", "568863");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_select_pop_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommend.ui.FamiliarRecommendDialogManager", "com.ss.android.ugc.aweme.feed.recommend.ui.FamiliarRecommendDialogManager", "popupShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.title("解锁更多优质内容");
        duxAlertDialogBuilder.message("来抖音精选 App，看更多优质内容");
        duxAlertDialogBuilder.negativeButton("取消下载", new Function2<DialogInterface, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.feed.recommend.ui.FamiliarRecommendDialogManager$showDialog$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(DialogInterface dialogInterface, Integer num) {
                num.intValue();
                Intrinsics.checkNotNullParameter(dialogInterface, "<unused var>");
                AnonymousClass1136.LIZ(aweme, user, enterFrom, "cancel");
                DuxAlertDialog duxAlertDialog = objectRef.element;
                if (duxAlertDialog != null) {
                    duxAlertDialog.dismiss();
                }
                return Unit.INSTANCE;
            }
        });
        duxAlertDialogBuilder.positiveButton("点击下载抖音精选", new Function2<DialogInterface, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.feed.recommend.ui.FamiliarRecommendDialogManager$showDialog$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(DialogInterface dialogInterface, Integer num) {
                num.intValue();
                Intrinsics.checkNotNullParameter(dialogInterface, "<unused var>");
                AnonymousClass1136.LIZ(aweme, user, enterFrom, "download");
                C1225270hsg.LIZIZ(context, aweme, previousPageInner);
                return Unit.INSTANCE;
            }
        });
        duxAlertDialogBuilder.primaryButton();
        duxAlertDialogBuilder.forceHideCloseIcon(true);
        ?? Build = duxAlertDialogBuilder.build();
        objectRef.element = Build;
        final JXBrandExposeService jXBrandExposeServiceLJ = JXBrandExposeServiceImpl.LJ();
        if (jXBrandExposeServiceLJ.isEnable()) {
            jXBrandExposeServiceLJ.LIZLLL("douyin_select", "dialog", "friend_recommend", enterFrom, aweme.getAid(), C1080250e6m.LIZIZ(aweme, enterFrom));
            final Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = SystemClock.elapsedRealtime();
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(Build, new DialogInterface.OnDismissListener() { // from class: X.1135
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    if (longRef.element > 0) {
                        jXBrandExposeServiceLJ.LIZIZ(SystemClock.elapsedRealtime() - longRef.element, "douyin_select", "dialog", "friend_recommend", enterFrom, aweme.getAid(), C1080250e6m.LIZIZ(aweme, enterFrom));
                    }
                    longRef.element = -1L;
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show((Dialog) objectRef.element);
    }
}
