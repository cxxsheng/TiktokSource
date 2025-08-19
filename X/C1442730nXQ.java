package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.uikit.dialog.AlertDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nXQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1442730nXQ {
    public static final void LIZLLL(Throwable th) {
        LIZ(C1419670mwE.LIZ(), th);
    }

    public static final void LIZ(Context context, Throwable th) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (th == null) {
            return;
        }
        LIZIZ(context, th, C1419670mwE.LIZIZ(R.string.__res_0x7f11949d, new Object[0]));
    }

    public static final void LIZJ(String fallbackPrompt, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(fallbackPrompt, "fallbackPrompt");
        LIZIZ(C1419670mwE.LIZ(), throwable, fallbackPrompt);
    }

    public static final void LJ(Context context, Throwable th) {
        if (th == null) {
            return;
        }
        String strLIZIZ = C1419670mwE.LIZIZ(R.string.__res_0x7f11949d, new Object[0]);
        if (context == null) {
            context = C1419670mwE.LIZ();
        }
        LIZIZ(context, th, strLIZIZ);
    }

    public static final void LIZIZ(Context context, Throwable throwable, String fallbackPrompt) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(fallbackPrompt, "fallbackPrompt");
        if (throwable instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) throwable;
            String message = apiServerException.getPrompt();
            String message2 = apiServerException.getAlert();
            if (!apiServerException.isBlockNotice()) {
                if (message2 != null && message2.length() != 0) {
                    String title = C1419670mwE.LIZIZ(R.string.__res_0x7f1194a9, new Object[0]);
                    String confirmBtnText = C1419670mwE.LIZIZ(R.string.__res_0x7f11945d, new Object[0]);
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(message2, "message");
                    Intrinsics.checkNotNullParameter(confirmBtnText, "confirmBtnText");
                    AlertDialog.Builder builder = new AlertDialog.Builder(context);
                    C828450WVc c828450WVc = builder.LIZ;
                    c828450WVc.LIZIZ = title;
                    c828450WVc.LIZJ = message2;
                    builder.LIZIZ(confirmBtnText, null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.LIZ());
                    return;
                }
                if (message != null && message.length() != 0) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    C1478810oTc.LIZIZ(context, message);
                    return;
                } else {
                    C1478810oTc.LIZIZ(context, fallbackPrompt);
                    return;
                }
            }
            return;
        }
        C1478810oTc.LIZIZ(context, fallbackPrompt);
    }
}
