package com.bytedance.android.livesdk.ktvimpl.base.view;

import X.C1261704pw;
import X.C1281204t5;
import X.C1621630sBy;
import Y.ACListenerS4S0300000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.common.BaseLiveDialog;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CommonBottomDialog extends BaseLiveDialog {
    public final C1281204t5 params;

    private final View getIntervalBlockView() {
        View view = new View(getContext());
        view.setBackgroundColor(this.params.LIZLLL);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, C1621630sBy.LIZJ(8.0f)));
        return view;
    }

    private final View getIntervalLineView() {
        View view = new View(getContext());
        view.setBackgroundResource(R.color.__res_0x7f061e20);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, C1621630sBy.LIZJ(1.0f)));
        return view;
    }

    private final TextView getDefaultItemTextView(C1261704pw c1261704pw) {
        TextView textView = new TextView(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-1, this.params.LJFF));
        textView.setGravity(17);
        textView.setTextSize(1, this.params.LJ);
        textView.setTextColor(this.params.LJI);
        textView.setText(c1261704pw.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS4S0300000_2(c1261704pw, this, textView, 22));
        return textView;
    }

    private final TextView getTitleItemTextView(C1261704pw c1261704pw) {
        TextView textView = new TextView(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-1, this.params.LJFF));
        textView.setGravity(17);
        textView.setTextSize(1, this.params.LJ);
        textView.setTextColor(this.params.LJI);
        textView.setText(c1261704pw.LIZ);
        return textView;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3955, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        C1261704pw c1261704pw = this.params.LIZ;
        if (c1261704pw != null) {
            viewGroup.addView(getTitleItemTextView(c1261704pw));
            viewGroup.addView(getIntervalLineView());
        }
        Iterator<T> it = this.params.LIZIZ.iterator();
        while (it.hasNext()) {
            viewGroup.addView(getDefaultItemTextView((C1261704pw) it.next()));
            viewGroup.addView(getIntervalLineView());
        }
        C1261704pw c1261704pw2 = this.params.LIZJ;
        if (c1261704pw2 != null) {
            viewGroup.addView(getIntervalBlockView());
            viewGroup.addView(getDefaultItemTextView(c1261704pw2));
        }
        setContentView(viewGroup);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonBottomDialog(Context context, C1281204t5 params) {
        super(context, true);
        Intrinsics.checkNotNullParameter(params, "params");
        this.params = params;
    }
}
