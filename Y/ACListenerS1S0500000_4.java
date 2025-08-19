package Y;

import X.C012H;
import X.C0XNL;
import X.C2219508g2;
import X.C2251908lG;
import X.C2252208lJ;
import X.C850710XIs;
import X.InterfaceC2219608g3;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.SearchMixInnerRecyclerView;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstractSections;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public class ACListenerS1S0500000_4 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws NumberFormatException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS1S0500000_4 aCListenerS1S0500000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS1S0500000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0500000_4.class.getName());
            LIZ$0(aCListenerS1S0500000_4, view);
        }
    }

    public static final void onClick$1(ACListenerS1S0500000_4 aCListenerS1S0500000_4, View view) throws NumberFormatException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS1S0500000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0500000_4.class.getName());
            LIZ$1(aCListenerS1S0500000_4, view);
        }
    }

    public static final void onClick$2(ACListenerS1S0500000_4 aCListenerS1S0500000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS1S0500000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0500000_4.class.getName());
            LIZ$2(aCListenerS1S0500000_4, view);
        }
    }

    public static void LIZ$2(ACListenerS1S0500000_4 aCListenerS1S0500000_4, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS1S0500000_4.l0) && !((View) aCListenerS1S0500000_4.l0).isSelected()) {
            int childCount = ((LinearLayoutCompat) aCListenerS1S0500000_4.l1).getChildCount();
            for (int i = 0; i < childCount; i++) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((LinearLayoutCompat) aCListenerS1S0500000_4.l1, i).setSelected(false);
            }
            ((DuxTextView) aCListenerS1S0500000_4.l2).setSelected(true);
            InterfaceC2219608g3 interfaceC2219608g3 = (InterfaceC2219608g3) ((C2219508g2) aCListenerS1S0500000_4.l3).c;
            if (interfaceC2219608g3 != null) {
                interfaceC2219608g3.LJJJ((ManualResolution) aCListenerS1S0500000_4.l4);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0500000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.new5.uim.pa.res11.LandscapeSelectResolutionFragment$addItemView$lambda$4$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_longervideo_landscape_home_newui_uimodule_panel_resolution_LandscapeSelectResolutionFragment$addItemView$lambda$4$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009c  */
    /* JADX WARN: Type inference failed for: r0v8, types: [android.widget.EditText, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r5v2, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$1(Y.ACListenerS1S0500000_4 r14, android.view.View r15) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS1S0500000_4.LIZ$1(Y.ACListenerS1S0500000_4, android.view.View):void");
    }

    public static void LIZ$0(ACListenerS1S0500000_4 aCListenerS1S0500000_4, View view) {
        List<VideoAbstractSections> list;
        ObjectAnimator duration;
        ObjectAnimator duration2;
        ObjectAnimator duration3;
        ObjectAnimator duration4;
        ObjectAnimator duration5;
        ObjectAnimator duration6;
        Integer numValueOf;
        aCListenerS1S0500000_4.getClass();
        String simpleName = null;
        if (C012H.LIZ == 1) {
            ((LinearLayout) aCListenerS1S0500000_4.l0).setVisibility(8);
            View view2 = (View) aCListenerS1S0500000_4.l1;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            final C2251908lG c2251908lG = (C2251908lG) aCListenerS1S0500000_4.l2;
            FrameLayout frameLayout = c2251908lG.LIZ;
            if (frameLayout != null) {
                AnimatorSet animatorSet = c2251908lG.LJIIJ;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                c2251908lG.LJIIJ = animatorSet2;
                if (c2251908lG.LJI == null) {
                    c2251908lG.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._4bk_res_0x7f0ac4e8);
                }
                if (c2251908lG.LJIIIIZZ == null) {
                    c2251908lG.LJIIIIZZ = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._4bt_res_0x7f0ac4f1);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._4bm_res_0x7f0ac4ea);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS42S0100000_4(c2251908lG, 228));
                    if (c2251908lG.LJIIJJI) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, (int) C850710XIs.LIZIZ(131), 0, (int) C850710XIs.LIZIZ(18));
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, 0, (int) C850710XIs.LIZIZ(18));
                    }
                }
                C2252208lJ c2252208lJ = c2251908lG.LJIILL;
                if (c2252208lJ != null) {
                    list = c2252208lJ.c;
                } else {
                    list = null;
                }
                if (!Intrinsics.areEqual(list, c2251908lG.LJIILJJIL)) {
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._4br_res_0x7f0ac4ef);
                    if (textView != null) {
                        c2251908lG.LJIIIZ = textView;
                        Context context = textView.getContext();
                        Object[] objArr = new Object[1];
                        List<VideoAbstractSections> list2 = c2251908lG.LJIILJJIL;
                        if (list2 != null) {
                            numValueOf = Integer.valueOf(list2.size());
                        } else {
                            numValueOf = null;
                        }
                        objArr[0] = String.valueOf(numValueOf);
                        textView.setText(context.getString(R.string.__res_0x7f1179e0, objArr));
                    }
                    SearchMixInnerRecyclerView searchMixInnerRecyclerView = (SearchMixInnerRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._4bu_res_0x7f0ac4f2);
                    if (searchMixInnerRecyclerView != null) {
                        c2251908lG.LJIILIIL = searchMixInnerRecyclerView;
                        final Context context2 = searchMixInnerRecyclerView.getContext();
                        searchMixInnerRecyclerView.setLayoutManager(new LinearLayoutManager(context2) { // from class: com.ss.android.ugc.aweme.discover.mixfeed.ui.SearchVideoAbstractWidget$initVideoAbstractMask$2$1
                            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                            public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
                                try {
                                    super.onLayoutChildren(recycler, state);
                                } catch (IndexOutOfBoundsException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.SearchVideoAbstractWidget$initVideoAbstractMask$2$1", "olaychi", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                                    EnsureManager.ensureNotReachHere(e);
                                } catch (NullPointerException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.mix.ui.SearchVideoAbstractWidget$initVideoAbstractMask$2$1", "olaychi", "java/lang/NullPointerException", ProfileManager.VERSION);
                                    EnsureManager.ensureNotReachHere(e2);
                                }
                            }
                        });
                        if (c2251908lG.LJIILL == null) {
                            c2251908lG.LJIILL = new C2252208lJ(c2251908lG.LJIILLIIL);
                        }
                        C2252208lJ c2252208lJ2 = c2251908lG.LJIILL;
                        if (c2252208lJ2 != null) {
                            c2252208lJ2.d = c2251908lG.LJIIZILJ;
                            c2252208lJ2.c = c2251908lG.LJIILJJIL;
                            c2252208lJ2.b = frameLayout;
                        }
                        searchMixInnerRecyclerView.setAdapter(c2252208lJ2);
                        if (!searchMixInnerRecyclerView.isComputingLayout() && searchMixInnerRecyclerView.getScrollState() == 0) {
                            C2252208lJ c2252208lJ3 = c2251908lG.LJIILL;
                            if (c2252208lJ3 != null) {
                                c2252208lJ3.notifyDataSetChanged();
                            }
                        } else {
                            searchMixInnerRecyclerView.stopScroll();
                            TimonTransmit.android_view_View_post(searchMixInnerRecyclerView, new Runnable() { // from class: X.08lD
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    try {
                                        C2252208lJ c2252208lJ4 = c2251908lG.LJIILL;
                                        if (c2252208lJ4 != null) {
                                            c2252208lJ4.notifyDataSetChanged();
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.SearchVideoAbstractWidget$initVideoAbstractMask$2$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                        EnsureManager.ensureNotReachHere(e);
                                    }
                                }
                            });
                        }
                        searchMixInnerRecyclerView.setNestedScrollingEnabled(false);
                        searchMixInnerRecyclerView.setOverScrollMode(2);
                    }
                }
                if (c2251908lG.LJII == null) {
                    c2251908lG.LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._4b6_res_0x7f0ac4fe);
                }
                View view3 = c2251908lG.LJI;
                if (view3 != null) {
                    view3.setVisibility(0);
                    duration = ObjectAnimator.ofFloat(view3, "translationY", C850710XIs.LIZIZ(20), 0.0f).setDuration(300L);
                } else {
                    duration = null;
                }
                LinearLayout linearLayout = c2251908lG.LJIIIIZZ;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                    duration2 = ObjectAnimator.ofFloat(linearLayout, "translationY", C850710XIs.LIZIZ(20), 0.0f).setDuration(300L);
                } else {
                    duration2 = null;
                }
                View view4 = c2251908lG.LJII;
                if (view4 != null) {
                    view4.setVisibility(0);
                    duration3 = ObjectAnimator.ofFloat(view4, "translationY", C850710XIs.LIZIZ(20), 0.0f).setDuration(300L);
                } else {
                    duration3 = null;
                }
                View view5 = c2251908lG.LJI;
                if (view5 != null) {
                    duration4 = ObjectAnimator.ofFloat(view5, "alpha", 0.0f, 1.0f).setDuration(300L);
                } else {
                    duration4 = null;
                }
                LinearLayout linearLayout2 = c2251908lG.LJIIIIZZ;
                if (linearLayout2 != null) {
                    duration5 = ObjectAnimator.ofFloat(linearLayout2, "alpha", 0.0f, 1.0f).setDuration(300L);
                } else {
                    duration5 = null;
                }
                View view6 = c2251908lG.LJII;
                if (view6 != null) {
                    duration6 = ObjectAnimator.ofFloat(view6, "alpha", 0.0f, 1.0f).setDuration(300L);
                } else {
                    duration6 = null;
                }
                animatorSet2.play(duration2).with(duration5).with(duration).with(duration4).with(duration3).with(duration6);
                TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.08lE
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        int iIntValue;
                        Integer value = c2251908lG.LJIILLIIL.getValue();
                        if (value != null) {
                            iIntValue = value.intValue();
                        } else {
                            iIntValue = -1;
                        }
                        List<VideoAbstractSections> list3 = c2251908lG.LJIILJJIL;
                        if (list3 != null && iIntValue >= 0 && iIntValue < list3.size()) {
                            c2251908lG.LIZIZ(iIntValue);
                        }
                    }
                });
                animatorSet2.start();
            }
        } else {
            ((Function0) aCListenerS1S0500000_4.l3).invoke();
        }
        ((Function0) aCListenerS1S0500000_4.l4).invoke();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0500000_4.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.SearchVideoAbstractWidget$initAndShow$3$1", "com_ss_android_ugc_aweme_discover_mixfeed_ui_SearchVideoAbstractWidget$initAndShow$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS1S0500000_4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
        this.l4 = obj5;
    }
}
