package com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView;

import X.C05F3;
import X.C0AT0;
import X.C0C2Z;
import X.C0Q6W;
import X.C0XNL;
import X.C1621630sBy;
import X.C1643106Os;
import X.C309430Bxq;
import X.C652210PbM;
import X.C665240PwN;
import X.C665250PwO;
import X.C666980PzB;
import X.InterfaceC311380C2j;
import X.InterfaceC665050Pw4;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextSwitcher;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractTask;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.LinkMicQuickInteractView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes8.dex */
public final class LinkMicQuickInteractView extends FrameLayout {
    public final ViewGroup a;
    public final ViewGroup b;
    public final View c;
    public final ImageView d;
    public final View e;
    public final HSImageView f;
    public final ViewGroup g;
    public final TextView h;
    public final TextView i;
    public final FrameLayout j;
    public final TextView k;
    public ProgressImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final TextSwitcher f5966m;
    public final C665240PwN n;
    public int o;
    public String p;
    public int q;
    public String r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public String f5967t;
    public long u;
    public boolean v;
    public boolean w;
    public String x;
    public Function0<Unit> y;
    public Function0<Unit> z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkMicQuickInteractView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final View getAnimationBg() {
        return this.e;
    }

    public final C665240PwN getAnimationHelper() {
        return this.n;
    }

    public final ViewGroup getExtraContainer() {
        return this.a;
    }

    public final HSImageView getIcon() {
        return this.f;
    }

    public final ViewGroup getIconParent() {
        return this.g;
    }

    public final ViewGroup getMainContainer() {
        return this.b;
    }

    public final TextView getScoreView() {
        return this.k;
    }

    public final ProgressImageView getStarWishProgressView() {
        return this.l;
    }

    public final ImageView getStaticBg() {
        return this.d;
    }

    public final FrameLayout getSwitchContainer() {
        return this.j;
    }

    public final TextView getThankView() {
        return this.i;
    }

    public final boolean getDisableBgAnim() {
        return this.n.LJIILIIL;
    }

    public final int getState() {
        return this.n.LJIIJ;
    }

    public static boolean LIZLLL() {
        int iLJ = C309430Bxq.LJ();
        if (iLJ != 8 && iLJ != 12) {
            return false;
        }
        return true;
    }

    public final void setStarWishProgressView(ProgressImageView progressImageView) {
        this.l = progressImageView;
    }

    public final void setAnimationBackground(int i) {
        this.e.setBackgroundResource(i);
    }

    public final void setDisableBgAnim(boolean z) {
        this.n.LJIILIIL = z;
    }

    public final void setGiftFlashBackground(int i) {
        this.c.setBackgroundResource(i);
    }

    public final void setState(int i) {
        this.n.LJIIJ = i;
    }

    public final void setBackground(int i) {
        if (this.q == 2) {
            return;
        }
        this.d.setBackgroundResource(i);
        this.o = i;
    }

