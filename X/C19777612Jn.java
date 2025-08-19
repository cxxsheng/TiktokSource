package X;

import Y.ACListenerS561S0100000_39;
import android.app.Activity;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Jn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19777612Jn {
    public static final C19777612Jn LIZ = new C19777612Jn();

    public static void LIZ(Activity activity, DialogInterface.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            return;
        }
        String string = activity.getString(R.string.__res_0x7f112198);
        DialogInterfaceOnClickListenerC19777712Jo dialogInterfaceOnClickListenerC19777712Jo = new DialogInterface.OnClickListener() { // from class: X.12Jo
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        };
        ACListenerS561S0100000_39 aCListenerS561S0100000_39 = new ACListenerS561S0100000_39(onClickListener, 8);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setTitle((CharSequence) null);
        builder.setMessage(string);
        builder.setNegativeButton(R.string.__res_0x7f112195, dialogInterfaceOnClickListenerC19777712Jo);
        builder.setPositiveButton(R.string.__res_0x7f112197, aCListenerS561S0100000_39);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.create());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.w.dia6", "sdi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
