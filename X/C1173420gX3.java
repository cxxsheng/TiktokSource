package X;

import android.animation.AnimatorSet;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.ui.DrawChildConstraintLayout;
import com.ss.android.ugc.aweme.search.voice.entrance.VosEntranceItem;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0gX3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1173420gX3 extends DrawChildConstraintLayout {
    public static final int l = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

    /* renamed from: m, reason: collision with root package name */
    public static final int f2970m;
    public static final int n;
    public static final int o;
    public static final int p;
    public static final int q;
    public static final int r;
    public static final int s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f2971t;
    public static final Map<String, C1173450gX6> u;
    public final int a;
    public final int b;
    public final View c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public String k;

    public final int getContentColor() {
        return this.b;
    }

    public final int getContentHeight() {
        return this.a;
    }

    public final String getCurStyle() {
        return this.k;
    }

    private final AnimatorSet getAnimateIn() {
        return (AnimatorSet) this.i.getValue();
    }

    private final AnimatorSet getAnimateOut() {
        return (AnimatorSet) this.j.getValue();
    }

    public final ImageView getEntranceBg() {
        return (ImageView) this.d.getValue();
    }

    public final View getEntranceFakeLine() {
        return (View) this.h.getValue();
    }

    public final VosEntranceItem getEntranceLeft() {
        return (VosEntranceItem) this.e.getValue();
    }

    public final View getEntranceLine() {
        return (View) this.g.getValue();
    }

    public final VosEntranceItem getEntranceRight() {
        return (VosEntranceItem) this.f.getValue();
    }

    static {
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        f2970m = iRoundToInt;
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        n = iRoundToInt2;
        o = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        p = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 46, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        q = iRoundToInt2;
        r = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        s = iRoundToInt;
        f2971t = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 26, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        Integer numValueOf = Integer.valueOf(R.string.__res_0x7f117a28);
        Integer numValueOf2 = Integer.valueOf(R.string.__res_0x7f117a07);
        u = MapsKt__MapsKt.mapOf(TuplesKt.to("view_key_voice_img_txt", new C1173450gX6(true, null, null, numValueOf, Integer.valueOf(R.drawable.__res_0x7f085601), null, true, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, 2854)), TuplesKt.to("view_key_voice_lottie_brief_txt", new C1173450gX6(true, null, null, numValueOf, null, numValueOf2, false, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 51, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, 15, 1750)), TuplesKt.to("view_key_voice_lottie", new C1173450gX6(false, null, null, null, null, numValueOf2, false, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 38, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, 15, 1758)));
    }

    public final void setCurStyle(String str) {
        this.k = str;
    }

    public final void D1(boolean z) {
        if (getAnimateIn().isStarted()) {
            getAnimateIn().cancel();
        }
        if (getVisibility() != 4 && !getAnimateOut().isStarted()) {
            if (z) {
                getAnimateOut().start();
            } else {
                this.c.setVisibility(4);
            }
        }
    }

    public final void H1(boolean z) {
        if (getAnimateOut().isStarted()) {
            getAnimateOut().cancel();
        }
        if (getVisibility() != 0 && !getAnimateIn().isStarted()) {
            if (z) {
                getAnimateIn().start();
            } else {
                this.c.setVisibility(0);
            }
        }
    }

    public final void I1(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams != null) {
                marginLayoutParams.width = -2;
                marginLayoutParams.height = i + (q * 2);
                marginLayoutParams.bottomMargin = r - q;
                marginLayoutParams.rightMargin = marginLayoutParams.rightMargin;
            }
        } else {
            marginLayoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, marginLayoutParams);
        int i2 = q;
        setPadding(i2, i2, i2, i2);
    }

    public final void P1(int i) {
        ViewGroup.LayoutParams layoutParams;
        VosEntranceItem entranceRight = getEntranceRight();
        ConstraintLayout.LayoutParams layoutParams2 = null;
        if (entranceRight != null) {
            layoutParams = entranceRight.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams) != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = i;
            layoutParams2.topToTop = 0;
            layoutParams2.bottomToBottom = 0;
        }
        VosEntranceItem entranceRight2 = getEntranceRight();
        if (entranceRight2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(entranceRight2, layoutParams2);
        }
    }

    public final void Q1(int i) {
        ViewGroup.LayoutParams layoutParams;
        View entranceFakeLine = getEntranceFakeLine();
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (entranceFakeLine != null) {
            layoutParams = entranceFakeLine.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.rightMargin = i;
        }
        View entranceFakeLine2 = getEntranceFakeLine();
        if (entranceFakeLine2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(entranceFakeLine2, marginLayoutParams);
        }
    }

    public final void T1(int i) {
        ViewGroup.LayoutParams layoutParams;
        View entranceLine = getEntranceLine();
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (entranceLine != null) {
            layoutParams = entranceLine.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.rightMargin = i;
            marginLayoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        View entranceLine2 = getEntranceLine();
        if (entranceLine2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(entranceLine2, marginLayoutParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ui.DrawChildConstraintLayout, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.voi.ent.ImageTextViewWithAi", "com_ss_android_ugc_aweme_search_voice_entrance_ImageTextViewWithAi_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void E1(View view, boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        UIUtils.setViewVisibility(view, i);
    }

    public final void L1(int i, int i2) {
        ViewGroup.LayoutParams layoutParams;
        VosEntranceItem entranceLeft = getEntranceLeft();
        ConstraintLayout.LayoutParams layoutParams2 = null;
        if (entranceLeft != null) {
            layoutParams = entranceLeft.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams) != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = i2;
            ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = i;
            if (layoutParams2 != null) {
                layoutParams2.topToTop = 0;
                layoutParams2.bottomToBottom = 0;
                layoutParams2.startToStart = 0;
            }
        }
        VosEntranceItem entranceLeft2 = getEntranceLeft();
        if (entranceLeft2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(entranceLeft2, layoutParams2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V1(com.ss.android.ugc.aweme.search.voice.entrance.VosEntranceItem r9, X.C1173450gX6 r10) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1173420gX3.V1(com.ss.android.ugc.aweme.search.voice.entrance.VosEntranceItem, X.0gX6):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1173420gX3(FragmentActivity context, AttributeSet attributeSet, int i) {
        String str;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = C1173360gWx.l;
        if (C0Z8X.LIZ(getContext())) {
            str = "#FFFFFF";
        } else {
            str = "#161823";
        }
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d313f, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.c = viewInflate;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1071));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1073));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1075));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1074));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1072));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1069));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1070));
    }
}
