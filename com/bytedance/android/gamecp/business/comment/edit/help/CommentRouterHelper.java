package com.bytedance.android.gamecp.business.comment.edit.help;

import X.C0WPS;
import X.C19604111gC;
import X.C19612611hZ;
import X.C19613911hm;
import X.C19615911i6;
import X.C19616111i8;
import X.C826890WPc;
import X.C826900WPd;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.GameCpInfo;
import com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel;
import com.bytedance.android.gamecp.business.comment.edit.CommentEditorFullscreenActivity;
import com.bytedance.android.gamecp.business.comment.edit.CommentEditorFullscreenDialog;
import com.bytedance.android.gamecp.business.gamedetail.view.comment.CommentWriteGuideDialog;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CommentRouterHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZLLL(Context context) {
        if (HostProxy.getHostService().getUserService().user().isLogin()) {
            return false;
        }
        HostProxy.getHostService().getUserService().user().LIZIZ(context, new C19604111gC(new C19612611hZ())).observeOn(AndroidSchedulers.mainThread()).subscribe(C19613911hm.LIZIZ, C19613911hm.LIZ);
        ToastUtil.LIZIZ(C826900WPd.LJIIJ(R.string.__res_0x7f11987e), 0);
        return true;
    }

    public static void LIZIZ(C19616111i8 param, Function0 function0) {
        String str;
        int i;
        String str2;
        GameCpInfo gameCpInfo;
        Intrinsics.checkNotNullParameter(param, "param");
        Bundle bundle = new Bundle();
        bundle.putString("enter_way", param.LJFF);
        int i2 = param.LJ;
        if (i2 >= 0.0f) {
            bundle.putInt("rating", i2);
        }
        bundle.putString("game_id", param.LIZIZ);
        bundle.putBoolean("enter_from_portrait", !C0WPS.LIZ());
        GamePromoteCommentViewModel gamePromoteCommentViewModel = param.LIZLLL;
        String str3 = null;
        if (gamePromoteCommentViewModel != null && (gameCpInfo = gamePromoteCommentViewModel.g) != null) {
            str = gameCpInfo.b;
        } else {
            str = null;
        }
        bundle.putString("game_name", str);
        GamePromoteCommentViewModel gamePromoteCommentViewModel2 = param.LIZLLL;
        if (gamePromoteCommentViewModel2 != null) {
            i = gamePromoteCommentViewModel2.e;
        } else {
            i = -1;
        }
        bundle.putInt("promot_scene", i);
        GamePromoteCommentViewModel gamePromoteCommentViewModel3 = param.LIZLLL;
        if (gamePromoteCommentViewModel3 != null) {
            str2 = gamePromoteCommentViewModel3.l;
        } else {
            str2 = null;
        }
        bundle.putString("anchor_id", str2);
        GamePromoteCommentViewModel gamePromoteCommentViewModel4 = param.LIZLLL;
        if (gamePromoteCommentViewModel4 != null) {
            str3 = gamePromoteCommentViewModel4.f5385m;
        }
        bundle.putString("room_id", str3);
        Context context = param.LIZ;
        if (context != null) {
            LIZ(context, bundle, function0);
            return;
        }
        FragmentManager fragmentManager = param.LIZJ;
        if (fragmentManager == null) {
            return;
        }
        GamePromoteCommentViewModel gamePromoteCommentViewModel5 = param.LIZLLL;
        CommentEditorFullscreenDialog commentEditorFullscreenDialog = new CommentEditorFullscreenDialog();
        if (gamePromoteCommentViewModel5 != null) {
            commentEditorFullscreenDialog.preloadData(C19615911i6.LIZ(gamePromoteCommentViewModel5));
        }
        commentEditorFullscreenDialog.setArguments(bundle);
        commentEditorFullscreenDialog.setStyle(0, R.style.__res_0x7f1207f3);
        commentEditorFullscreenDialog.show(fragmentManager, "CommentEditorDialogV2");
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    public static void LIZ(Context ctx, Bundle arguments, Function0 function0) {
        Object baseContext;
        Activity activity;
        ContextWrapper contextWrapper;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Activity activity2 = null;
        if (!(ctx instanceof Activity) || (activity = (Activity) ctx) == null) {
            if ((ctx instanceof ContextThemeWrapper) && (contextWrapper = (ContextWrapper) ctx) != null) {
                baseContext = contextWrapper.getBaseContext();
            } else {
                baseContext = null;
            }
            if (baseContext instanceof Activity) {
                activity2 = (Activity) baseContext;
            }
            activity = activity2;
        }
        Intent intent = new Intent(activity, (Class<?>) CommentEditorFullscreenActivity.class);
        intent.putExtras(arguments);
        if (activity != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        }
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static void LIZJ(Context context, String str, String str2, Function0 confirmAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(confirmAction, "confirmAction");
        int i = C826890WPc.LIZIZ().getInt("live.key.COMMENT_GUIDE_SHOW_COUNT", 0);
        if (i < 1) {
            C826890WPc.LIZ().putInt("live.key.COMMENT_GUIDE_SHOW_COUNT", i + 1).apply();
            CommentWriteGuideDialog commentWriteGuideDialog = new CommentWriteGuideDialog(context, new ALambdaS870S0100000_39(confirmAction, (Function0<Unit>) 44));
            commentWriteGuideDialog.initTxt(str, str2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commentWriteGuideDialog);
            return;
        }
        confirmAction.invoke();
    }
}
