package X;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N3E, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N3E extends LinearLayout {
    public int a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.com.PriceView", "com_bytedance_android_shopping_mall_homepage_card_common_PriceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setColorRedValue(String colorString) {
        Intrinsics.checkNotNullParameter(colorString, "colorString");
        try {
            this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(colorString);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.com.PriceView", "setColorRedValue", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, O.C("an error occurs when parsing color ", colorString));
        }
        this.b.setTextColor(this.a);
        this.c.setTextColor(this.a);
        this.d.setTextColor(this.a);
        this.e.setTextColor(this.a);
        this.f.setTextColor(this.a);
    }

    public C0N3E(Context context) {
        String str;
        super(context);
        HybridAppInfoService.INSTANCE.getClass();
        if (HybridAppInfoService.LJIIL()) {
            str = "#FE496A";
        } else {
            str = "#FF002A";
        }
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        TextView textView = new TextView(getContext());
        textView.setTextColor(this.a);
        textView.setTextSize(1, 13.0f);
        textView.setIncludeFontPadding(false);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        this.b = textView;
        TextView textView2 = new TextView(getContext());
        textView2.setTextColor(this.a);
        textView2.setTextSize(1, 18.0f);
        textView2.setIncludeFontPadding(false);
        textView2.setMaxLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        this.c = textView2;
        TextView textView3 = new TextView(getContext());
        textView3.setTextColor(this.a);
        textView3.setTextSize(1, 13.0f);
        textView3.setIncludeFontPadding(false);
        textView3.setMaxLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        this.d = textView3;
        TextView textView4 = new TextView(getContext());
        textView4.setTextColor(this.a);
        textView4.setTextSize(1, 11.0f);
        textView4.setIncludeFontPadding(false);
        textView4.setMaxLines(1);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        this.e = textView4;
        TextView textView5 = new TextView(getContext());
        textView5.setTextColor(this.a);
        textView5.setTextSize(1, 11.0f);
        textView5.setIncludeFontPadding(false);
        textView5.setMaxLines(1);
        textView5.setEllipsize(TextUtils.TruncateAt.END);
        this.f = textView5;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = C589700Mxp.LIZLLL(1);
        addView(textView, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(C589700Mxp.LIZLLL(1), 0, 0, 0);
        addView(textView2, layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.bottomMargin = C589700Mxp.LIZLLL(1);
        addView(textView3, layoutParams3);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.setMargins(C589700Mxp.LIZLLL(1), 0, 0, C589700Mxp.LIZLLL(1));
        addView(textView4, layoutParams4);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.setMargins(C589700Mxp.LIZLLL(4), 0, C589700Mxp.LIZLLL(7), C589700Mxp.LIZLLL(1));
        addView(textView5, layoutParams5);
    }
}
