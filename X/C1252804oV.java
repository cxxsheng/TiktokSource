package X;

import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.04oV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public class C1252804oV extends C13293052a {
    @Override // X.C13293052a, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/sandbox/fragment/ErrorTipAuthFragment";
    }

    @Override // X.C13293052a, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ErrorTipAuthFragment";
    }

    public static C1252804oV vV(String str, String str2) {
        C1252804oV c1252804oV = new C1252804oV();
        Bundle bundle = new Bundle();
        bundle.putString("error_tip", str);
        bundle.putString("error_desc", str2);
        c1252804oV.setArguments(bundle);
        return c1252804oV;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        ALog.i("ErrorTipAuthFragment", "error tip page show");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d1273, viewGroup, false);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1p7_res_0x7f0ab44c);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1p6_res_0x7f0ab44b);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1p5_res_0x7f0ab44a);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("error_tip");
            if (!TextUtils.isEmpty(string)) {
                textView.setText(string);
            }
            String string2 = arguments.getString("error_desc");
            if (!TextUtils.isEmpty(string2)) {
                textView2.setText(string2);
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(8);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 4641));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
