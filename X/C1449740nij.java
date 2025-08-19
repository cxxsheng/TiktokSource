package X;

import Y.ACListenerS206S0000000_30;
import Y.ACListenerS56S1200000_3;
import android.app.Activity;
import android.app.AlertDialog;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0nij, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1449740nij {
    public static void LIZ(Activity activity, String str, InterfaceC1034210cuW interfaceC1034210cuW, View.OnClickListener onClickListener) {
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        SpannableString spannableString = new SpannableString(activity.getString(R.string.__res_0x7f11a045));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.__res_0x7f06205c)), 1, 16, 33);
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 18.0f);
        textView.setText(spannableString);
        textView.setPadding(C1621630sBy.LIZJ(30.0f), C1621630sBy.LIZJ(20.0f), C1621630sBy.LIZJ(30.0f), C1621630sBy.LIZJ(10.0f));
        textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, onClickListener);
        builder.setCustomTitle(textView).setNegativeButton(R.string.__res_0x7f11a043, new ACListenerS206S0000000_30(20)).setPositiveButton(R.string.__res_0x7f11a044, new ACListenerS56S1200000_3(activity, str, interfaceC1034210cuW, 3)).setCancelable(false);
        AlertDialog alertDialogCreate = builder.create();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialogCreate);
        alertDialogCreate.getButton(-1).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.__res_0x7f06205c));
        alertDialogCreate.getButton(-2).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.__res_0x7f061ffc));
    }
}
