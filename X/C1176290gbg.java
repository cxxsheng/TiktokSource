package X;

import Y.ACListenerS58S0100000_21;
import Y.AObjectS317S0100000_26;
import Y.AObjectS505S0100000_26;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import androidx.activity.ComponentActivity;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientRefactorAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchHotSpotThreeTabAB;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.PopoverGuideHelper;
import com.ss.android.ugc.aweme.discover.ui.visionsearch.SearchFilterViewHelper;
import com.ss.android.ugc.aweme.helper.ambient.PropertyManager;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.search.utils.SearchTouchDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0gbg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1176290gbg {
    public static final int LJJIIJZLJL = (int) C938603ev.LIZ(12);
    public final FragmentActivity LIZ;
    public final ImageView LIZIZ;
    public final SearchFilterViewHelper LIZJ;
    public final Function1<String, Boolean> LIZLLL;
    public final Function0<Boolean> LJ;
    public final Function0<Integer> LJFF;
    public final ViewGroup LJI;
    public final PopoverGuideHelper LJII;
    public boolean LJIIIIZZ;
    public final int LJIIIZ;
    public final Lazy LJIIJ;
    public float LJIIJJI;
    public float LJIIL;
    public final boolean LJIILIIL;
    public ObjectAnimator LJIILJJIL;
    public ObjectAnimator LJIILL;
    public final Lazy LJIILLIIL;
    public final SearchTouchDelegate LJIIZILJ;
    public boolean LJIJ;
    public long LJIJI;
    public boolean LJIJJ;
    public MutableLiveData<Boolean> LJIJJLI;
    public final MutableLiveData<Boolean> LJIL;
    public final Lazy LJJ;
    public final Lazy LJJI;
    public final Lazy LJJIFFI;
    public final MultiColumnViewModel LJJII;
    public final C1176320gbj LJJIII;
    public boolean LJJIIJ;

    public final ObjectAnimator LIZ() {
        Object value = this.LJIILLIIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ObjectAnimator) value;
    }

    public final ObjectAnimator LIZIZ() {
        Object value = this.LJJIFFI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ObjectAnimator) value;
    }

    public final boolean LIZLLL() {
        if (this.LIZIZ.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final int LIZJ() {
        NextLiveData<Integer> nextLiveData;
        Integer value;
        MultiColumnViewModel multiColumnViewModel = this.LJJII;
        if (multiColumnViewModel != null && (nextLiveData = multiColumnViewModel.b) != null && (value = nextLiveData.getValue()) != null) {
            return value.intValue();
        }
        if (this.LJIILIIL) {
            return 2;
        }
        return 1;
    }

    public final void LJ() {
        FragmentActivity fragmentActivity;
        PropertyManager propertyManager;
        C1176320gbj c1176320gbj = this.LJJIII;
        if (c1176320gbj != null) {
            Context context = c1176320gbj.LIZ.getContext();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (propertyManager = C0ZIJ.LIZIZ(fragmentActivity).a) != null) {
                propertyManager.fl1(c1176320gbj.LJFF);
                propertyManager.fl1(c1176320gbj.LJ);
            }
        }
        LJII();
    }

    public final void LJFF() {
        SearchTouchDelegate searchTouchDelegate = this.LJIIZILJ;
        searchTouchDelegate.getClass();
        SearchTools.LJIIJJI().post(searchTouchDelegate.LJFF);
        SearchTouchDelegate.LIZIZ(this.LJIIZILJ, this.LIZIZ, (int) C938603ev.LIZ(4), (int) C938603ev.LIZ(10), (int) C938603ev.LIZ(4), (int) C938603ev.LIZ(10), this.LJI, null, false, false, 448);
    }

    public final void LJI() {
        this.LJJIIJ = false;
        MutableLiveData<Boolean> mutableLiveData = this.LJIJJLI;
        if (mutableLiveData != null && mutableLiveData.getValue() == null) {
            this.LJJIIJ = true;
        }
        if (this.LJJIIJ) {
            return;
        }
        if (SearchHotSpotThreeTabAB.LIZ()) {
            Context context = this.LIZIZ.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            Integer value = ((C887320Ykh) new ViewModelProvider((ComponentActivity) context).get(C887320Ykh.class)).a.getValue();
            if (value != null && value.intValue() == 1) {
                return;
            }
        }
        final PopoverGuideHelper popoverGuideHelper = this.LJII;
        final int iLIZJ = LIZJ();
        if (popoverGuideHelper.LIZIZ.getVisibility() == 0 && !PopoverGuideHelper.LIZ()) {
            TimonTransmit.android_view_View_postOnAnimation(popoverGuideHelper.LIZIZ, new Runnable() { // from class: X.0gbq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PopoverGuideHelper popoverGuideHelper2 = popoverGuideHelper;
                    Runnable runnable = popoverGuideHelper2.LIZJ;
                    if (runnable != null) {
                        TimonTransmit.android_view_View_removeCallbacks(popoverGuideHelper2.LIZIZ, runnable);
                    }
                    final PopoverGuideHelper popoverGuideHelper3 = popoverGuideHelper;
                    final int i = iLIZJ;
                    Runnable runnable2 = new Runnable() { // from class: X.0gbr
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            HandlerC276560Alv handlerC276560Alv;
                            if (!popoverGuideHelper3.LIZIZ.isShown()) {
                                C1181120gjT.LIZ("PopoverGuideHelper", "anchorView is not show");
                                PopoverGuideHelper popoverGuideHelper4 = popoverGuideHelper3;
                                Runnable runnable3 = popoverGuideHelper4.LIZJ;
                                if (runnable3 != null) {
                                    TimonTransmit.android_view_View_removeCallbacks(popoverGuideHelper4.LIZIZ, runnable3);
                                }
                                PopoverGuideHelper popoverGuideHelper5 = popoverGuideHelper3;
                                RunnableC1176460gbx runnableC1176460gbx = popoverGuideHelper5.LJI;
                                if (runnableC1176460gbx != null && (handlerC276560Alv = popoverGuideHelper5.LJ) != null) {
                                    QmiHandler.removeCallbacks2(handlerC276560Alv, runnableC1176460gbx);
                                    return;
                                }
                                return;
                            }
                            C1181120gjT.LIZ("PopoverGuideHelper", "start call triggerTipsShownStrategy");
                            if (i == 2) {
                                popoverGuideHelper3.LIZJ(true);
                            } else {
                                popoverGuideHelper3.LIZJ(false);
                            }
                        }
                    };
                    popoverGuideHelper3.LIZJ = runnable2;
                    TimonTransmit.android_view_View_postDelayed(popoverGuideHelper3.LIZIZ, runnable2, SearchFilterViewHelper.LJJJJIZL + 300);
                }
            });
        }
    }

    public final void LJIIJ() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        if (!this.LJ.invoke().booleanValue()) {
            ViewGroup.LayoutParams layoutParams = this.LIZIZ.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                int i = marginLayoutParams2.rightMargin;
                int i2 = LJJIIJZLJL;
                if (i != i2) {
                    marginLayoutParams2.rightMargin = i2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZIZ, marginLayoutParams2);
                    return;
                }
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = this.LIZIZ.getLayoutParams();
        if (!(layoutParams2 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) == null || marginLayoutParams.rightMargin == 0) {
            return;
        }
        marginLayoutParams.rightMargin = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZIZ, marginLayoutParams);
    }

    public final void LJII() {
        C1176320gbj c1176320gbj;
        FragmentActivity fragmentActivity;
        PropertyManager propertyManager;
        C1176340gbl c1176340gbl;
        if (C0ZDO.LIZ((Context) this.LJJI.getValue()) && (c1176320gbj = this.LJJIII) != null) {
            int iLIZJ = LIZJ();
            Context context = c1176320gbj.LIZ.getContext();
            Drawable drawable = null;
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && !fragmentActivity.isDestroyed() && (propertyManager = C0ZIJ.LIZIZ(fragmentActivity).a) != null) {
                if (iLIZJ == 2) {
                    C1176330gbk c1176330gbk = c1176320gbj.LJ;
                    if (c1176330gbk != null) {
                        Object obj = c1176330gbk.LJ;
                        if (obj == null) {
                            obj = c1176330gbk.LIZ;
                        }
                        C963420b4L c963420b4L = (C963420b4L) obj;
                        if (c963420b4L != null) {
                            drawable = c963420b4L.LIZ;
                        }
                    }
                    boolean zAreEqual = Intrinsics.areEqual(drawable, c1176320gbj.LIZJ);
                    propertyManager.fl1(c1176320gbj.LJ);
                    propertyManager.Yk1(true, new InterfaceC1177720gdz[]{c1176320gbj.LJFF});
                    if (zAreEqual && (c1176340gbl = c1176320gbj.LJFF) != null) {
                        c1176340gbl.LIZIZ(c1176340gbl.LIZIZ);
                        return;
                    }
                    return;
                }
                C1176340gbl c1176340gbl2 = c1176320gbj.LJFF;
                if (c1176340gbl2 != null) {
                    Object obj2 = c1176340gbl2.LJ;
                    if (obj2 == null) {
                        obj2 = c1176340gbl2.LIZ;
                    }
                    C963420b4L c963420b4L2 = (C963420b4L) obj2;
                    if (c963420b4L2 != null) {
                        drawable = c963420b4L2.LIZ;
                    }
                }
                boolean zAreEqual2 = Intrinsics.areEqual(drawable, c1176320gbj.LIZLLL);
                propertyManager.fl1(c1176320gbj.LJFF);
                propertyManager.Yk1(true, new InterfaceC1177720gdz[]{c1176320gbj.LJ});
                if (!zAreEqual2) {
                    return;
                }
                C1176330gbk c1176330gbk2 = c1176320gbj.LJ;
                if (c1176330gbk2 != null) {
                    c1176330gbk2.LIZIZ(c1176330gbk2.LIZIZ);
                }
                c1176320gbj.LIZ.setImageDrawable(c1176320gbj.LIZJ);
            }
        }
    }

    public final void LJIIIIZZ(boolean z) {
        int i;
        ImageView imageView = this.LIZIZ;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        this.LJIL.setValue(Boolean.valueOf(z));
    }

    public final void LJIIIZ(Integer num) {
        int i;
        ImageView imageView = this.LIZIZ;
        Resources resources = imageView.getResources();
        if (num != null && num.intValue() == 2) {
            if (C860140Xhx.LIZ()) {
                i = R.drawable.__res_0x7f0854d7;
            } else {
                i = R.drawable.__res_0x7f0854d5;
            }
        } else {
            i = R.drawable.__res_0x7f0856c7;
        }
        imageView.setImageDrawable(ResourcesCompat.getDrawable(resources, i, null));
    }

    public C1176290gbg(FragmentActivity activity, ImageView multiColumnIcon, SearchFilterViewHelper searchFilterViewHelper, AObjectS317S0100000_26 shouldShowMultiColumn, AObjectS505S0100000_26 shouldShowFilterView, AObjectS505S0100000_26 filterViewWidth, DmtTabLayout tabLayout, ViewGroup viewGroup) {
        MultiColumnViewModel multiColumnViewModel;
        int i;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(multiColumnIcon, "multiColumnIcon");
        Intrinsics.checkNotNullParameter(shouldShowMultiColumn, "shouldShowMultiColumn");
        Intrinsics.checkNotNullParameter(shouldShowFilterView, "shouldShowFilterView");
        Intrinsics.checkNotNullParameter(filterViewWidth, "filterViewWidth");
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        this.LIZ = activity;
        this.LIZIZ = multiColumnIcon;
        this.LIZJ = searchFilterViewHelper;
        this.LIZLLL = shouldShowMultiColumn;
        this.LJ = shouldShowFilterView;
        this.LJFF = filterViewWidth;
        this.LJI = viewGroup;
        Context context = tabLayout.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        this.LJII = new PopoverGuideHelper((Activity) context, multiColumnIcon);
        this.LJIIIIZZ = true;
        this.LJIIIZ = multiColumnIcon.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070a12);
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(225));
        this.LJIILIIL = MixMultiColumnExperiment.LIZIZ;
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 122));
        this.LJIIZILJ = new SearchTouchDelegate();
        this.LJIL = new MutableLiveData<>();
        this.LJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 124));
        this.LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 125));
        this.LJJIFFI = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 123));
        if (multiColumnIcon.getContext() instanceof FragmentActivity) {
            Context context2 = multiColumnIcon.getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            multiColumnViewModel = (MultiColumnViewModel) ViewModelProviders.of((FragmentActivity) context2).get(MultiColumnViewModel.class);
        } else {
            multiColumnViewModel = null;
        }
        this.LJJII = multiColumnViewModel;
        multiColumnIcon.setVisibility(8);
        LJIIIZ(Integer.valueOf(LIZJ()));
        if (C860140Xhx.LIZ()) {
            i = R.drawable.__res_0x7f0854d7;
        } else {
            i = R.drawable.__res_0x7f0854d5;
        }
        this.LJJIII = new C1176320gbj(multiColumnIcon, i, multiColumnViewModel);
        LJII();
        TimonTransmit.android_view_View_post(multiColumnIcon, new Runnable() { // from class: X.0gbf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1176290gbg c1176290gbg = this.a;
                c1176290gbg.LJIIJJI = c1176290gbg.LIZIZ.getTranslationX();
                C1176290gbg c1176290gbg2 = this.a;
                float f = c1176290gbg2.LJIIJJI;
                float f2 = c1176290gbg2.LJIIIZ + f;
                c1176290gbg2.LJIIL = f2;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c1176290gbg2.LIZIZ, "translationX", f2, f);
                final C1176290gbg c1176290gbg3 = this.a;
                float f3 = SearchFilterViewHelper.LJJJJ;
                objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(f3));
                long j = SearchFilterViewHelper.LJJJJIZL;
                objectAnimatorOfFloat.setDuration(j);
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0gbi
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        if (!c1176290gbg3.LIZLLL() && c1176290gbg3.LIZLLL.invoke(null).booleanValue()) {
                            c1176290gbg3.LIZIZ.setVisibility(0);
                        }
                        c1176290gbg3.LJIL.setValue(Boolean.TRUE);
                        C1176290gbg c1176290gbg4 = c1176290gbg3;
                        if (!c1176290gbg4.LJIJJ && c1176290gbg4.LIZLLL()) {
                            c1176290gbg3.LJI();
                        }
                        c1176290gbg3.LJFF();
                    }
                });
                c1176290gbg2.LJIILL = objectAnimatorOfFloat;
                C1176290gbg c1176290gbg4 = this.a;
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c1176290gbg4.LIZIZ, "translationX", c1176290gbg4.LJIIJJI, c1176290gbg4.LJIIL);
                final C1176290gbg c1176290gbg5 = this.a;
                objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator(f3));
                objectAnimatorOfFloat2.setDuration(j);
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.0gbp
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        c1176290gbg5.LJIL.setValue(Boolean.FALSE);
                        if (c1176290gbg5.LIZLLL()) {
                            c1176290gbg5.LIZIZ.setVisibility(8);
                        }
                    }
                });
                c1176290gbg4.LJIILJJIL = objectAnimatorOfFloat2;
                if (!this.a.LIZLLL.invoke(null).booleanValue()) {
                    C1176290gbg c1176290gbg6 = this.a;
                    c1176290gbg6.LJIIIIZZ = false;
                    if (c1176290gbg6.LIZLLL()) {
                        this.a.LIZIZ.setVisibility(8);
                    }
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(multiColumnIcon, new ACListenerS58S0100000_21(this, 59));
        if (multiColumnIcon.getContext() instanceof FragmentActivity) {
            if (multiColumnViewModel != null) {
                NextLiveData<C883510YeY> nextLiveDataFl1 = multiColumnViewModel.fl1();
                if (nextLiveDataFl1 != null) {
                    Context context3 = multiColumnIcon.getContext();
                    Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    nextLiveDataFl1.observe((androidx.core.app.ComponentActivity) context3, new C1175950gb8(new ALambdaS905S0100000_21(this, 79)));
                }
                NextLiveData<Integer> nextLiveData = multiColumnViewModel.b;
                if (nextLiveData != null) {
                    Context context4 = multiColumnIcon.getContext();
                    Intrinsics.checkNotNull(context4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    nextLiveData.observe((androidx.core.app.ComponentActivity) context4, new C1175950gb8(new ALambdaS910S0100000_26(this, 71)));
                }
            }
            if (SearchAmbientRefactorAB.LIZ()) {
                Context context5 = multiColumnIcon.getContext();
                Intrinsics.checkNotNull(context5, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                MutableLiveData<Boolean> mutableLiveData = ((C1176080gbL) ViewModelProviders.of((FragmentActivity) context5).get(C1176080gbL.class)).d;
                Context context6 = multiColumnIcon.getContext();
                Intrinsics.checkNotNull(context6, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                mutableLiveData.observe((androidx.core.app.ComponentActivity) context6, new C1175950gb8(new ALambdaS910S0100000_26(this, 72)));
            }
        }
    }
}
