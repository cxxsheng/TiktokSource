package X;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12RF, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12RF {
    public static final C12RF LIZ = new C12RF();

    public static void LIZ(final WorldActivity activity, final Function0 onCancelCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onCancelCallback, "onCancelCallback");
        if (Settings.canDrawOverlays(activity)) {
            return;
        }
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity);
        duxAlertDialogBuilder.title("悬浮窗权限设置");
        duxAlertDialogBuilder.message("开启悬浮窗权限后，世界将可在后台保持活跃");
        duxAlertDialogBuilder.negativeButton("取消", new ALambdaS939S0100000_2(onCancelCallback, (Function0<Unit>) 40));
        final int i = 1000;
        duxAlertDialogBuilder.positiveButton("去设置", new Function2<DialogInterface, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.hamlet.impl.permission.FloatWindowPermission$checkPermission$dialog$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(DialogInterface dialogInterface, Integer num) {
                DialogInterface dialog = dialogInterface;
                num.intValue();
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("package:");
                sb.append(activity.getPackageName());
                intent.setData(Uri.parse(StringBuilderCache.release(sb)));
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, i);
                dialog.dismiss();
                return Unit.INSTANCE;
            }
        });
        duxAlertDialogBuilder.onCancel(new DialogInterface.OnCancelListener() { // from class: X.0jkr
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                Function0<Unit> function0 = onCancelCallback;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
        DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
        duxAlertDialogBuild.setCancelable(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
    }
}