    private final void setContentDescription(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getContext().getString(R.string.__res_0x7f118ea8));
        sb.append(str);
        LiveAccessibilityHelper.LIZ(this, StringBuilderCache.release(sb));
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i == 0) {
            Log.getStackTraceString(new Exception("LinkMicQuickInteractView#Visible"));
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LinkMicQuickInteractView#setVisibility: ");
            sb.append(i);
            StringBuilderCache.release(sb);
        }
        super.setVisibility(i);
    }

    public final void LJFF(ConstraintLayout constraintLayout) {
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(constraintLayout);
        constraintSet.connect(getId(), 6, 0, 6);
        constraintSet.applyTo(constraintLayout);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        }
    }

    public final void LJI(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                gradientDrawable.setCornerRadius(UtilityKotlinExtentionsKt.LJIIJ(30));
                this.d.setBackground(gradientDrawable);
                return;
            }
            setBackground(this.o);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.vid5.qui.int20.lin4", "udybacol", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LinkMicQuickInteractView", "updateDynamicBackgroundColor error!", e);
        }
    }

    public final void LJII(String str) {
        if (!TextUtils.isEmpty(str)) {
            Integer numLJI = C309430Bxq.LJI();
            if (numLJI != null && numLJI.intValue() == 24) {
                LiveImageUtils.LJIIL(this.f, IImageModel.CC.genBy(str), C1621630sBy.LIZJ(20.0f), C1621630sBy.LIZJ(20.0f));
                return;
            } else {
                LiveImageUtils.LJIILL(this.f, IImageModel.CC.genBy(str), ImageView.ScaleType.FIT_CENTER);
                return;
            }
        }
        C666980PzB.LIZ(this.f);
    }

    public final void LJIIIIZZ(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                TextView textView = this.i;
                if (textView != null) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                }
                TextView textView2 = this.k;
                if (textView2 != null) {
                    textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                    return;
                }
                return;
            }
            setTextColor(this.p);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.vid5.qui.int20.lin4", "udytecol", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LinkMicQuickInteractView", "updateDynamicTextColor error!", e);
        }
    }

    public final void LJIIIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateNormalScore ");
        sb.append(str);
        C0AT0.LIZ("LinkMicQuickInteractView", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0 && !TextUtils.equals(this.x, str)) {
            LJ(str);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.vid5.qui.int20.lin4", "com_bytedance_android_live_liveinteract_videotalk_quickinteract_interactView_LinkMicQuickInteractView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAnimationBackground(String str) {
        try {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            gradientDrawable.setCornerRadius(UtilityKotlinExtentionsKt.LJIIJ(30));
            this.e.setBackground(gradientDrawable);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.vid5.qui.int20.lin4", "seaniba", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LinkMicQuickInteractView", "setAnimationBackground error!", e);
        }
    }

    public final void setTextColor(String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        try {
            TextView textView = this.i;
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(color));
            }
            TextView textView2 = this.k;
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(color));
            }
            this.p = color;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.vid5.qui.int20.lin4", "setecol", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LinkMicQuickInteractView", "setTextColor error!", e);
        }
    }

    public final void LJ(String str) {
        LIZ(this, false, false, 3);
        this.x = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doUpdateNormalScore ");
        sb.append(str);
        C0AT0.LIZ("LinkMicQuickInteractView", StringBuilderCache.release(sb));
        LJIIJ(true);
        if (((Boolean) C0Q6W.Z.getValue(null, C0Q6W.LIZ[283])).booleanValue()) {
            C665240PwN c665240PwN = this.n;
            if (c665240PwN.LJIIJ == 0) {
                c665240PwN.LJII(str, new ALambdaS899S0100000_15(this, 283));
            }
        } else {
            this.n.LJII(str, AFLambdaS369S0000000_15.get$arr$(80));
        }
        setContentDescription(str);
    }

    public final void LIZJ(QuickInteractTask task) throws NumberFormatException {
        String str;
        Intrinsics.checkNotNullParameter(task, "task");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("consumeInteractTask ");
        sb.append(task.LIZIZ);
        C0AT0.LIZ("LinkMicQuickInteractView", StringBuilderCache.release(sb));
        boolean z = false;
        if (task.LJIIIIZZ) {
            LIZ(this, false, false, 3);
            C665240PwN c665240PwN = this.n;
            c665240PwN.getClass();
            QuickInteractTask quickInteractTask = c665240PwN.LJIIJJI;
            if (quickInteractTask != null) {
                str = quickInteractTask.LIZLLL;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, task.LIZLLL)) {
                c665240PwN.LIZIZ();
                return;
            }
            return;
        }
        String str2 = task.LIZIZ;
        if (str2 != null && str2.length() != 0 && !TextUtils.equals(this.x, task.LIZIZ)) {
            this.x = task.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("consumeInteractTask update score currentScore : ");
            sb2.append(this.x);
            C0AT0.LIZ("LinkMicQuickInteractView", StringBuilderCache.release(sb2));
            if (task.LIZLLL.length() > 0) {
                z = true;
            }
            LJIIJ(z);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            this.n.LIZ(task, new ALambdaS540S0200000_15(objectRef, (Ref.ObjectRef<Disposable>) this, (LinkMicQuickInteractView) 28), new ALambdaS540S0200000_15(this, (LinkMicQuickInteractView) objectRef, (Ref.ObjectRef<Disposable>) 29), new ALambdaS846S0100000_15(this, 186), new ALambdaS846S0100000_15(this, 187));
            return;
        }
        InterfaceC311380C2j.LJJJJJL.getClass();
        InterfaceC311380C2j interfaceC311380C2jLIZ = C0C2Z.LIZ();
        if (interfaceC311380C2jLIZ != null) {
            interfaceC311380C2jLIZ.w0(task);
        }
    }

    public final void LJIIJ(boolean z) throws NumberFormatException {
        char[] charArray;
        if (this.q != 2) {
            return;
        }
        long j = 0;
        if (this.s == 0) {
            return;
        }
        String str = this.x;
        if (str != null) {
            charArray = str.toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        } else {
            charArray = null;
        }
        if (charArray != null) {
            StringBuilder sb = new StringBuilder();
            for (char c : charArray) {
                if (c == 19975 || ('0' <= c && c < ':')) {
                    sb.append(c);
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) string, (char) 19975, false, 2, (Object) null)) {
                j = (long) (Float.parseFloat(StringsKt__StringsJVMKt.replace$default(string, (char) 19975, '0', false, 4, (Object) null)) * 1000);
            } else {
                j = Long.parseLong(string);
            }
        }
        this.u = j;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("curPlayerUid：");
        sb2.append(this.r);
        sb2.append("--this:");
        sb2.append(hashCode());
        sb2.append("--updateStarProgress ");
        sb2.append(this.u);
        sb2.append(" / ");
        sb2.append(this.s);
        sb2.append("--updateWithAnim:");
        sb2.append(z);
        C0AT0.LIZ("LinkMicQuickInteractView", StringBuilderCache.release(sb2));
        if (this.s > this.u) {
            ProgressImageView progressImageView = this.l;
            if (progressImageView != null) {
                progressImageView.setVisibility(0);
            }
            ProgressImageView progressImageView2 = this.l;
            if (progressImageView2 != null) {
                progressImageView2.LIZIZ(this.f5967t, this.u / this.s, z);
                return;
            }
            return;
        }
        ProgressImageView progressImageView3 = this.l;
        if (progressImageView3 == null) {
            return;
        }
        progressImageView3.LIZIZ(this.f5967t, 1.0f, z);
    }

    public final void LIZIZ(String score, String playerId) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(score, "score");
        Intrinsics.checkNotNullParameter(playerId, "playerId");
        this.r = playerId;
        this.x = score;
        LIZ(this, Intrinsics.areEqual(score, "0"), false, 2);
        LJIIJ(false);
        C665240PwN c665240PwN = this.n;
        c665240PwN.getClass();
        c665240PwN.LJI();
        C665250PwO c665250PwO = c665240PwN.LJI;
        c665250PwO.getClass();
        c665250PwO.LIZ.setCurrentText(score);
        c665250PwO.LIZLLL = score;
    }

    public final void LJIIJJI(int i, String str) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateStyleType ");
        sb.append(i);
        C0AT0.LIZ("LinkMicQuickInteractView", StringBuilderCache.release(sb));
        int i2 = this.q;
        if (i2 == 4) {
            return;
        }
        if (i2 != 2 && i == i2) {
            this.v = getDisableBgAnim();
            setDisableBgAnim(true);
        }
        int i3 = this.q;
        if (i3 == 2 && i != i3) {
            setDisableBgAnim(this.v);
        }
        this.q = i;
        LIZ(this, false, false, 3);
        ViewGroup.LayoutParams layoutParams5 = null;
        float f = 3.0f;
        if (i != 0) {
            float f2 = 5.0f;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            this.a.setVisibility(0);
                            if (this.g.getVisibility() == 8) {
                                this.g.setVisibility(0);
                            }
                            LayoutParamExtensionsKt.LJIIL(this.g, C1621630sBy.LIZJ(0.0f));
                            this.b.setPadding(C1621630sBy.LIZJ(3.0f), 0, 0, 0);
                            this.a.setPadding(0, 0, C1621630sBy.LIZJ(3.0f), 0);
                            this.f.setScaleX(0.8f);
                            this.f.setScaleY(0.8f);
                            FrameLayout frameLayout = this.j;
                            if (frameLayout != null) {
                                layoutParams5 = frameLayout.getLayoutParams();
                            }
                            if ((layoutParams5 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams5) != null) {
                                marginLayoutParams4.rightMargin = 0;
                            }
                            this.b.setMinimumWidth(0);
                            return;
                        }
                        return;
                    }
                    setDisableBgAnim(false);
                    this.g.setVisibility(8);
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("starWishStyleType ");
                sb2.append(this.s);
                sb2.append("  curScore：");
                sb2.append(this.u);
                C0AT0.LIZ("LinkMicQuickInteractView", StringBuilderCache.release(sb2));
                setDisableBgAnim(true);
                if (str != null && str.length() != 0) {
                    this.f.setScaleX(2.0f);
                    this.f.setScaleY(2.0f);
                    LayoutParamExtensionsKt.LJIIL(this, C1621630sBy.LIZJ(5.0f));
                } else {
                    this.f.setScaleX(1.0f);
                    this.f.setScaleY(1.0f);
                    if (C309430Bxq.LJIL()) {
                        f = 0.0f;
                    }
                    LayoutParamExtensionsKt.LJIIL(this, C1621630sBy.LIZJ(f));
                }
                if (LIZLLL() && (str == null || str.length() == 0)) {
                    FrameLayout frameLayout2 = this.j;
                    if (frameLayout2 != null) {
                        layoutParams4 = frameLayout2.getLayoutParams();
                    } else {
                        layoutParams4 = null;
                    }
                    Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams4;
                    layoutParams6.rightToRight = -1;
                    layoutParams6.endToEnd = -1;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.j, layoutParams6);
                } else {
                    FrameLayout frameLayout3 = this.j;
                    if (frameLayout3 != null) {
                        layoutParams3 = frameLayout3.getLayoutParams();
                    } else {
                        layoutParams3 = null;
                    }
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ConstraintLayout.LayoutParams layoutParams7 = (ConstraintLayout.LayoutParams) layoutParams3;
                    layoutParams7.rightToRight = R.id.l3m;
                    layoutParams7.endToEnd = R.id.l3m;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.j, layoutParams7);
                }
                ViewGroup.LayoutParams layoutParams8 = this.f.getLayoutParams();
                LayoutParamExtensionsKt.LJIIL(this.f, C1621630sBy.LIZJ(0.0f));
                LayoutParamExtensionsKt.LJIILIIL(this.f, C1621630sBy.LIZJ(5.0f));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, layoutParams8);
                if (this.s > 0) {
                    ProgressImageView progressImageView = this.l;
                    if (progressImageView != null) {
                        progressImageView.setVisibility(0);
                    }
                } else {
                    ProgressImageView progressImageView2 = this.l;
                    if (progressImageView2 != null) {
                        progressImageView2.setVisibility(8);
                    }
                }
                this.g.setVisibility(0);
                FrameLayout frameLayout4 = this.j;
                if (frameLayout4 != null) {
                    layoutParams5 = frameLayout4.getLayoutParams();
                }
                if (!(layoutParams5 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams5) == null) {
                    return;
                }
                marginLayoutParams3.leftMargin = 0;
                return;
            }
            setDisableBgAnim(false);
            ViewGroup.LayoutParams layoutParams9 = this.f.getLayoutParams();
            this.f.setScaleX(1.83f);
            this.f.setScaleY(1.83f);
            LayoutParamExtensionsKt.LJIIL(this.f, -C1621630sBy.LIZJ(5.0f));
            LayoutParamExtensionsKt.LJIILIIL(this.f, C1621630sBy.LIZJ(5.0f));
            if (!C309430Bxq.LJIL()) {
                f2 = 8.0f;
            }
            LayoutParamExtensionsKt.LJIIL(this, C1621630sBy.LIZJ(f2));
            if (LIZLLL()) {
                FrameLayout frameLayout5 = this.j;
                if (frameLayout5 != null) {
                    layoutParams2 = frameLayout5.getLayoutParams();
                } else {
                    layoutParams2 = null;
                }
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams10 = (ConstraintLayout.LayoutParams) layoutParams2;
                layoutParams10.rightToRight = R.id.l3m;
                layoutParams10.endToEnd = R.id.l3m;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.j, layoutParams10);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, layoutParams9);
            this.g.setVisibility(0);
            FrameLayout frameLayout6 = this.j;
            if (frameLayout6 != null) {
                layoutParams5 = frameLayout6.getLayoutParams();
            }
            if (!(layoutParams5 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams5) == null) {
                return;
            }
            marginLayoutParams2.leftMargin = 0;
            return;
        }
        setDisableBgAnim(false);
        ViewGroup.LayoutParams layoutParams11 = this.f.getLayoutParams();
        this.f.setScaleX(1.0f);
        this.f.setScaleY(1.0f);
        LayoutParamExtensionsKt.LJIIL(this.f, C1621630sBy.LIZJ(0.0f));
        LayoutParamExtensionsKt.LJIILIIL(this.f, C1621630sBy.LIZJ(0.0f));
        if (C309430Bxq.LJIL()) {
            f = 0.0f;
        }
        LayoutParamExtensionsKt.LJIIL(this, C1621630sBy.LIZJ(f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, layoutParams11);
        if (LIZLLL()) {
            FrameLayout frameLayout7 = this.j;
            if (frameLayout7 != null) {
                layoutParams = frameLayout7.getLayoutParams();
            } else {
                layoutParams = null;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams12 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams12.rightToRight = R.id.l3m;
            layoutParams12.endToEnd = R.id.l3m;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.j, layoutParams12);
        }
        ProgressImageView progressImageView3 = this.l;
        if (progressImageView3 != null) {
            progressImageView3.c = 0.0f;
            progressImageView3.a = 0.0f;
            progressImageView3.invalidate();
        }
        ProgressImageView progressImageView4 = this.l;
        if (progressImageView4 != null) {
            progressImageView4.setVisibility(8);
        }
        this.f5967t = null;
        this.g.setVisibility(0);
        FrameLayout frameLayout8 = this.j;
        if (frameLayout8 != null) {
            layoutParams5 = frameLayout8.getLayoutParams();
        }
        if (!(layoutParams5 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams5) == null) {
            return;
        }
        marginLayoutParams.leftMargin = 0;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LinkMicQuickInteractView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3ef9, this, true);
        setClipChildren(false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.h48);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qd8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.i_e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l3m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l08);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l12);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        HSImageView hSImageView = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.f = hSImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l14);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.g = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l1c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l1s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.h = textView;
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0fn_res_0x7f0aac47);
        this.j = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l3t);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sk__res_0x7f0a7ac5);
        this.l = (ProgressImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yx6);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wxx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.f5966m = (TextSwitcher) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        this.n = new C665240PwN(this, new InterfaceC665050Pw4() { // from class: X.0Pwe
            @Override // X.InterfaceC665050Pw4
            public final void LIZ(String score) {
                Intrinsics.checkNotNullParameter(score, "score");
                LinkMicQuickInteractView linkMicQuickInteractView = this.LIZ;
                if (!TextUtils.equals(score, linkMicQuickInteractView.x)) {
                    linkMicQuickInteractView.LJ(linkMicQuickInteractView.x);
                }
            }
        });
        this.o = R.drawable.__res_0x7f087077;
        this.p = "#FFFFFF";
        this.r = "";
        this.s = 1000L;
        this.x = "0";
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 281)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 282)));
        hSImageView.getHierarchy().setPlaceholderImage((Drawable) null);
        C666980PzB.LIZ(hSImageView);
        setContentDescription(this.x);
    }

    public static void LIZ(final LinkMicQuickInteractView linkMicQuickInteractView, boolean z, final boolean z2, int i) {
        final ConstraintLayout constraintLayout;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if (linkMicQuickInteractView.q == 4) {
            ViewGroup viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(linkMicQuickInteractView);
            if ((viewGroupLJIILLIIL instanceof ConstraintLayout) && (constraintLayout = (ConstraintLayout) viewGroupLJIILLIIL) != null) {
                if (z) {
                    linkMicQuickInteractView.LJFF(constraintLayout);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(linkMicQuickInteractView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0BU4
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            int measuredWidth;
                            int measuredWidth2;
                            int width = constraintLayout.getWidth();
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linkMicQuickInteractView, R.id.qd8);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linkMicQuickInteractView, R.id.h48);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.measure(0, 0);
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.measure(0, 0);
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredWidth();
                            } else {
                                measuredWidth = 0;
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getVisibility() == 0 && !z2) {
                                measuredWidth2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getMeasuredWidth();
                            } else {
                                measuredWidth2 = 0;
                            }
                            int i2 = measuredWidth + measuredWidth2;
                            ConstraintSet constraintSet = new ConstraintSet();
                            constraintSet.clone(constraintLayout);
                            if (i2 > width) {
                                constraintSet.clear(linkMicQuickInteractView.getId(), 6);
                                constraintSet.connect(linkMicQuickInteractView.getId(), 7, 0, 7);
                                constraintSet.applyTo(constraintLayout);
                                ViewGroup.LayoutParams layoutParams = linkMicQuickInteractView.getLayoutParams();
                                if (layoutParams != null) {
                                    LinkMicQuickInteractView linkMicQuickInteractView2 = linkMicQuickInteractView;
                                    layoutParams.width = i2;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linkMicQuickInteractView2, layoutParams);
                                }
                            } else if (i2 < width) {
                                linkMicQuickInteractView.LJFF(constraintLayout);
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(linkMicQuickInteractView.getViewTreeObserver(), this);
                        }
                    });
                }
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.w) {
            int iLIZ = C652210PbM.LIZ(((Number) C0Q6W.b0.getValue(null, C0Q6W.LIZ[285])).intValue());
            if (iLIZ > 0) {
                C1643106Os.LIZ(this, new int[]{iLIZ, iLIZ, iLIZ, iLIZ});
            }
            this.w = true;
        }
    }
}
