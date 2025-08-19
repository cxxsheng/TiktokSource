package X;

import O.O;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.infopanel.action.DuxInfoPanelDoubleBtnActionView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.interfaces.DraweeController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.05eK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1444505eK extends LinearLayout {
    public DuxTextView a;
    public SmartImageView b;
    public DuxTextView c;
    public DuxInfoPanelDoubleBtnActionView d;
    public boolean e;
    public final Lazy f;

    private final float getLargeMode() {
        return ((Number) this.f.getValue()).floatValue();
    }

    public final void LIZ() {
        Number numberValueOf;
        setOrientation(1);
        if (this.e) {
            numberValueOf = Float.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * getLargeMode());
        } else {
            numberValueOf = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601ae);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        float f = 16;
        layoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams);
        duxTextView.setTextSize(0, numberValueOf.floatValue());
        duxTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        this.a = duxTextView;
        SmartImageView smartImageView = new SmartImageView(getContext());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        layoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        layoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams2);
        this.b = smartImageView;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        DuxTextView duxTextView2 = new DuxTextView(context2, null, 0);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 1;
        layoutParams3.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView2, layoutParams3);
        duxTextView2.setTextSize(0, numberValueOf.floatValue());
        duxTextView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        this.c = duxTextView2;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView = new DuxInfoPanelDoubleBtnActionView(context3, DuxInfoPanelDoubleBtnActionView.Style.PRIMARY_SECONDARY, false, 12);
        duxInfoPanelDoubleBtnActionView.configLeftBtn("拒绝", new View.OnClickListener() { // from class: X.04iv
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1218204iv.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1218204iv viewOnClickListenerC1218204iv, View view) {
                String simpleName;
                viewOnClickListenerC1218204iv.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1218204iv.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ali.tem.typ.nat16.v.AlienCardSubscribePanelView$initView$4$1", "com_ss_android_ugc_aweme_feed_alien_card_template_type_natives_view_AlienCardSubscribePanelView$initView$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        duxInfoPanelDoubleBtnActionView.configRightBtn("允许", new View.OnClickListener() { // from class: X.04iw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1218304iw.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1218304iw viewOnClickListenerC1218304iw, View view) {
                String simpleName;
                viewOnClickListenerC1218304iw.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1218304iw.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ali.tem.typ.nat16.v.AlienCardSubscribePanelView$initView$4$2", "com_ss_android_ugc_aweme_feed_alien_card_template_type_natives_view_AlienCardSubscribePanelView$initView$4$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.d = duxInfoPanelDoubleBtnActionView;
        addView(this.a);
        addView(this.b);
        addView(this.c);
        addView(this.d);
    }

    public final void setAdaptLargeFont(boolean z) {
        this.e = z;
    }

    public final void setCancelListener(View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView = this.d;
        if (duxInfoPanelDoubleBtnActionView != null) {
            duxInfoPanelDoubleBtnActionView.configLeftBtn("拒绝", onClickListener);
        }
    }

    public final void setConfirmListener(View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView = this.d;
        if (duxInfoPanelDoubleBtnActionView != null) {
            duxInfoPanelDoubleBtnActionView.configRightBtn("允许", onClickListener);
        }
    }

    public final void setDesc(CharSequence charSequence) {
        DuxTextView duxTextView;
        if (charSequence != null && (duxTextView = this.a) != null) {
            duxTextView.setText(charSequence);
        }
    }

    public final void setImageDesc(CharSequence charSequence) {
        DuxTextView duxTextView;
        if (charSequence != null && (duxTextView = this.c) != null) {
            duxTextView.setText(charSequence);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1444505eK(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = CommonUtilsKt.LJJIIZ(AFLambdaS300S0000000_4.get$arr$(335));
    }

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ali.tem.typ.nat16.v.ali11", "com_ss_android_ugc_aweme_feed_alien_card_template_type_natives_view_AlienCardSubscribePanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setImage(Object obj) {
        try {
            if (obj instanceof Drawable) {
                SmartImageView smartImageView = this.b;
                if (smartImageView != null) {
                    smartImageView.setImageDrawable((Drawable) obj);
                    return;
                }
                return;
            }
            if (obj instanceof DraweeController) {
                SmartImageView smartImageView2 = this.b;
                if (smartImageView2 != null) {
                    smartImageView2.setController((DraweeController) obj);
                    return;
                }
                return;
            }
            SmartImageView smartImageView3 = this.b;
            if (smartImageView3 != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(obj);
                lightenImageRequestBuilderLoad.into(smartImageView3);
                lightenImageRequestBuilderLoad.display();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ali.tem.typ.nat16.v.ali11", "seim", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "ACTSubscribePanelView", O.C("setImage error:", e.getMessage()));
        }
    }
}
