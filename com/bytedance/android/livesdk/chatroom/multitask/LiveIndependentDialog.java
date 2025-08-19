package com.bytedance.android.livesdk.chatroom.multitask;

import X.C07EL;
import X.C07EN;
import X.C1621630sBy;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import com.bytedance.android.livesdk.widget.roundcorner.RoundCornerImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveIndependentDialog extends BaseIndependentDialog {
    public static final C07EN Companion = new Object() { // from class: X.07EN
    };
    public final Context mContext;
    public final C07EL mParams;

    private final View generateImageView() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        RoundCornerImageView roundCornerImageView = new RoundCornerImageView(context, null, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(roundCornerImageView, new ViewGroup.MarginLayoutParams(-1, (int) (C1621630sBy.LJJI() / 1.6741072f)));
        roundCornerImageView.updateRadius(C1621630sBy.LIZJ(20.0f), 0, C1621630sBy.LIZJ(20.0f), 0);
        OfflineImageUtils.INSTANCE.loadOfflineImg(roundCornerImageView, this.mParams.LIZ);
        return roundCornerImageView;
    }

    private final View generateButtonView() {
        TextView textView = new TextView(this.mContext);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.MarginLayoutParams(C1621630sBy.LIZJ(342.0f), -1));
        textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06207b));
        textView.setTextSize(1, 15.0f);
        textView.setText(this.mParams.LIZJ);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setGravity(17);
        textView.setBackgroundResource(R.drawable.__res_0x7f086d35);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS41S0100000_3(this, 112));
        LinearLayout linearLayout = new LinearLayout(this.mContext);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.MarginLayoutParams(-1, C1621630sBy.LIZJ(66.0f)));
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, 0, 0, C1621630sBy.LIZJ(24.0f));
        linearLayout.setBackgroundResource(this.mParams.LIZLLL);
        linearLayout.addView(textView);
        return linearLayout;
    }

    private final View generateTitleView() {
        TextView textView = new TextView(this.mContext);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.MarginLayoutParams(-1, C1621630sBy.LIZJ(62.0f)));
        textView.setGravity(17);
        textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06207b));
        textView.setTextSize(1, 17.0f);
        textView.setText(this.mParams.LIZIZ);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setPadding(0, C1621630sBy.LIZJ(24.0f), 0, C1621630sBy.LIZJ(14.0f));
        textView.setBackgroundResource(this.mParams.LIZLLL);
        return textView;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayout = new LinearLayout(this.mContext);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-1, -1));
        linearLayout.setGravity(81);
        linearLayout.setOrientation(1);
        linearLayout.addView(generateImageView());
        linearLayout.addView(generateTitleView());
        linearLayout.addView(generateButtonView());
        setContentView(linearLayout);
    }

    public LiveIndependentDialog(Context context, C07EL c07el) {
        super(context, true);
        this.mContext = context;
        this.mParams = c07el;
    }
}
