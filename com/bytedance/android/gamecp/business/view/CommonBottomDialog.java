package com.bytedance.android.gamecp.business.view;

import X.C054V;
import X.C0WPS;
import X.C1261604pv;
import X.C826900WPd;
import Y.ACListenerS4S0300000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.gamedetail.view.BaseGamePromoteDetailDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CommonBottomDialog extends BaseGamePromoteDetailDialog {
    public final C054V params;

    private final View getIntervalBlockView() {
        View view = new View(getContext());
        view.setBackgroundColor(this.params.LIZLLL);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, C826900WPd.LIZIZ(8.0f)));
        return view;
    }

    private final View getIntervalLineView() {
        View view = new View(getContext());
        view.setBackgroundResource(R.color.__res_0x7f060cb1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, C826900WPd.LIZIZ(1.0f)));
        return view;
    }

    private final void initView() {
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.piu);
        C1261604pv c1261604pv = this.params.LIZ;
        if (c1261604pv != null && viewGroup != null) {
            viewGroup.addView(getTitleItemTextView(c1261604pv));
            viewGroup.addView(getIntervalLineView());
        }
        for (C1261604pv c1261604pv2 : this.params.LIZIZ) {
            if (viewGroup != null) {
                viewGroup.addView(getDefaultItemTextView(c1261604pv2));
                viewGroup.addView(getIntervalLineView());
            }
        }
        C1261604pv c1261604pv3 = this.params.LIZJ;
        if (c1261604pv3 != null && viewGroup != null) {
            viewGroup.addView(getIntervalBlockView());
            viewGroup.addView(getDefaultItemTextView(c1261604pv3));
        }
    }

    private final void initWindow() {
        WindowManager.LayoutParams attributes;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            attributes = window2.getAttributes();
        } else {
            attributes = null;
        }
        if (!C0WPS.LIZ()) {
            if (attributes != null) {
                attributes.width = -1;
                attributes.gravity = 80;
            }
        } else if (attributes != null) {
            attributes.width = C826900WPd.LIZIZ(393.0f);
            attributes.gravity = 8388693;
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setAttributes(attributes);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setDimAmount(0.0f);
        }
    }

    private final TextView getDefaultItemTextView(C1261604pv c1261604pv) {
        TextView textView = new TextView(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-1, this.params.LJFF));
        textView.setGravity(17);
        textView.setTextSize(1, this.params.LJ);
        textView.setTextColor(this.params.LJI);
        textView.setText(c1261604pv.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS4S0300000_2(c1261604pv, this, textView, 10));
        return textView;
    }

    private final TextView getTitleItemTextView(C1261604pv c1261604pv) {
        TextView textView = new TextView(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-1, this.params.LJFF));
        textView.setGravity(17);
        textView.setTextSize(1, this.params.LJ);
        textView.setTextColor(this.params.LJI);
        textView.setText(c1261604pv.LIZ);
        return textView;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.params.LJII) {
            setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1411, (ViewGroup) null));
        } else {
            setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1412, (ViewGroup) null));
        }
        initWindow();
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonBottomDialog(Context context, C054V params) {
        super(context, R.style.__res_0x7f12080e);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.params = params;
    }
}
