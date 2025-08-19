package X;

import android.content.Context;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.enterprise.profile.DownloadAppDialog;
import com.ss.android.ugc.aweme.enterprise.profile.EnterpriseAppInfoApi;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0GEF, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GEF {
    @JvmStatic
    public static void LIZ(final Context context, String str, final String str2, final HashMap map) {
        if (context == null || str2 == null) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(context)) {
            DmtToast.makeNeutralToast(context, ResUtilKt.getString(R.string.__res_0x7f112bc0)).show();
        } else {
            EnterpriseAppInfoApi.LIZ.getAppPackageInfo(str, str2).continueWith((Continuation<C407530Frg, TContinuationResult>) new Continuation<C407530Frg, Void>() { // from class: X.0GEG
                @Override // bolts.Continuation
                public final Void then(Task<C407530Frg> task) {
                    C407530Frg result;
                    C19589311do c19589311doLIZ;
                    if (task != null && (result = task.getResult()) != null && (c19589311doLIZ = result.LIZ()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new DownloadAppDialog(c19589311doLIZ, str2, context, map));
                        return null;
                    }
                    DmtToast.makeNeutralToast(context, ResUtilKt.getString(R.string.__res_0x7f112bb5));
                    return null;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }
}
