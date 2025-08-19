package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.uikit.dialog.AlertDialog;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0nXP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1442720nXP {
    public static boolean LIZIZ(Exception exc) {
        if (!(exc instanceof ApiServerException) || ((ApiException) exc).getErrorCode() != AnonymousClass0701.LJIILIIL().LIZ()) {
            return false;
        }
        return true;
    }

    public static void LIZ(Context context, String str, String str2) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        String string = context.getResources().getString(R.string.__res_0x7f1194a9);
        C828450WVc c828450WVc = builder.LIZ;
        c828450WVc.LIZIZ = string;
        c828450WVc.LIZJ = str;
        builder.LIZIZ(str2, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.LIZ());
    }
}
