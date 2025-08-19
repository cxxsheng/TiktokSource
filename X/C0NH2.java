package X;

import Y.ACListenerS27S0200000_14;
import android.animation.Animator;
import android.animation.IntEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.base.widget.button.CornersButton;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.ShadowBackView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0NH2, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NH2 extends FrameLayout {
    public static final C0NH3 u = new C0NH3();
    public final View a;
    public final View b;
    public final View c;
    public final ImageView d;
    public final CornersButton e;
    public C0NH5 f;
    public int g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public final ValueAnimator l;

    /* renamed from: m, reason: collision with root package name */
    public final String f1824m;
    public Function1<? super Boolean, Unit> n;
    public final Map<String, String> o;
    public InterfaceC594940NEz p;
    public final int q;
    public final int r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f1825t;

    public final boolean getHasAddToWindow() {
        return this.k;
    }

    public final String getPreviousPageMob() {
        return this.f1824m;
    }

    public final HashMap<String, String> getBtmParams() {
        Fragment fragmentFt;
        InterfaceC594940NEz interfaceC594940NEz = this.p;
        if (interfaceC594940NEz != null) {
            fragmentFt = interfaceC594940NEz.ft();
        } else {
            fragmentFt = null;
        }
        PageFinder pageFinderVia = PageFinder.via(fragmentFt);
        if (pageFinderVia != null) {
            C0NFK.LIZ.getClass();
            return C0NFK.LIZIZ(pageFinderVia);
        }
        return new HashMap<>();
    }

    public final void LIZJ() {
        ShadowBackView shadowBackView;
        int i = this.q;
        if (i != 0 && i != 2) {
            if (i == 1 && (shadowBackView = (ShadowBackView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.zbv)) != null) {
                shadowBackView.setBackground(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06084d));
                return;
            }
            return;
        }
        if (this.h && !this.j) {
            if (this.i) {
                this.l.end();
            }
            final int width = this.e.getWidth();
            this.l.removeAllListeners();
            this.l.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0NH6
                public final /* synthetic */ int d = 0;
                public final IntEvaluator a = new IntEvaluator();

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator animation) {
                    Integer num;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Object animatedValue = animation.getAnimatedValue();
                    if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
                        C0NH2 c0nh2 = this.b;
                        int i2 = width;
                        int i3 = this.d;
                        num.intValue();
                        float animatedFraction = animation.getAnimatedFraction();
                        ViewGroup.LayoutParams layoutParams = c0nh2.e.getLayoutParams();
                        Integer numEvaluate = this.a.evaluate(animatedFraction, Integer.valueOf(i2), Integer.valueOf(i3));
                        Intrinsics.checkNotNullExpressionValue(numEvaluate, "evaluate(...)");
                        layoutParams.width = numEvaluate.intValue();
                        c0nh2.e.requestLayout();
                    }
                }
            });
            TimonTransmit.android_animation_Animator_addListener(this.l, new Animator.AnimatorListener() { // from class: X.0NH4
                public DelegateAnimatorListener _d_p;
                public final /* synthetic */ int a = 0;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C0NH2 c0nh2 = this.b;
                    int i2 = this.a;
                    if (i2 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c0nh2.h = z;
                    if (i2 != 0) {
                        c0nh2.i = false;
                    } else {
                        c0nh2.j = false;
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C0NH2 c0nh2 = this.b;
                    int i2 = this.a;
                    if (i2 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c0nh2.h = z;
                    if (i2 != 0) {
                        c0nh2.i = false;
                    } else {
                        c0nh2.j = false;
                        C1214150hak.LJII(c0nh2.d, C047S.LIZ(0));
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (this.a != 0) {
                        C0NH2 c0nh2 = this.b;
                        c0nh2.i = true;
                        C1214150hak.LJII(c0nh2.d, C047S.LIZ(2));
                        ObjectAnimator.ofFloat(this.b.e, (Property<CornersButton, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(300L).start();
                        return;
                    }
                    C0NH2 c0nh22 = this.b;
                    c0nh22.j = true;
                    ObjectAnimator.ofFloat(c0nh22.e, (Property<CornersButton, Float>) View.ALPHA, 1.0f, 0.0f).setDuration(300L).start();
                }
            });
            this.l.setDuration(300L).start();
        }
    }

    public final void setHasAddToWindow(boolean z) {
        this.k = z;
    }

    public final void setBackViewHolder(InterfaceC594940NEz holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.p = holder;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.v.ecm23", "com_ss_android_ugc_aweme_commerce_sdk_mall_view_ECMallBackView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static String LIZ(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("sku_ecom_scene_id", "");
        String str = "回到上一页";
        if (C1027390cjW.LIZ(strOptString)) {
            Intrinsics.checkNotNull(strOptString);
            for (String str2 : CollectionsKt___CollectionsKt.reversed(SequencesKt___SequencesKt.toList(StringsKt__StringsKt.splitToSequence$default((CharSequence) strOptString, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)))) {
                if (StringsKt__StringsKt.contains$default((CharSequence) "1001|1005|1002|1006|1061|1003|1007|1004|1008", (CharSequence) str2, false, 2, (Object) null)) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) "1001|1005", (CharSequence) str2, false, 2, (Object) null)) {
                        str = "回到直播";
                    } else if (StringsKt__StringsKt.contains$default((CharSequence) "1002|1006|1061", (CharSequence) str2, false, 2, (Object) null)) {
                        str = "回到视频";
                    } else if (StringsKt__StringsKt.contains$default((CharSequence) "1003|1007", (CharSequence) str2, false, 2, (Object) null)) {
                        str = "回到店铺";
                    } else if (StringsKt__StringsKt.contains$default((CharSequence) "1004|1008", (CharSequence) str2, false, 2, (Object) null)) {
                        str = "回到橱窗";
                    }
                }
            }
        }
        return str;
    }

    public final void LIZIZ(C0NH5 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.f = config;
        int i = this.q;
        if (i == 0) {
            if (TextUtils.equals("iesec_payment_success_page", config.LIZIZ)) {
                try {
                    this.e.setText(LIZ(new JSONObject(config.LIZJ)));
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.v.ecm23", "in", "java/lang/Exception", ProfileManager.VERSION);
                    this.e.setText("回到上一页");
                    return;
                }
            }
            this.e.setText(config.LIZ);
            return;
        }
        if (i == 2) {
            this.e.setText("返回");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NH2(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        int intValue = 0;
        this.h = true;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(1, 100);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "ofInt(...)");
        this.l = valueAnimatorOfInt;
        this.f1824m = "";
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("btm", "c5962.d531010");
        this.o = linkedHashMap;
        this.s = "";
        this.f1825t = "0";
        int intValue2 = ABManager.getInstance().getIntValue(true, "mall_back_view_style", 31744, 0);
        this.q = intValue2;
        View viewInflate = FrameLayout.inflate(context, R.layout.__res_0x7f0d07b6, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.a = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e31);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e32);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (intValue2 == 1) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        }
        try {
            intValue = ABManager.getInstance().getIntValue(true, "mall_close_by_step", 31744, 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ab.MallCloseByStepConfig", "getCloseStepEventConfig", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.r = intValue;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a3__res_0x7f0a0b51);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.text_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (CornersButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS27S0200000_14(this, context, 19));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.e.getMeasuredWidth() > this.g) {
            this.g = this.e.getMeasuredWidth();
        }
    }
}
