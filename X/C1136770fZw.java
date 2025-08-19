package X;

import android.content.Context;
import android.os.Trace;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant.PendantTipsType;
import com.ss.android.ugc.pendant_base.presenter.exp.PendantLayoutClipChildrenOptExp;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0fZw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1136770fZw extends AbstractC1130440fPj implements InterfaceC1132540fT7 {
    public ViewGroup c;
    public View d;
    public TextView e;
    public final RunnableC1138480fch f;

    @Override // X.InterfaceC1132540fT7
    public final void LLLII() {
        this.f.run();
    }

    @Override // X.InterfaceC1132540fT7
    public final void LLJJIJI(float f) {
        TextView textView = this.e;
        if (textView != null) {
            textView.setAlpha(f);
        }
    }

    @Override // X.AbstractC1130440fPj
    public final View LIZLLL(ViewGroup parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.c = parentView;
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.k2b);
        return null;
    }

    public final void LJJIJL(ViewGroup viewGroup) {
        ViewParent parent;
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
            parent = viewGroup.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof ViewGroup) {
            ViewParent parent2 = viewGroup.getParent();
            Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent2).setClipChildren(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1136770fZw(ViewGroup container, C1126410fJE bCtx) {
        super(container, bCtx);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(bCtx, "bCtx");
        this.f = new RunnableC1138480fch(this);
    }

    @Override // X.InterfaceC1132540fT7
    public final void LLIILII(String str, final long j, final PendantTipsType pendantTipsType, int i, final boolean z, InterfaceC1134090fVc interfaceC1134090fVc) {
        final Context context;
        if (str != null && pendantTipsType != null) {
            if (TextUtils.isEmpty(str)) {
                ((C1132530fT6) interfaceC1134090fVc).LIZJ();
                return;
            }
            InterfaceC1136760fZv interfaceC1136760fZv = this.b;
            if (interfaceC1136760fZv != null) {
                context = interfaceC1136760fZv.context();
            } else {
                context = null;
            }
            if (this.c != null && context != null) {
                TextView textView = this.e;
                if (textView != null) {
                    Intrinsics.checkNotNull(textView);
                    if (textView.getParent() != null) {
                        ViewGroup viewGroup = this.c;
                        if (viewGroup != null) {
                            TimonTransmit.android_view_View_removeCallbacks(viewGroup, this.f);
                        }
                        ViewGroup viewGroup2 = this.c;
                        if (viewGroup2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, this.e);
                        }
                        this.e = null;
                    }
                }
                if (this.e == null) {
                    final TextView textView2 = new TextView(context);
                    this.e = textView2;
                    textView2.setText(str);
                    textView2.setLineSpacing(UIUtils.dip2Px(context, 1.0f), 1.0f);
                    textView2.setGravity(19);
                    if (pendantTipsType != PendantTipsType.PERMANENT) {
                        textView2.setTextSize(1, 11.0f);
                        textView2.setPadding((int) UIUtils.dip2Px(context, 6.0f), 0, (int) UIUtils.dip2Px(context, 6.0f), 0);
                        textView2.setBackgroundResource(i);
                    } else {
                        textView2.setTextSize(1, 11.0f);
                        textView2.setPadding((int) UIUtils.dip2Px(context, 6.0f), (int) UIUtils.dip2Px(context, 2.0f), (int) UIUtils.dip2Px(context, 6.0f), (int) UIUtils.dip2Px(context, 2.0f));
                        textView2.setBackgroundResource(R.drawable.__res_0x7f084e36);
                    }
                    textView2.setTextColor(-1);
                    textView2.measure(View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE));
                    ViewGroup viewGroup3 = this.c;
                    if (viewGroup3 != null) {
                        viewGroup3.addView(this.e, -2, -2);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(textView2.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0fcE
                        @Override // android.view.ViewTreeObserver.OnPreDrawListener
                        public final boolean onPreDraw() {
                            InterfaceC1132550fT8 interfaceC1132550fT8;
                            View view;
                            C1136770fZw c1136770fZw = this.a;
                            c1136770fZw.LJJIJL(c1136770fZw.c);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(textView2.getViewTreeObserver(), this);
                            ViewGroup.LayoutParams layoutParams = textView2.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            marginLayoutParams.topMargin = (-textView2.getMeasuredHeight()) + ((int) UIUtils.dip2Px(context, 8.0f));
                            InterfaceC1136760fZv interfaceC1136760fZv2 = this.a.b;
                            if (interfaceC1136760fZv2 != null && (interfaceC1132550fT8 = (InterfaceC1132550fT8) interfaceC1136760fZv2.query(InterfaceC1132550fT8.class)) != null && interfaceC1132550fT8.getRealStayOnRight()) {
                                float fDip2Px = UIUtils.dip2Px(context, C1129950fOw.LIZ() - 12);
                                if (C1132470fT0.LIZ == 3 && (view = this.a.d) != null) {
                                    fDip2Px = view.getWidth();
                                }
                                marginLayoutParams.leftMargin = (int) ((fDip2Px - textView2.getMeasuredWidth()) - 8);
                            } else {
                                marginLayoutParams.leftMargin = Math.max((int) ((UIUtils.dip2Px(context, C1129950fOw.LIZ()) - textView2.getMeasuredWidth()) / 2), (int) UIUtils.dip2Px(context, 12.0f));
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, marginLayoutParams);
                            String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC1138190fcE.class.getName());
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("predraw false ");
                            sb.append(strCheckClassName);
                            Trace.beginSection(StringBuilderCache.release(sb));
                            OnPreDrawLancet.cancelCount++;
                            C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("predraw false ");
                            sb2.append(strCheckClassName);
                            ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
                            if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                                OnPreDrawLancet.cancelCount = 0;
                                int i2 = OnPreDrawLancet.reportCount;
                                OnPreDrawLancet.reportCount = i2 + 1;
                                if (i2 % ReportExperiment.MASK_REPORT == 0) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("OnPreDrawLancet ");
                                    sb3.append(strCheckClassName);
                                    Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                                    FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                                }
                            }
                            Trace.endSection();
                            return false;
                        }
                    });
                }
                final TextView textView3 = this.e;
                if (textView3 == null) {
                    return;
                }
                textView3.setText(str);
                UIUtils.setViewVisibility(this.e, 4);
                final C1132530fT6 c1132530fT6 = (C1132530fT6) interfaceC1134090fVc;
                TimonTransmit.android_view_View_post(textView3, new Runnable() { // from class: X.0fci
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (z) {
                            final float fMin = Math.min(textView3.getMeasuredWidth(), UIUtils.dip2Px(context, 172.0f)) / 2.0f;
                            final float measuredHeight = textView3.getMeasuredHeight();
                            ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.08f, 0.0f, 1.08f, fMin, measuredHeight);
                            scaleAnimation.setDuration(300L);
                            scaleAnimation.setFillAfter(true);
                            scaleAnimation.setInterpolator(new C1138540fcn());
                            ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.08f, 1.0f, 1.08f, 1.0f, fMin, measuredHeight);
                            scaleAnimation2.setDuration(150L);
                            scaleAnimation2.setFillAfter(true);
                            scaleAnimation2.setStartOffset(300L);
                            scaleAnimation2.setInterpolator(new C1138540fcn());
                            AnimationSet animationSet = new AnimationSet(false);
                            animationSet.addAnimation(scaleAnimation);
                            animationSet.addAnimation(scaleAnimation2);
                            animationSet.setFillAfter(true);
                            final C1136770fZw c1136770fZw = this;
                            final PendantTipsType pendantTipsType2 = pendantTipsType;
                            final InterfaceC1134090fVc interfaceC1134090fVc2 = c1132530fT6;
                            final long j2 = j;
                            animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: X.0fZx
                                @Override // android.view.animation.Animation.AnimationListener
                                public final void onAnimationRepeat(Animation animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.view.animation.Animation.AnimationListener
                                public final void onAnimationEnd(Animation animation) {
                                    ViewGroup viewGroup4;
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    C1136770fZw c1136770fZw2 = c1136770fZw;
                                    RunnableC1138480fch runnableC1138480fch = c1136770fZw2.f;
                                    float f = fMin;
                                    float f2 = measuredHeight;
                                    runnableC1138480fch.a = f;
                                    runnableC1138480fch.b = f2;
                                    runnableC1138480fch.c = interfaceC1134090fVc2;
                                    if (pendantTipsType2 != PendantTipsType.PERMANENT && (viewGroup4 = c1136770fZw2.c) != null) {
                                        TimonTransmit.android_view_View_postDelayed(viewGroup4, runnableC1138480fch, j2);
                                    }
                                }

                                @Override // android.view.animation.Animation.AnimationListener
                                public final void onAnimationStart(Animation animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    if (PendantLayoutClipChildrenOptExp.LIZ()) {
                                        C1136770fZw c1136770fZw2 = c1136770fZw;
                                        c1136770fZw2.LJJIJL(c1136770fZw2.c);
                                    }
                                    UIUtils.setViewVisibility(c1136770fZw.e, 0);
                                    if (pendantTipsType2 != PendantTipsType.PERMANENT) {
                                        C1126910fK2.LIZ = false;
                                    }
                                }
                            });
                            InterfaceC1134090fVc interfaceC1134090fVc3 = c1132530fT6;
                            if (interfaceC1134090fVc3 != null) {
                                interfaceC1134090fVc3.LIZ();
                            }
                            textView3.startAnimation(animationSet);
                            return;
                        }
                        UIUtils.setViewVisibility(this.e, 0);
                    }
                });
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showTips failed, parentView=");
            sb.append(this.c);
            sb.append(", context=");
            sb.append(context);
            C779860Ubl.LIZJ("BubbleBlock", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("showTips failed, text=");
        sb2.append(str);
        sb2.append(", type=");
        sb2.append(pendantTipsType);
        C779860Ubl.LIZLLL("BubbleBlock", StringBuilderCache.release(sb2));
    }
}
