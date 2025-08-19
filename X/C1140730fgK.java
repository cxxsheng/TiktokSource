package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.info.ScreenUtils;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.experiment.AssistantLayoutOpt;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0fgK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1140730fgK extends ConstraintLayout {
    public Map<Integer, View> a;
    public final InterfaceC13423057a b;
    public final Lazy c;
    public final C1136690fZo d;

    private final float getMarginValue() {
        return ((Number) this.c.getValue()).floatValue();
    }

    public final View D1(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dyl.v.pop.ass9", "com_ss_android_ugc_aweme_dylite_assistant_view_popover_AssistantPopoverContentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v11, types: [int] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.String] */
    public C1140730fgK(FragmentActivity context, C1140590fg6 clickListener, C1136690fZo assistantModel) {
        String strLIZJ;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        String strLJ;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor4;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor5;
        String strLIZ;
        String strLIZIZ;
        String strLIZJ2;
        String strLIZIZ2;
        String strLIZLLL;
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(assistantModel, "assistantModel");
        this.a = new LinkedHashMap();
        this.b = clickListener;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4((Context) context, 188));
        this.d = assistantModel;
        ViewGroup.inflate(getContext(), R.layout.__res_0x7f0d026d, this);
        if (((Boolean) AssistantLayoutOpt.LIZ.getValue()).booleanValue()) {
            setId(R.id.a5n);
            SceneContextHookUtil.setViewInvokePoint(this, "com.ss.android.ugc.aweme.dylite_assistant.view.popover.AssistantPopoverContentView.doInitContent()");
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            layoutParams.leftToLeft = R.id.a5n;
            layoutParams.rightToRight = R.id.a5n;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(D1(R.id.container), layoutParams);
        }
        setMinWidth((int) (ScreenUtils.INSTANCE.getScreenWidth(getContext()) - (2 * getMarginValue())));
        TextView textView = (TextView) D1(R.id.i2r);
        C1137920fbn c1137920fbnLJI = assistantModel.LJI();
        if (c1137920fbnLJI != null) {
            strLIZJ = c1137920fbnLJI.LIZJ();
        } else {
            strLIZJ = null;
        }
        textView.setText(strLIZJ);
        try {
            C1137920fbn c1137920fbnLJI2 = assistantModel.LJI();
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((c1137920fbnLJI2 == null || (strLIZLLL = c1137920fbnLJI2.LIZLLL()) == null) ? "#161823" : strLIZLLL);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dyl.v.pop.ass9", "doincon2", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("guideTextColor errorMsg = ");
            sb.append(th.getMessage());
            ALog.e("AssistantPopoverContentView", StringBuilderCache.release(sb));
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
        }
        ((TextView) D1(R.id.i2r)).setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        C1137920fbn c1137920fbnLJI3 = this.d.LJI();
        if (c1137920fbnLJI3 != null) {
            strLJ = c1137920fbnLJI3.LJ();
        } else {
            strLJ = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) strLJ);
        lightenImageRequestBuilderLoad.LJIJI = R.drawable.__res_0x7f081874;
        lightenImageRequestBuilderLoad.intoImageView((ImageView) D1(R.id.j5l));
        lightenImageRequestBuilderLoad.display();
        TextView textView2 = (TextView) D1(R.id.j6f);
        C1137920fbn c1137920fbnLJI4 = this.d.LJI();
        textView2.setText(c1137920fbnLJI4 != null ? c1137920fbnLJI4.LIZ() : null);
        try {
            C1137920fbn c1137920fbnLJI5 = this.d.LJI();
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((c1137920fbnLJI5 == null || (strLIZIZ2 = c1137920fbnLJI5.LIZIZ()) == null) ? "#F58900" : strLIZIZ2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.dyl.v.pop.ass9", "doincon2", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("goldAmountColor errorMsg = ");
            sb2.append(th2.getMessage());
            ALog.e("AssistantPopoverContentView", StringBuilderCache.release(sb2));
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F58900");
        }
        ((TextView) D1(R.id.j6f)).setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
        try {
            C1140760fgN c1140760fgNLIZLLL = this.d.LIZLLL();
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((c1140760fgNLIZLLL == null || (strLIZJ2 = c1140760fgNLIZLLL.LIZJ()) == null) ? "#ECF8FF" : strLIZJ2);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.dyl.v.pop.ass9", "doincon2", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("startColor errorMsg = ");
            sb3.append(th3.getMessage());
            ALog.e("AssistantPopoverContentView", StringBuilderCache.release(sb3));
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ECF8FF");
        }
        String strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = "#F4FFFC";
        try {
            C1140760fgN c1140760fgNLIZLLL2 = this.d.LIZLLL();
            strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((c1140760fgNLIZLLL2 == null || (strLIZIZ = c1140760fgNLIZLLL2.LIZIZ()) == null) ? "#F4FFFC" : strLIZIZ);
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor4 = strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.dyl.v.pop.ass9", "doincon2", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("AssistantPopoverContentView", "midColor errorMsg = " + th4.getMessage());
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        }
        try {
            C1140760fgN c1140760fgNLIZLLL3 = this.d.LIZLLL();
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((c1140760fgNLIZLLL3 == null || (strLIZ = c1140760fgNLIZLLL3.LIZ()) == null) ? "#FFF3F3" : strLIZ);
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.dyl.v.pop.ass9", "doincon2", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("AssistantPopoverContentView", "endColor errorMsg = " + th5.getMessage());
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFF3F3");
        }
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor4, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor5});
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(getContext(), 16.0f));
        setBackground(gradientDrawable);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(D1(R.id.cy4), new ACListenerS40S0100000_2(this, 1941));
    }
}
