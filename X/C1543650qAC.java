package X;

import Y.ACListenerS207S0000000_31;
import Y.ACListenerS246S0200000_11;
import android.app.AlertDialog;
import android.content.Context;
import android.os.Build;
import android.webkit.PermissionRequest;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.permission.IAdPermissionDepend;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0qAC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1543650qAC {
    public static final boolean LIZ(Context context) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT < 33) {
            IAdPermissionDepend iAdPermissionDepend = (IAdPermissionDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdPermissionDepend.class));
            if (iAdPermissionDepend != null) {
                boolValueOf = Boolean.valueOf(iAdPermissionDepend.hasPermissions(context, CollectionsKt__CollectionsJVMKt.listOf("android.permission.WRITE_EXTERNAL_STORAGE")));
            } else {
                boolValueOf = null;
            }
            if (!C0KXG.LIZ(boolValueOf)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static final void LIZIZ(Context context, PermissionRequest permissionRequest, List<String> list) {
        String string;
        if (Intrinsics.areEqual(list.get(0), "android.webkit.resource.VIDEO_CAPTURE")) {
            string = context.getString(R.string.__res_0x7f1183ca);
            Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…ebview_permission_camera)");
        } else if (Intrinsics.areEqual(list.get(0), "android.webkit.resource.AUDIO_CAPTURE")) {
            string = context.getString(R.string.__res_0x7f1183cb);
            Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…f_webview_permission_mic)");
        } else {
            string = context.getString(R.string.__res_0x7f1183cc);
            Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…webview_permission_title)");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AlertDialog.Builder(context).setMessage(string).setPositiveButton(context.getString(R.string.__res_0x7f1186f3), new ACListenerS246S0200000_11(permissionRequest, (PermissionRequest) list, (List<String>) 2)).setNegativeButton(context.getString(R.string.__res_0x7f110cca), new ACListenerS207S0000000_31(1)).create());
    }
}
