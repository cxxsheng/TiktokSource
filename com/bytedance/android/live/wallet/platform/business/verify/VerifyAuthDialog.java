package com.bytedance.android.live.wallet.platform.business.verify;

import X.C1414670moA;
import X.C1417590mss;
import X.C1435000nKx;
import X.C1435010nKy;
import X.C1486740ogP;
import X.C1621630sBy;
import X.InterfaceC1414680moB;
import X.InterfaceC1422810n1I;
import Y.ACListenerS19S0400000_30;
import Y.ACListenerS67S0100000_30;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.wallet.platform.business.verify.VerifyAuthDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes25.dex */
public final class VerifyAuthDialog extends DialogFragment implements InterfaceC1422810n1I {
    public static final C1435010nKy Companion = new Object() { // from class: X.0nKy
    };
    public String appId;
    public String id;
    public String merchantId;
    public String name;
    public InterfaceC1414680moB onAuthVerifyCallback;
    public C1417590mss verifyAuthHandler;

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        dismissAllowingStateLoss();
    }

    @Override // X.InterfaceC1422810n1I
    public void dismissSelf() {
        dismiss();
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getId() {
        return this.id;
    }

    public final String getMerchantId() {
        return this.merchantId;
    }

    public final String getName() {
        return this.name;
    }

    public final InterfaceC1414680moB getOnAuthVerifyCallback() {
        return this.onAuthVerifyCallback;
    }

    public final C1417590mss getVerifyAuthHandler() {
        return this.verifyAuthHandler;
    }

    @Override // X.InterfaceC1422810n1I
    public String appId() {
        String str = this.appId;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1422810n1I
    public Activity host() {
        return getActivity();
    }

    @Override // X.InterfaceC1422810n1I
    public String merchantId() {
        String str = this.merchantId;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final boolean onBackPressed() throws JSONException {
        InterfaceC1414680moB interfaceC1414680moB = this.onAuthVerifyCallback;
        if (interfaceC1414680moB != null) {
            ((C1414670moA) interfaceC1414680moB).LIZ.lambda$invoke$0(false);
        }
        dismiss();
        return false;
    }

    public final void setAppId(String str) {
        this.appId = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setMerchantId(String str) {
        this.merchantId = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setOnAuthVerifyCallback(InterfaceC1414680moB interfaceC1414680moB) {
        this.onAuthVerifyCallback = interfaceC1414680moB;
    }

    public final void setVerifyAuthHandler(C1417590mss c1417590mss) {
        this.verifyAuthHandler = c1417590mss;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b77);
        this.verifyAuthHandler = new C1417590mss(this, this.onAuthVerifyCallback);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            attributes.width = C1621630sBy.LJJI();
            attributes.height = C1621630sBy.LIZJ(325.0f);
            window.setAttributes(attributes);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null) {
            dialog3.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0nKw
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    return VerifyAuthDialog.onActivityCreated$lambda$1(this.a, dialogInterface, i, keyEvent);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1417590mss c1417590mss = this.verifyAuthHandler;
        if (c1417590mss != null) {
            String str = this.name;
            String str2 = this.id;
            final FragmentActivity activity = getActivity();
            C1435000nKx c1435000nKx = (C1435000nKx) C1486740ogP.LIZJ.getValue(null, C1486740ogP.LIZ[1]);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_name)).setText(view.getContext().getString(R.string.__res_0x7f118dea, str));
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2f__res_0x7f0ab903)).setText(view.getContext().getString(R.string.__res_0x7f119a5b, str2));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("确认申请即代表已阅读并同意  用户信息授权服务协议、抖音支付账户服务协议、抖音支付账户隐私权政策");
            final String strLIZIZ = c1435000nKx.LIZIZ();
            spannableStringBuilder.setSpan(new ClickableSpan(strLIZIZ, activity) { // from class: X.0muZ
                public final String a;
                public final Activity b;

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    Activity activity2 = this.b;
                    if (activity2 != null) {
                        ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity2.getApplicationContext(), R.color.__res_0x7f0623a3));
                        ds.setUnderlineText(false);
                    }
                }

                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Activity activity2;
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    String str3 = this.a;
                    if (str3 != null && str3.length() != 0 && (activity2 = this.b) != null) {
                        String str4 = this.a;
                        if (str4 == null) {
                            str4 = "";
                        }
                        if (!TextUtils.isEmpty(str4)) {
                            C1486690ogK.LIZIZ(activity2, str4);
                        }
                    }
                }

                {
                    this.a = strLIZIZ;
                    this.b = activity;
                }
            }, 15, 26, 33);
            final String strLIZ = c1435000nKx.LIZ();
            spannableStringBuilder.setSpan(new ClickableSpan(strLIZ, activity) { // from class: X.0muZ
                public final String a;
                public final Activity b;

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    Activity activity2 = this.b;
                    if (activity2 != null) {
                        ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity2.getApplicationContext(), R.color.__res_0x7f0623a3));
                        ds.setUnderlineText(false);
                    }
                }

                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Activity activity2;
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    String str3 = this.a;
                    if (str3 != null && str3.length() != 0 && (activity2 = this.b) != null) {
                        String str4 = this.a;
                        if (str4 == null) {
                            str4 = "";
                        }
                        if (!TextUtils.isEmpty(str4)) {
                            C1486690ogK.LIZIZ(activity2, str4);
                        }
                    }
                }

                {
                    this.a = strLIZ;
                    this.b = activity;
                }
            }, 26, 37, 33);
            final String strLIZJ = c1435000nKx.LIZJ();
            spannableStringBuilder.setSpan(new ClickableSpan(strLIZJ, activity) { // from class: X.0muZ
                public final String a;
                public final Activity b;

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    Activity activity2 = this.b;
                    if (activity2 != null) {
                        ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity2.getApplicationContext(), R.color.__res_0x7f0623a3));
                        ds.setUnderlineText(false);
                    }
                }

                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Activity activity2;
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    String str3 = this.a;
                    if (str3 != null && str3.length() != 0 && (activity2 = this.b) != null) {
                        String str4 = this.a;
                        if (str4 == null) {
                            str4 = "";
                        }
                        if (!TextUtils.isEmpty(str4)) {
                            C1486690ogK.LIZIZ(activity2, str4);
                        }
                    }
                }

                {
                    this.a = strLIZJ;
                    this.b = activity;
                }
            }, 37, 48, 33);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1m1_res_0x7f0ab3cc);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            textView.setText(spannableStringBuilder);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setHighlightColor(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_close), new ACListenerS67S0100000_30(c1417590mss, 0));
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1m7_res_0x7f0ab3d2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oq8);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            ProgressBar progressBar = (ProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            if (textView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS19S0400000_30(progressBar, view, c1417590mss, textView2, 0));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.name = arguments.getString("keyName");
            this.id = arguments.getString("keyId");
            this.merchantId = arguments.getString("keyMerchantId");
            this.appId = arguments.getString("keyAppid");
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3935, viewGroup, false);
    }

    public static final boolean onActivityCreated$lambda$1(VerifyAuthDialog verifyAuthDialog, DialogInterface dialogInterface, int i, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (4 == i && 1 == event.getAction()) {
            return verifyAuthDialog.onBackPressed();
        }
        return false;
    }
}
