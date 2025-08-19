package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS65S0100000_28;
import Y.AObjectS165S0100000_28;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenMultiSegmentMaskView;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenScrollMentionTextView;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.longdesc.base.TeenLongDescContext;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.longdesc.utils.TeenLongDescAnimator;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.viewmodel.TeenLongDescVM;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0kA0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1312890kA0 extends AbstractC1311350k7W {
    public final TeenMultiSegmentMaskView g;
    public ViewGroup h;
    public TeenScrollMentionTextView i;
    public FrameLayout j;
    public DuxTextView k;
    public final TeenLongDescContext l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3157m;
    public boolean n;
    public final AObjectS165S0100000_28 o;

    @Override // X.AbstractC1311350k7W, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C1318760kJT c1318760kJT = this.f;
        if (c1318760kJT != null) {
            c1318760kJT.dl1(this.o);
        }
        TeenLongDescAnimator.LIZ(TeenLongDescAnimator.LIZIZ);
        TeenLongDescAnimator.LIZ(TeenLongDescAnimator.LIZJ);
    }

    @Override // X.AbstractC1311350k7W
    public final void T() {
        MutableLiveData<TeenLongDescVM.Status> mutableLiveData;
        String enterFrom;
        TeenLongDescVM teenLongDescVM;
        MobParams mobParams;
        Aweme aweme = this.d;
        if (aweme == null) {
            return;
        }
        this.h = (ViewGroup) getQuery().find(R.id.fxh).view();
        this.i = (TeenScrollMentionTextView) getQuery().find(R.id.desc).view();
        this.j = (FrameLayout) getQuery().find(R.id.e2k).view();
        this.k = (DuxTextView) getQuery().find(R.id._3gd_res_0x7f0abf59).view();
        DuxTextView duxTextView = null;
        if (!this.f3157m) {
            this.f3157m = true;
            TeenLongDescContext teenLongDescContext = this.l;
            C1308580k33 c1308580k33 = this.c;
            if (c1308580k33 != null && (mobParams = c1308580k33.c) != null) {
                enterFrom = mobParams.getEnterFrom();
            } else {
                enterFrom = null;
            }
            teenLongDescContext.LIZLLL = enterFrom;
            Fragment fragment = this.e;
            if (fragment != null) {
                this.l.LIZJ = fragment.getActivity();
                TeenLongDescContext teenLongDescContext2 = this.l;
                String key = toString();
                Intrinsics.checkNotNullParameter(key, "key");
                if (fragment.isAdded() && fragment.getActivity() != null) {
                    teenLongDescVM = (TeenLongDescVM) new ViewModelProvider(fragment).get(key, TeenLongDescVM.class);
                } else {
                    teenLongDescVM = null;
                }
                teenLongDescContext2.LJ = teenLongDescVM;
                InterfaceC1312940kA5.LIZ.getClass();
                Iterator<InterfaceC1312940kA5> it = C1312950kA6.LIZLLL.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(fragment, this.l);
                }
            }
            TeenScrollMentionTextView teenScrollMentionTextView = this.i;
            if (teenScrollMentionTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descTv");
                teenScrollMentionTextView = null;
            }
            teenScrollMentionTextView.setSpanStyle(1);
            TeenScrollMentionTextView teenScrollMentionTextView2 = this.i;
            if (teenScrollMentionTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descTv");
                teenScrollMentionTextView2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(teenScrollMentionTextView2, new ACListenerS40S0100000_2(this, 4660));
            TeenScrollMentionTextView teenScrollMentionTextView3 = this.i;
            if (teenScrollMentionTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descTv");
                teenScrollMentionTextView3 = null;
            }
            if (C1210820hVN.LIZ == null) {
                synchronized (C1210820hVN.class) {
                    if (C1210820hVN.LIZ == null) {
                        C1210820hVN.LIZ = new C1210820hVN();
                    }
                }
            }
            teenScrollMentionTextView3.setMovementMethod(C1210820hVN.LIZ);
            TeenScrollMentionTextView teenScrollMentionTextView4 = this.i;
            if (teenScrollMentionTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descTv");
                teenScrollMentionTextView4 = null;
            }
            teenScrollMentionTextView4.setOnSpanClickListener(new InterfaceC1220540hl3() { // from class: X.0kA9
                @Override // X.InterfaceC1220540hl3
                public final void onClick(View view, TextExtraStruct textExtraStruct) {
                    this.LIZ.l.LIZIZ().LJIILIIL = textExtraStruct;
                    C1312990kAA c1312990kAA = InterfaceC1313010kAC.LIZ;
                    C1313030kAE c1313030kAE = new C1313000kAB() { // from class: X.0kAE
                    };
                    TeenLongDescContext teenLongDescContext3 = this.LIZ.l;
                    c1312990kAA.getClass();
                    C1312990kAA.LIZ(c1313030kAE, teenLongDescContext3);
                }
            });
            ViewGroup viewGroup = this.h;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descContainer");
                viewGroup = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS65S0100000_28(this, 100));
            FrameLayout frameLayout = this.j;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toggleContainer");
                frameLayout = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS65S0100000_28(this, 101));
        }
        TeenLongDescContext teenLongDescContext3 = this.l;
        ViewGroup viewGroup2 = this.h;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("descContainer");
            viewGroup2 = null;
        }
        TeenScrollMentionTextView teenScrollMentionTextView5 = this.i;
        if (teenScrollMentionTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("descTv");
            teenScrollMentionTextView5 = null;
        }
        FrameLayout frameLayout2 = this.j;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toggleContainer");
            frameLayout2 = null;
        }
        DuxTextView duxTextView2 = this.k;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toggleTv");
            duxTextView2 = null;
        }
        C1313090kAK c1313090kAK = new C1313090kAK(viewGroup2, teenScrollMentionTextView5, frameLayout2, duxTextView2, this.g);
        teenLongDescContext3.getClass();
        teenLongDescContext3.LIZ = c1313090kAK;
        TeenLongDescContext teenLongDescContext4 = this.l;
        C1313070kAI c1313070kAI = new C1313070kAI(aweme);
        teenLongDescContext4.getClass();
        teenLongDescContext4.LIZIZ = c1313070kAI;
        TeenScrollMentionTextView teenScrollMentionTextView6 = this.i;
        if (teenScrollMentionTextView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("descTv");
            teenScrollMentionTextView6 = null;
        }
        teenScrollMentionTextView6.setText(aweme.getDesc());
        TeenScrollMentionTextView teenScrollMentionTextView7 = this.i;
        if (teenScrollMentionTextView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("descTv");
            teenScrollMentionTextView7 = null;
        }
        teenScrollMentionTextView7.setCanScroll(false);
        FrameLayout frameLayout3 = this.j;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toggleContainer");
            frameLayout3 = null;
        }
        frameLayout3.setVisibility(8);
        DuxTextView duxTextView3 = this.k;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toggleTv");
        } else {
            duxTextView = duxTextView3;
        }
        duxTextView.setVisibility(8);
        final Aweme aweme2 = this.d;
        if (aweme2 != null) {
            InterfaceC1312940kA5.LIZ.getClass();
            for (InterfaceC1312940kA5 interfaceC1312940kA5 : C1312950kA6.LIZIZ) {
                if (interfaceC1312940kA5.LIZJ(aweme2, this.l)) {
                    interfaceC1312940kA5.LIZIZ(aweme2, this.l);
                }
            }
            final ArrayList arrayList = new ArrayList();
            InterfaceC1312940kA5.LIZ.getClass();
            List<InterfaceC1312940kA5> list = C1312950kA6.LIZJ;
            arrayList.addAll(list);
            if (list.isEmpty()) {
                TeenLongDescVM teenLongDescVM2 = this.l.LJ;
                if (teenLongDescVM2 != null && (mutableLiveData = teenLongDescVM2.a) != null) {
                    mutableLiveData.setValue(TeenLongDescVM.Status.RENDER_FINISH);
                }
            } else {
                final TeenScrollMentionTextView teenScrollMentionTextView8 = this.l.LIZJ().LIZIZ;
                if (teenScrollMentionTextView8 != null) {
                    try {
                        ViewTreeObserver viewTreeObserver = teenScrollMentionTextView8.getViewTreeObserver();
                        if (viewTreeObserver != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0kA2
                                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                                public final void onGlobalLayout() {
                                    Object objRemove;
                                    MutableLiveData<TeenLongDescVM.Status> mutableLiveData2;
                                    try {
                                        ViewTreeObserver viewTreeObserver2 = teenScrollMentionTextView8.getViewTreeObserver();
                                        if (viewTreeObserver2 != null) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.q.pre.TeenFeedDescPresenter$startTransform$lambda$8$$inlined$afterNextLayoutWithCheck$teen_common_feed_release$1", "onGlobalLayout", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    List list2 = arrayList;
                                    Intrinsics.checkNotNullParameter(list2, "<this>");
                                    TeenScrollMentionTextView teenScrollMentionTextView9 = null;
                                    if (list2.isEmpty()) {
                                        objRemove = null;
                                    } else {
                                        objRemove = list2.remove(0);
                                    }
                                    InterfaceC1312940kA5 interfaceC1312940kA52 = (InterfaceC1312940kA5) objRemove;
                                    if (interfaceC1312940kA52 == null) {
                                        TeenLongDescVM teenLongDescVM3 = this.l.LJ;
                                        if (teenLongDescVM3 != null && (mutableLiveData2 = teenLongDescVM3.a) != null) {
                                            mutableLiveData2.setValue(TeenLongDescVM.Status.RENDER_FINISH);
                                            return;
                                        }
                                        return;
                                    }
                                    C1312890kA0 c1312890kA0 = this;
                                    TeenLongDescContext teenLongDescContext5 = c1312890kA0.l;
                                    TeenScrollMentionTextView teenScrollMentionTextView10 = c1312890kA0.i;
                                    if (teenScrollMentionTextView10 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("descTv");
                                    } else {
                                        teenScrollMentionTextView9 = teenScrollMentionTextView10;
                                    }
                                    teenLongDescContext5.LIZIZ().LJ = teenLongDescContext5.LIZIZ().LIZLLL;
                                    teenLongDescContext5.LIZIZ().LJII = TeenLongDescContext.LIZ(teenScrollMentionTextView9, teenLongDescContext5.LIZIZ().LIZLLL).getHeight() + teenScrollMentionTextView9.getPaddingTop() + teenScrollMentionTextView9.getPaddingBottom();
                                    C1312890kA0.V(arrayList, aweme2, this, interfaceC1312940kA52);
                                }
                            });
                        }
                        teenScrollMentionTextView8.requestLayout();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.q.pre.tee29", "sttra2", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
        C1318760kJT c1318760kJT = this.f;
        if (c1318760kJT != null) {
            c1318760kJT.al1("user_tracking_seek_bar_start", this.o, false);
            c1318760kJT.al1("user_tracking_seek_bar_end", this.o, false);
        }
    }

    public C1312890kA0(TeenMultiSegmentMaskView maskView) {
        Intrinsics.checkNotNullParameter(maskView, "maskView");
        this.g = maskView;
        this.l = new TeenLongDescContext();
        this.o = new AObjectS165S0100000_28(this, 255);
    }

    public static final void V(final List<InterfaceC1312940kA5> list, final Aweme aweme, final C1312890kA0 c1312890kA0, InterfaceC1312940kA5 interfaceC1312940kA5) {
        InterfaceC1312940kA5 interfaceC1312940kA5Remove;
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            interfaceC1312940kA5Remove = null;
        } else {
            interfaceC1312940kA5Remove = list.remove(0);
        }
        final InterfaceC1312940kA5 interfaceC1312940kA52 = interfaceC1312940kA5Remove;
        if (interfaceC1312940kA5.LIZJ(aweme, c1312890kA0.l)) {
            interfaceC1312940kA5.LIZIZ(aweme, c1312890kA0.l);
        } else {
            interfaceC1312940kA5 = null;
        }
        if (interfaceC1312940kA52 != null) {
            if (interfaceC1312940kA5 != null) {
                final TeenScrollMentionTextView teenScrollMentionTextView = c1312890kA0.l.LIZJ().LIZIZ;
                if (teenScrollMentionTextView != null) {
                    try {
                        ViewTreeObserver viewTreeObserver = teenScrollMentionTextView.getViewTreeObserver();
                        if (viewTreeObserver != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0kA3
                                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                                public final void onGlobalLayout() {
                                    try {
                                        ViewTreeObserver viewTreeObserver2 = teenScrollMentionTextView.getViewTreeObserver();
                                        if (viewTreeObserver2 != null) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.q.pre.TeenFeedDescPresenter$startTransform$lambda$8$consumeInvokeLayoutTransformsRecursively$$inlined$afterNextLayoutWithCheck$teen_common_feed_release$1", "onGlobalLayout", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    C1312890kA0.V(list, aweme, c1312890kA0, interfaceC1312940kA52);
                                }
                            });
                        }
                        teenScrollMentionTextView.requestLayout();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.q.pre.tee29", "sttra43inv1laytra30rec42", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                TeenLongDescContext teenLongDescContext = c1312890kA0.l;
                TeenScrollMentionTextView teenScrollMentionTextView2 = teenLongDescContext.LIZJ().LIZIZ;
                if (teenScrollMentionTextView2 != null) {
                    teenScrollMentionTextView2.setText(teenLongDescContext.LIZIZ().LIZLLL);
                    return;
                }
                return;
            }
            V(list, aweme, c1312890kA0, interfaceC1312940kA52);
            return;
        }
        if (interfaceC1312940kA5 != null) {
            TeenLongDescContext teenLongDescContext2 = c1312890kA0.l;
            TeenScrollMentionTextView teenScrollMentionTextView3 = teenLongDescContext2.LIZJ().LIZIZ;
            if (teenScrollMentionTextView3 != null) {
                teenScrollMentionTextView3.setText(teenLongDescContext2.LIZIZ().LIZLLL);
            }
        }
        final TeenLongDescContext teenLongDescContext3 = c1312890kA0.l;
        final String aid = teenLongDescContext3.LIZIZ().LIZ.getAid();
        TeenScrollMentionTextView teenScrollMentionTextView4 = teenLongDescContext3.LIZJ().LIZIZ;
        if (teenScrollMentionTextView4 != null) {
            TimonTransmit.android_view_View_post(teenScrollMentionTextView4, new Runnable() { // from class: X.0kA1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TeenLongDescVM teenLongDescVM;
                    MutableLiveData<TeenLongDescVM.Status> mutableLiveData;
                    if (Intrinsics.areEqual(aid, teenLongDescContext3.LIZIZ().LIZ.getAid()) && (teenLongDescVM = c1312890kA0.l.LJ) != null && (mutableLiveData = teenLongDescVM.a) != null) {
                        mutableLiveData.setValue(TeenLongDescVM.Status.RENDER_FINISH);
                    }
                }
            });
        }
    }

    public final void U(Fragment fragment, Aweme aweme, View view, MobParams mobParams, C1318760kJT c1318760kJT) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        C1308580k33 c1308580k33 = new C1308580k33();
        c1308580k33.a = aweme;
        c1308580k33.b = fragment;
        c1308580k33.c = mobParams;
        c1308580k33.d = c1318760kJT;
        bind(c1308580k33, view, null);
    }
}
