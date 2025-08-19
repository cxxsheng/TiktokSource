package X;

import android.app.Dialog;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.im.profileswitch.IMGuideMayaSwitchAccountAlertDialogConfigSettings;
import com.ss.android.ugc.aweme.im.profileswitch.ProfileChangeDialogFragment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FOx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C393680FOx {
    public static ProfileChangeDialogFragment LIZ(FragmentActivity activity, int i, String targetUIDInStr, Function2 function2) {
        DuxAlertDialog duxAlertDialog;
        ProfileChangeDialogFragment profileChangeDialogFragment;
        Dialog dialog;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(targetUIDInStr, "targetUIDInStr");
        IMModuleTag iMModuleTag = IMModuleTag.MAYA_PROFILE_CHANGE_DIALOG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create dialog: ");
        sb.append(targetUIDInStr);
        sb.append(", ");
        sb.append((String) null);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (ProfileChangeDialogFragment.currentDialogFragment != null) {
            IMLog2.LJIIJ(iMModuleTag, "令上一个面板跳转失败: 上一个面板展示但无动作", null);
            ProfileChangeDialogFragment profileChangeDialogFragment2 = ProfileChangeDialogFragment.currentDialogFragment;
            if (profileChangeDialogFragment2 != null) {
                dialog = profileChangeDialogFragment2.getDialog();
            } else {
                dialog = null;
            }
            C0X1W.LIZ(dialog);
        }
        WeakReference<DuxAlertDialog> weakReference = ProfileChangeDialogFragment.currentAlertDialogRef;
        if (weakReference != null) {
            duxAlertDialog = weakReference.get();
        } else {
            duxAlertDialog = null;
        }
        C0X1W.LIZ(duxAlertDialog);
        ProfileChangeDialogFragment.currentAlertDialogRef = null;
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (TextUtils.equals(curUserId, targetUIDInStr)) {
            IMLog2.LJIIJ(iMModuleTag, "已经是该账号, 无需切换. 直接执行callback(true)", null);
            function2.invoke(Boolean.TRUE, Boolean.FALSE);
        } else {
            if (AccountProxyService.userService().allUidList().contains(targetUIDInStr)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("已经登录, 显示切换面板. 当前登录账号: ");
                sb2.append(curUserId);
                sb2.append(" , 目标账号: ");
                sb2.append(targetUIDInStr);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                profileChangeDialogFragment = new ProfileChangeDialogFragment();
                profileChangeDialogFragment.init(targetUIDInStr, null, i, function2);
                ProfileChangeDialogFragment.currentDialogFragment = profileChangeDialogFragment;
                IMLog2.LJIIJ(IMModuleTag.MAYA_PROFILE_CHANGE_DIALOG, "return from ProfileChangeDialog.create - 1", null);
                return ProfileChangeDialogFragment.currentDialogFragment;
            }
            StringBuilder sb3 = new StringBuilder("未登录. 当前登录账号: ");
            sb3.append(curUserId);
            sb3.append(" ,目标账号: ");
            sb3.append(targetUIDInStr);
            sb3.append(" ,所有账号: ");
            StringBuilder sb4 = new StringBuilder();
            List<String> listAllUidList = AccountProxyService.userService().allUidList();
            Intrinsics.checkNotNullExpressionValue(listAllUidList, "allUidList(...)");
            Iterator<T> it = listAllUidList.iterator();
            while (it.hasNext()) {
                sb4.append((String) it.next());
                sb4.append(", ");
            }
            sb3.append(sb4.toString());
            IMLog2.LJIIJ(iMModuleTag, sb3.toString(), null);
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity);
            Lazy lazy = IMGuideMayaSwitchAccountAlertDialogConfigSettings.LIZIZ;
            duxAlertDialogBuilder.title(((C393690FOy) lazy.getValue()).LIZJ());
            duxAlertDialogBuilder.message(((C393690FOy) lazy.getValue()).LIZIZ());
            duxAlertDialogBuilder.positiveButton(((C393690FOy) lazy.getValue()).LIZ(), AFLambdaS417S0000000_4.get$arr$(70));
            duxAlertDialogBuilder.forceHideCloseIcon(true);
            DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
            ProfileChangeDialogFragment.currentAlertDialogRef = new WeakReference<>(duxAlertDialogBuild);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
            Boolean bool = Boolean.FALSE;
            function2.invoke(bool, bool);
        }
        profileChangeDialogFragment = null;
        ProfileChangeDialogFragment.currentDialogFragment = profileChangeDialogFragment;
        IMLog2.LJIIJ(IMModuleTag.MAYA_PROFILE_CHANGE_DIALOG, "return from ProfileChangeDialog.create - 1", null);
        return ProfileChangeDialogFragment.currentDialogFragment;
    }
}
