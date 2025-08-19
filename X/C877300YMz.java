package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0YMz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C877300YMz extends C05F9 {
    public final DmtTextView a;
    public final DmtTextView b;
    public final View c;
    public final View d;
    public AwemeRawAd e;

    @Override // X.C05F9, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.sea.vie3.sea42", "com_ss_android_ugc_aweme_ad_search_views_SearchLabelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C877300YMz(Context context) {
        super(context, null, 0);
        LinearLayout.inflate(context, R.layout.__res_0x7f0d20d5, this);
        setOrientation(0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2v_res_0x7f0a04d6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2y_res_0x7f0a04d9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w1a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w0__res_0x7f0a9668);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v5, types: [int] */
    public final void LIZ(AwemeRawAd awemeRawAd) {
        AwemeTextLabelModel label;
        String whiteBgColor;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        String textColor;
        AwemeTextLabelModel label2;
        boolean zIsNightMode;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        String whiteBgColor2;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
        String textColor2;
        AwemeTextLabelModel label3;
        String textColor3;
        this.e = awemeRawAd;
        int i = 8;
        if (awemeRawAd != null && awemeRawAd.getLabel() != null) {
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = -1;
            String str = "";
            boolean zIsNightMode2 = true;
            if (C877410YNk.LJIILIIL(awemeRawAd)) {
                this.a.setVisibility(8);
                this.c.setVisibility(0);
                this.b.setVisibility(0);
                this.d.setVisibility(8);
                AwemeRawAd awemeRawAd2 = this.e;
                if (awemeRawAd2 != null && awemeRawAd2.getLabel() != null) {
                    i = 0;
                }
                setVisibility(i);
                AwemeRawAd awemeRawAd3 = this.e;
                if (awemeRawAd3 != null && (label3 = awemeRawAd3.getLabel()) != null) {
                    InterfaceC1572150quA interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ();
                    try {
                        if (interfaceC1572150quALIZ != null && !interfaceC1572150quALIZ.isNightMode()) {
                            textColor3 = label3.getWhiteTextColor();
                        } else {
                            textColor3 = label3.getTextColor();
                        }
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor3);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.sea.vie3.sea42", "bidouplu1lab", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    this.b.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
                    this.b.setText(label3.getLabelName());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS16S0200000_2(label3, this, 1248));
                    AwemeRawAd awemeRawAd4 = this.e;
                    if (awemeRawAd4 != null) {
                        DmtTextView dmtTextView = this.b;
                        String labelName = label3.getLabelName();
                        if (labelName != null) {
                            str = labelName;
                        }
                        C832220We1.LIZ(dmtTextView, awemeRawAd4, str);
                        return;
                    }
                    return;
                }
                return;
            }
            if (C877410YNk.LJIILL(awemeRawAd)) {
                this.a.setVisibility(0);
                this.c.setVisibility(8);
                this.b.setVisibility(8);
                this.d.setVisibility(0);
                DmtTextView dmtTextView2 = this.a;
                ViewGroup.LayoutParams layoutParams = dmtTextView2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMargins(0, 0, 0, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView2, marginLayoutParams);
                AwemeRawAd awemeRawAd5 = this.e;
                if (awemeRawAd5 != null && awemeRawAd5.getLabel() != null) {
                    i = 0;
                }
                setVisibility(i);
                AwemeRawAd awemeRawAd6 = this.e;
                if (awemeRawAd6 != null && (label2 = awemeRawAd6.getLabel()) != null) {
                    InterfaceC1572150quA interfaceC1572150quALIZ2 = C19779812Kj.LIZ.LIZ();
                    if (interfaceC1572150quALIZ2 != null) {
                        zIsNightMode = interfaceC1572150quALIZ2.isNightMode();
                    } else {
                        zIsNightMode = true;
                    }
                    try {
                        if (!zIsNightMode) {
                            textColor2 = label2.getWhiteTextColor();
                        } else {
                            textColor2 = label2.getTextColor();
                        }
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor2);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ad.sea.vie3.sea42", "biadtagandfee", "java/lang/Exception", ProfileManager.VERSION);
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
                    }
                    this.a.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    this.a.setText(label2.getLabelName());
                    if (zIsNightMode) {
                        whiteBgColor2 = label2.getBgColor();
                    } else {
                        whiteBgColor2 = label2.getWhiteBgColor();
                    }
                    try {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(whiteBgColor2);
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ad.sea.vie3.sea42", "biadtagandfee", "java/lang/Exception", ProfileManager.VERSION);
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601d8);
                    }
                    setBackgroundDrawable(ViewUtils.LIZJ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22, -1, 0, new float[]{0.0f, UnitUtils.dp2px(4.0d), 0.0f, UnitUtils.dp2px(4.0d)}));
                    if (getLayoutParams() != null) {
                        float f = (float) 2.5d;
                        setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    AwemeRawAd awemeRawAd7 = this.e;
                    if (awemeRawAd7 != null) {
                        DmtTextView dmtTextView3 = this.a;
                        String labelName2 = label2.getLabelName();
                        if (labelName2 != null) {
                            str = labelName2;
                        }
                        C832220We1.LIZ(dmtTextView3, awemeRawAd7, str);
                        return;
                    }
                    return;
                }
                return;
            }
            this.a.setVisibility(0);
            this.c.setVisibility(8);
            this.b.setVisibility(8);
            this.d.setVisibility(8);
            AwemeRawAd awemeRawAd8 = this.e;
            if (awemeRawAd8 != null && awemeRawAd8.getLabel() != null) {
                i = 0;
            }
            setVisibility(i);
            AwemeRawAd awemeRawAd9 = this.e;
            if (awemeRawAd9 != null && (label = awemeRawAd9.getLabel()) != null) {
                InterfaceC1572150quA interfaceC1572150quALIZ3 = C19779812Kj.LIZ.LIZ();
                if (interfaceC1572150quALIZ3 != null) {
                    zIsNightMode2 = interfaceC1572150quALIZ3.isNightMode();
                }
                String strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = "bilab";
                try {
                    if (!zIsNightMode2) {
                        textColor = label.getWhiteTextColor();
                    } else {
                        textColor = label.getTextColor();
                    }
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor);
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ad.sea.vie3.sea42", "bilab", "java/lang/Exception", ProfileManager.VERSION);
                }
                this.a.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
                if (zIsNightMode2) {
                    whiteBgColor = label.getBgColor();
                } else {
                    whiteBgColor = label.getWhiteBgColor();
                }
                try {
                    strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(whiteBgColor);
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                } catch (Exception e5) {
                    CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.ad.sea.vie3.sea42", strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, "java/lang/Exception", ProfileManager.VERSION);
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601d8);
                }
                this.a.setBackgroundDrawable(ViewUtils.LIZIZ(UnitUtils.dp2px(2.0d), iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
                this.a.setText(label.getLabelName());
                AwemeRawAd awemeRawAd10 = this.e;
                if (awemeRawAd10 != null) {
                    DmtTextView dmtTextView4 = this.a;
                    String labelName3 = label.getLabelName();
                    if (labelName3 != null) {
                        str = labelName3;
                    }
                    C832220We1.LIZ(dmtTextView4, awemeRawAd10, str);
                    return;
                }
                return;
            }
            return;
        }
        setVisibility(8);
    }
}
