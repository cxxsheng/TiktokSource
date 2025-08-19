package X;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.interpolator.SpringInterpolator;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0cSo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1017030cSo implements InterfaceC862190XlG {
    public final Fragment LIZ;
    public FrameLayout LIZIZ;
    public View LIZJ;
    public BulletContainerView LIZLLL;
    public PopupWindow LJ;
    public AnimatorSet LJFF;
    public AnimatorSet LJI;
    public boolean LJII;
    public final C1017060cSr LJIIIIZZ;

    public final void LIZIZ() {
        RecyclerView recyclerView;
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ec_search_ai_panel_intercept", 31744, 1) != 1) {
            z = false;
        }
        if (z) {
            View view = this.LIZJ;
            if ((view instanceof RecyclerView) && (recyclerView = (RecyclerView) view) != null) {
                recyclerView.removeOnItemTouchListener(this.LJIIIIZZ);
            }
        }
        AnimatorSet animatorSet = this.LJFF;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = this.LJFF;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.LJFF = null;
        AnimatorSet animatorSet3 = this.LJI;
        if (animatorSet3 != null) {
            animatorSet3.removeAllListeners();
        }
        AnimatorSet animatorSet4 = this.LJI;
        if (animatorSet4 != null) {
            animatorSet4.cancel();
        }
        this.LJI = null;
        BulletContainerView bulletContainerView = this.LIZLLL;
        if (bulletContainerView != null) {
            bulletContainerView.release();
        }
        this.LIZLLL = null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0cSr] */
    public C1017030cSo(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
        this.LJIIIIZZ = new RecyclerView.OnItemTouchListener() { // from class: X.0cSr
            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public void onRequestDisallowInterceptTouchEvent(boolean z) {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public void onTouchEvent(RecyclerView rv, MotionEvent e) {
                Intrinsics.checkNotNullParameter(rv, "rv");
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent event) {
                Intrinsics.checkNotNullParameter(rv, "rv");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.getActionMasked() == 1) {
                    return true;
                }
                return false;
            }
        };
    }

    @Override // X.InterfaceC862190XlG
    public final void LIZ(boolean z) {
        PopupWindow popupWindow;
        Object objCreateFailure = null;
        if (z && (popupWindow = this.LJ) != null && popupWindow.isShowing()) {
            try {
                LIZLLL(this.LJ, this.LIZIZ);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.aisummary.AiSummaryPanel", "destroyPanel", "java/lang/Exception", ProfileManager.VERSION);
                LIZIZ();
                try {
                    PopupWindow popupWindow2 = this.LJ;
                    if (popupWindow2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow2);
                        objCreateFailure = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.aisummary.AiSummaryPanel", "destroyPanel", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1865boximpl(objCreateFailure);
                return;
            }
        }
        LIZIZ();
        try {
            PopupWindow popupWindow3 = this.LJ;
            if (popupWindow3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow3);
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.com.aisummary.AiSummaryPanel", "destroyPanel", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1865boximpl(objCreateFailure);
    }

    public final void LIZLLL(final PopupWindow popupWindow, View view) {
        if (popupWindow == null || view == null || this.LJII) {
            return;
        }
        this.LJII = true;
        this.LJI = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.8f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC827910WTa(0.33d, 0.0d, 0.25d));
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 387));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setDuration(200L);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1(view, 386));
        AnimatorSet animatorSet = this.LJI;
        if (animatorSet != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03rr
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LJII = false;
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.aisummary.AiSummaryPanel$startExitAnimation$1", "onAnimationEnd", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            });
        }
        AnimatorSet animatorSet2 = this.LJI;
        if (animatorSet2 != null) {
            animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        }
        AnimatorSet animatorSet3 = this.LJI;
        if (animatorSet3 != null) {
            animatorSet3.start();
        }
    }

    public final void LIZJ(final RecyclerView recyclerView, final C1013530cNA c1013530cNA, final int i, final int i2, final int i3, String schema, String rawData, Map map) {
        FragmentActivity activity;
        final boolean z;
        int i4;
        int i5;
        int iLIZ;
        int iRoundToInt;
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        if (recyclerView != null && (activity = this.LIZ.getActivity()) != null && !this.LIZ.isDetached() && recyclerView.getWindowToken() != null) {
            this.LIZJ = recyclerView;
            PopupWindow popupWindow = this.LJ;
            if (popupWindow != null && popupWindow.isShowing()) {
                Unit unit = null;
                if (1 != 0) {
                    try {
                        PopupWindow popupWindow2 = this.LJ;
                        if (popupWindow2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow2);
                            unit = Unit.INSTANCE;
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.aisummary.AiSummaryPanel", "span", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
            if (this.LIZIZ == null) {
                FrameLayout frameLayout2 = new FrameLayout(activity);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, new ViewGroup.LayoutParams(-1, -2));
                this.LIZIZ = frameLayout2;
            }
            final FrameLayout frameLayout3 = this.LIZIZ;
            if (frameLayout3 == null) {
                return;
            }
            if (ScreenUtils.getScreenHeight(activity) - c1013530cNA.LIZ() <= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 300, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                z = true;
            } else {
                z = false;
            }
            if (this.LJ == null) {
                final PopupWindow popupWindow3 = new PopupWindow(this.LIZIZ, -1, -2);
                popupWindow3.setOutsideTouchable(true);
                popupWindow3.setBackgroundDrawable(new ColorDrawable(0));
                popupWindow3.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0cSt
                    @Override // android.widget.PopupWindow.OnDismissListener
                    public final void onDismiss() {
                        this.a.LIZIZ();
                    }
                });
                popupWindow3.setTouchable(true);
                popupWindow3.setTouchInterceptor(new View.OnTouchListener() { // from class: X.0cSq
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        if (motionEvent.getAction() == 4) {
                            this.a.LIZLLL(popupWindow3, frameLayout3);
                            return true;
                        }
                        return false;
                    }
                });
                this.LJ = popupWindow3;
            }
            ViewTreeObserver viewTreeObserver = frameLayout3.getViewTreeObserver();
            if (viewTreeObserver != null) {
                i4 = -1;
                i5 = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener(recyclerView, this, frameLayout3, z, c1013530cNA, i, i2, i3) { // from class: X.0cNB
                    public final /* synthetic */ View a;
                    public final /* synthetic */ C1017030cSo b;
                    public final /* synthetic */ FrameLayout c;
                    public final /* synthetic */ boolean d;
                    public final /* synthetic */ C1013530cNA e;
                    public final /* synthetic */ int f;
                    public final /* synthetic */ int g;

                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public final boolean onPreDraw() {
                        float fRoundToInt;
                        final C1017030cSo c1017030cSo = this.b;
                        final FrameLayout frameLayout4 = this.c;
                        boolean z2 = this.d;
                        C1013530cNA c1013530cNA2 = this.e;
                        int i6 = this.f;
                        int i7 = this.g;
                        if (c1013530cNA2 == null) {
                            c1017030cSo.getClass();
                        } else if (!c1017030cSo.LIZ.isDetached()) {
                            frameLayout4.setScaleX(0.0f);
                            frameLayout4.setScaleY(0.0f);
                            frameLayout4.setPivotX(c1013530cNA2.LIZIZ() + (c1013530cNA2.LIZLLL() * 0.5f));
                            if (z2) {
                                fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            } else {
                                fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + 0.0f;
                            }
                            frameLayout4.setPivotY(fRoundToInt);
                            TimonTransmit.android_view_View_post(frameLayout4, new Runnable() { // from class: X.03ib
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (c1017030cSo.LIZ.isDetached()) {
                                        return;
                                    }
                                    c1017030cSo.LJFF = new AnimatorSet();
                                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    View view = frameLayout4;
                                    valueAnimatorOfFloat.setDuration(680L);
                                    valueAnimatorOfFloat.setInterpolator(new SpringInterpolator(1.287f));
                                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 389));
                                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    View view2 = frameLayout4;
                                    valueAnimatorOfFloat2.setDuration(200L);
                                    valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                                    valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1(view2, 388));
                                    AnimatorSet animatorSet = c1017030cSo.LJFF;
                                    if (animatorSet != null) {
                                        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03ic
                                            public DelegateAnimatorListener _d_p;

                                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                            public final void onAnimationEnd(Animator animation) {
                                                Intrinsics.checkNotNullParameter(animation, "animation");
                                            }
                                        });
                                    }
                                    AnimatorSet animatorSet2 = c1017030cSo.LJFF;
                                    if (animatorSet2 != null) {
                                        animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                                    }
                                    AnimatorSet animatorSet3 = c1017030cSo.LJFF;
                                    if (animatorSet3 != null) {
                                        animatorSet3.start();
                                    }
                                }
                            });
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.c.getViewTreeObserver(), this);
                        OnPreDrawLancet.cancelCount = 0;
                        return true;
                    }
                });
            } else {
                i4 = -1;
                i5 = -2;
            }
            FragmentActivity activity2 = this.LIZ.getActivity();
            if (activity2 != null) {
                FrameLayout frameLayout4 = this.LIZIZ;
                if (frameLayout4 != null && frameLayout4.getChildCount() > 0 && (frameLayout = this.LIZIZ) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
                }
                BulletContainerView bulletContainerView = this.LIZLLL;
                if (bulletContainerView != null) {
                    bulletContainerView.release();
                }
                BulletContainerView bulletContainerView2 = new BulletContainerView(activity2, null, 0);
                this.LIZLLL = bulletContainerView2;
                FrameLayout frameLayout5 = this.LIZIZ;
                if (frameLayout5 != null) {
                    frameLayout5.addView(bulletContainerView2, new FrameLayout.LayoutParams(i4, i5));
                }
                BulletContainerView bulletContainerView3 = this.LIZLLL;
                if (bulletContainerView3 != null) {
                    C1541590q6s c1541590q6s = new C1541590q6s(activity2);
                    c1541590q6s.LJFF(activity2);
                    bulletContainerView3.setActivityWrapper(c1541590q6s);
                }
                Uri uri = Uri.parse(schema);
                BulletContainerView bulletContainerView4 = this.LIZLLL;
                if (bulletContainerView4 != null) {
                    Intrinsics.checkNotNull(uri);
                    ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                    contextProviderFactory.registerHolder(InterfaceC373400Edj.class, new InterfaceC373400Edj() { // from class: X.0Efr
                        @Override // X.InterfaceC373400Edj
                        public final Map<String, Object> OD() {
                            return new LinkedHashMap();
                        }
                    });
                    contextProviderFactory.registerHolder(InterfaceC893040Ytv.class, new InterfaceC893040Ytv() { // from class: X.0cSp
                        @Override // X.InterfaceC893040Ytv
                        public final void LJIL(Class<?> bridge, JSONObject param) {
                            Intrinsics.checkNotNullParameter(bridge, "bridge");
                            Intrinsics.checkNotNullParameter(param, "param");
                        }

                        @Override // X.InterfaceC893040Ytv
                        public final JSONObject LJJII(Class<?> cls, JSONObject jSONObject) {
                            C892770YtU.LIZ(cls, jSONObject);
                            return null;
                        }
                    });
                    LynxInitDataWrapper lynxInitDataWrapperFromString = LynxInitDataWrapper.Companion.fromString("");
                    lynxInitDataWrapperFromString.put("raw_data", new JSONObject(rawData));
                    lynxInitDataWrapperFromString.put("log_data", map);
                    contextProviderFactory.registerHolder(LynxInitDataWrapper.class, lynxInitDataWrapperFromString);
                    bulletContainerView4.loadUri(uri, null, contextProviderFactory, new IBulletLifeCycle.Base() { // from class: X.0cSs
                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onLoadUriSuccess(Uri uri2, IKitViewService iKitViewService) {
                            Intrinsics.checkNotNullParameter(uri2, "uri");
                        }
                    });
                }
                if (z) {
                    iLIZ = c1013530cNA.LIZJ() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    iLIZ = c1013530cNA.LIZ();
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                int i6 = iLIZ - iRoundToInt;
                PopupWindow popupWindow4 = this.LJ;
                if (popupWindow4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow4, recyclerView, 0, 0, i6);
                }
                if (ABManager.getInstance().getIntValue(true, "ec_search_ai_panel_intercept", 31744, 1) == 1) {
                    recyclerView.addOnItemTouchListener(this.LJIIIIZZ);
                }
            }
        }
    }
}
