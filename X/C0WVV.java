package X;

import Y.ACListenerS253S0200000_20;
import android.app.Activity;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0WVV, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WVV implements C0WW6 {
    /* JADX WARN: Type inference failed for: r0v10, types: [T, android.app.Dialog, com.bytedance.android.gamecp.common.ui.LiveDialog] */
    @Override // X.C0WW6
    public final void LIZ(Activity activity, final C0WVT c0wvt, String[] permissions) {
        String string;
        String string2;
        String string3;
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C826460WNl c826460WNl = new C826460WNl(activity, 5);
        String string4 = null;
        if (activity != null) {
            string = activity.getString(R.string.__res_0x7f1135b3);
        } else {
            string = null;
        }
        c826460WNl.LIZ.LIZJ = string;
        if (activity != null) {
            string2 = activity.getString(R.string.__res_0x7f1135b1, C197308121n.LIZ(activity, (String[]) Arrays.copyOf(permissions, permissions.length)));
        } else {
            string2 = null;
        }
        c826460WNl.LIZ.LIZLLL = string2;
        c826460WNl.LJ(UtilityKotlinExtentionsKt.LIZIZ(4));
        if (activity != null) {
            string3 = activity.getString(R.string.__res_0x7f1135c8);
        } else {
            string3 = null;
        }
        c826460WNl.LIZJ(0, string3, new ACListenerS253S0200000_20(c0wvt, objectRef, 12));
        if (activity != null) {
            string4 = activity.getString(R.string.__res_0x7f113465);
        }
        c826460WNl.LIZJ(1, string4, new ACListenerS253S0200000_20(c0wvt, objectRef, 13));
        DialogInterface.OnCancelListener onCancelListener = new DialogInterface.OnCancelListener() { // from class: X.0WVW
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                C0WVT c0wvt2 = c0wvt;
                if (c0wvt2 != null) {
                    c0wvt2.cancel();
                }
            }
        };
        C826450WNk c826450WNk = c826460WNl.LIZ;
        c826450WNk.LJFF = onCancelListener;
        c826450WNk.LJI = true;
        ?? LIZ = c826460WNl.LIZ();
        objectRef.element = LIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(LIZ);
    }
}
