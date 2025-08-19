package X;

import Y.ACListenerS258S0000000_2;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0VKM, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VKM {
    public static boolean LIZIZ() {
        boolean z;
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && curUser.getBindPhone() != null && curUser.getBindPhone().isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        boolean zIsEmpty = TextUtils.isEmpty(AccountProxyService.userService().getSafeMobileInfo());
        boolean zIsEmpty2 = TextUtils.isEmpty(AccountProxyService.userService().getOperatorUserInfo().LIZJ());
        if (z && zIsEmpty && zIsEmpty2) {
            return true;
        }
        return false;
    }

    public static DmtTextView LIZ(int i, Context context) {
        SpannableString spannableString = new SpannableString(context.getString(i));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0601f4)), 1, 16, 33);
        DmtTextView dmtTextView = new DmtTextView(context);
        dmtTextView.setTextSize(18.0f);
        dmtTextView.setText(spannableString);
        dmtTextView.setPadding((int) TypedValue.applyDimension(1, 30.0f, context.getResources().getDisplayMetrics()), (int) TypedValue.applyDimension(1, 20.0f, context.getResources().getDisplayMetrics()), (int) TypedValue.applyDimension(1, 30.0f, context.getResources().getDisplayMetrics()), (int) TypedValue.applyDimension(1, 10.0f, context.getResources().getDisplayMetrics()));
        dmtTextView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS258S0000000_2(0));
        return dmtTextView;
    }
}
