package cn.everphoto.template_panel.fragment;

import X.AbstractViewOnClickListenerC1378590lry;
import X.C0WQY;
import X.C1355750lH8;
import X.C1356400lIB;
import X.C1356410lIC;
import X.C1377880lqp;
import X.C1378080lr9;
import X.C1378310lrW;
import X.InterfaceC1377840lql;
import X.InterfaceC1378070lr8;
import X.InterfaceC1378110lrC;
import Y.AObjectS166S0100000_29;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.util.Consumer;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import cn.everphohto.template_base.textedit.view.PlayerTextEditExtraView;
import cn.everphoto.template_panel.fragment.CutSameRootFragment;
import cn.everphoto.template_panel.helper.TextEditManager;
import cn.everphoto.template_panel.model.EpTemplateWrapper;
import cn.everphoto.template_panel.viewModel.CutSameMaterialViewModel;
import cn.everphoto.template_panel.viewModel.CutSameTemplateViewModel;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS119S0201000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class CutSameRootFragment extends Fragment {
    public static final /* synthetic */ int n = 0;
    public View g;
    public CutSameTemplateFragment h;
    public CutSameMaterialFragment j;
    public CutSameTextFragment k;

    /* renamed from: m, reason: collision with root package name */
    public ViewModelProvider f5116m;
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 11));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 12));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 10));
    public boolean l = true;

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final CutSameMaterialViewModel vV() {
        return (CutSameMaterialViewModel) this.f.getValue();
    }

    public final C1377880lqp wV() {
        return (C1377880lqp) this.d.getValue();
    }

    public final CutSameTemplateViewModel xV() {
        return (CutSameTemplateViewModel) this.e.getValue();
    }

    public final void onBackPressed() {
        CutSameMaterialFragment cutSameMaterialFragment = this.j;
        if (cutSameMaterialFragment != null) {
            TextEditManager textEditManager = cutSameMaterialFragment.vV().f5118m;
            if (textEditManager != null && textEditManager.LIZLLL.LJIILL) {
                TextEditManager textEditManager2 = cutSameMaterialFragment.vV().f5118m;
                if (textEditManager2 != null) {
                    textEditManager2.LIZLLL.LIZJ();
                    return;
                }
                return;
            }
            if (cutSameMaterialFragment.h) {
                cutSameMaterialFragment._$_findCachedViewById(R.id.ffv).performClick();
                return;
            }
        }
        uV();
    }

    public final void zV() {
        long id;
        AV(false);
        wV().f = false;
        vV().k = false;
        CutSameTemplateViewModel cutSameTemplateViewModelXV = xV();
        EpTemplateWrapper epTemplateWrapper = xV().i;
        if (epTemplateWrapper != null) {
            id = epTemplateWrapper.getId();
        } else {
            id = -1;
        }
        cutSameTemplateViewModelXV.f = id;
    }

    public final void hide() {
        MutableLiveData<Pair<Boolean, Long>> mutableLiveData = xV().z;
        Boolean bool = Boolean.FALSE;
        mutableLiveData.setValue(new Pair<>(bool, 300L));
        wV().s.setValue(bool);
        wV().q.setValue(new Pair<>(Boolean.TRUE, 300L));
        wV().f = false;
        vV().k = false;
        xV().getClass();
        xV().f5124t = false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        if (wV().g && this.l && !wV().bl1().LIZLLL()) {
            wV().bl1().pause();
            ((ImageView) _$_findCachedViewById(R.id.thm)).setVisibility(0);
            this.l = false;
        }
        wV().bl1().LJIJJLI(false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        PlayerTextEditExtraView playerTextEditExtraView;
        super.onResume();
        if (wV().g) {
            if (!this.l) {
                if (!wV().bl1().LIZLLL()) {
                    wV().cl1(true, false);
                }
                TextEditManager textEditManager = vV().f5118m;
                if (textEditManager != null && (playerTextEditExtraView = textEditManager.LIZLLL.LJIILJJIL.LIZ) != null) {
                    playerTextEditExtraView.LIZ(true);
                }
            } else {
                wV().A.setValue(Boolean.TRUE);
                wV().cl1(true, false);
            }
        }
        wV().bl1().LJIJJLI(true);
    }

    public final void uV() {
        Long lValueOf;
        int iBl1;
        EpTemplateWrapper epTemplateWrapper = xV().i;
        if (epTemplateWrapper != null) {
            lValueOf = Long.valueOf(epTemplateWrapper.getId());
            if (lValueOf != null) {
                iBl1 = xV().bl1(lValueOf.longValue());
            }
            if (wV().f && !vV().k) {
                InterfaceC1377840lql interfaceC1377840lql = wV().d;
                if (interfaceC1377840lql != null) {
                    interfaceC1377840lql.LJFF(iBl1, lValueOf);
                }
                hide();
                return;
            }
            InterfaceC1378070lr8 interfaceC1378070lr8Al1 = wV().al1();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            interfaceC1378070lr8Al1.LIZIZ(contextRequireContext, new C1378080lr9(R.string.__res_0x7f110fb4, R.string.__res_0x7f112196), AFLambdaS327S0000000_29.get$arr$(1), new ALambdaS119S0201000_29(this, lValueOf, iBl1, 0));
        }
        lValueOf = null;
        iBl1 = -1;
        if (wV().f) {
        }
        InterfaceC1378070lr8 interfaceC1378070lr8Al12 = wV().al1();
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        interfaceC1378070lr8Al12.LIZIZ(contextRequireContext2, new C1378080lr9(R.string.__res_0x7f110fb4, R.string.__res_0x7f112196), AFLambdaS327S0000000_29.get$arr$(1), new ALambdaS119S0201000_29(this, lValueOf, iBl1, 0));
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void AV(boolean r14) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.everphoto.template_panel.fragment.CutSameRootFragment.AV(boolean):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        FragmentTransaction fragmentTransactionBeginTransaction;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1377880lqp c1377880lqpWV = wV();
        boolean z2 = true;
        if (c1377880lqpWV.b != null && c1377880lqpWV.a != null) {
            z = true;
        } else {
            z = false;
        }
        ViewGroup.LayoutParams layoutParams2 = null;
        if (!z) {
            try {
                FragmentManager fragmentManager = getFragmentManager();
                if (fragmentManager != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
                    fragmentTransactionBeginTransaction.remove(this);
                    fragmentTransactionBeginTransaction.commit();
                    return;
                }
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (wV().Zk1().LJIILL) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fkq);
            this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                InterfaceC1378110lrC interfaceC1378110lrC = xV().c;
                if (interfaceC1378110lrC != null) {
                    interfaceC1378110lrC.i("CutSameRootFragment", "cutSamePanelParent is null");
                }
            } else {
                InterfaceC1378110lrC interfaceC1378110lrC2 = xV().c;
                if (interfaceC1378110lrC2 != null) {
                    interfaceC1378110lrC2.i("CutSameRootFragment", "cutSamePanelParent is not null");
                }
            }
            View view2 = this.g;
            if (view2 != null) {
                layoutParams = view2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams;
            InterfaceC1378110lrC interfaceC1378110lrC3 = xV().c;
            if (interfaceC1378110lrC3 != null) {
                interfaceC1378110lrC3.i("CutSameRootFragment", "cutSamePanelParent find LayoutParams");
            }
            if (wV().Zk1().LIZJ || !C1356410lIC.LIZ(wV().Zk1())) {
                z2 = false;
            }
            final int iLIZ = C1378310lrW.LIZ(wV().Zk1().LJIILLIIL, z2, wV().Zk1().LJIILL) - C0WQY.LIZ(16.0f);
            layoutParams3.height = iLIZ;
            View view3 = this.g;
            if (view3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams3);
            }
            View view4 = this.g;
            if (view4 != null) {
                TimonTransmit.android_view_View_post(view4, new Runnable() { // from class: X.0lqv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int height;
                        InterfaceC1378110lrC interfaceC1378110lrC4 = this.a.xV().c;
                        if (interfaceC1378110lrC4 != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("panel Height = ");
                            sb.append(iLIZ);
                            sb.append(", panel real Height = ");
                            View view5 = this.a.g;
                            if (view5 != null) {
                                height = view5.getHeight();
                            } else {
                                height = 0;
                            }
                            sb.append(height);
                            sb.append(",208dp height = ");
                            sb.append(C0WQY.LIZ(208.0f));
                            interfaceC1378110lrC4.i("CutSameRootFragment", StringBuilderCache.release(sb));
                        }
                    }
                });
            }
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.z_y);
            if (view_$_findCachedViewById != null) {
                layoutParams2 = view_$_findCachedViewById.getLayoutParams();
            }
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.z_y);
            if (view_$_findCachedViewById2 != null) {
                view_$_findCachedViewById2.setPadding(0, 0, 0, wV().Zk1().LJIILLIIL);
            }
            View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.sbz);
            if (view_$_findCachedViewById3 != null) {
                view_$_findCachedViewById3.setClickable(false);
            }
        }
        if (wV().Zk1().LIZJ) {
            CutSameTemplateFragment cutSameTemplateFragment = new CutSameTemplateFragment();
            cutSameTemplateFragment.p = this.f5116m;
            this.h = cutSameTemplateFragment;
        }
        if (wV().Zk1().LIZLLL) {
            CutSameMaterialFragment cutSameMaterialFragment = new CutSameMaterialFragment();
            cutSameMaterialFragment.j = this.f5116m;
            this.j = cutSameMaterialFragment;
            CutSameTextFragment cutSameTextFragment = new CutSameTextFragment();
            cutSameTextFragment.h = this.f5116m;
            this.k = cutSameTextFragment;
        }
        FragmentTransaction fragmentTransactionBeginTransaction2 = getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction2, "beginTransaction(...)");
        CutSameTemplateFragment cutSameTemplateFragment2 = this.h;
        if (cutSameTemplateFragment2 != null) {
            fragmentTransactionBeginTransaction2.replace(R.id.z_w, cutSameTemplateFragment2, "CutSameTemplateFragment");
        }
        CutSameMaterialFragment cutSameMaterialFragment2 = this.j;
        if (cutSameMaterialFragment2 != null) {
            fragmentTransactionBeginTransaction2.replace(R.id.ql2, cutSameMaterialFragment2, "CutSameMaterialFragment");
        }
        CutSameTextFragment cutSameTextFragment2 = this.k;
        if (cutSameTextFragment2 != null) {
            fragmentTransactionBeginTransaction2.replace(R.id._0bv_res_0x7f0aabad, cutSameTextFragment2, "CutSameTextFragment");
        }
        fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
        C1377880lqp c1377880lqpWV2 = wV();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        c1377880lqpWV2.getClass();
        Window window = fragmentActivityRequireActivity.getWindow();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityRequireActivity, R.color.__res_0x7f061bc7));
        if (!wV().Zk1().LIZJ) {
            _$_findCachedViewById(R.id._0to_res_0x7f0aae8f).setVisibility(4);
        }
        ViewCompat.setAccessibilityDelegate(_$_findCachedViewById(R.id._4a0_res_0x7f0ac4d0), new AccessibilityDelegateCompat() { // from class: X.0ljw
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) throws Resources.NotFoundException {
                String string;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                if (this.a._$_findCachedViewById(R.id.thm).getVisibility() == 0) {
                    string = this.a.getResources().getString(R.string.__res_0x7f11674b);
                } else {
                    string = this.a.getResources().getString(R.string.__res_0x7f11664c);
                }
                info.setText(string);
            }
        });
        AbstractViewOnClickListenerC1378590lry abstractViewOnClickListenerC1378590lry = new AbstractViewOnClickListenerC1378590lry() { // from class: X.0lqw
            @Override // X.AbstractViewOnClickListenerC1378590lry
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                CutSameRootFragment cutSameRootFragment = this.f;
                if (Intrinsics.areEqual(v, cutSameRootFragment._$_findCachedViewById(R.id.c1o))) {
                    cutSameRootFragment.uV();
                    return;
                }
                if (Intrinsics.areEqual(v, cutSameRootFragment._$_findCachedViewById(R.id.wsa))) {
                    cutSameRootFragment.AV(true);
                    if (cutSameRootFragment.l) {
                        return;
                    }
                    cutSameRootFragment.wV().cl1(true, false);
                    return;
                }
                if (!Intrinsics.areEqual(v, cutSameRootFragment._$_findCachedViewById(R.id._4a0_res_0x7f0ac4d0)) || cutSameRootFragment.vV().j) {
                    return;
                }
                cutSameRootFragment.wV().cl1(!cutSameRootFragment.wV().bl1().isPlaying(), false);
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.c1o), abstractViewOnClickListenerC1378590lry);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.wsa), abstractViewOnClickListenerC1378590lry);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._4a0_res_0x7f0ac4d0), abstractViewOnClickListenerC1378590lry);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.z_w), abstractViewOnClickListenerC1378590lry);
        wV().j.observe(getViewLifecycleOwner(), new AObjectS166S0100000_29(this, 9));
        wV().n.observe(getViewLifecycleOwner(), new AObjectS166S0100000_29(this, 10));
        wV().p.observe(getViewLifecycleOwner(), new AObjectS166S0100000_29(this, 11));
        xV().A.observe(getViewLifecycleOwner(), new AObjectS166S0100000_29(this, 12));
        xV().H.observe(getViewLifecycleOwner(), new AObjectS166S0100000_29(this, 13));
        xV().f5121J.observe(getViewLifecycleOwner(), new AObjectS166S0100000_29(this, 14));
        vV().p.observe(getViewLifecycleOwner(), new AObjectS166S0100000_29(this, 15));
        vV().z.observe(getViewLifecycleOwner(), new AObjectS166S0100000_29(this, 16));
        vV().x.observe(getViewLifecycleOwner(), new AObjectS166S0100000_29(this, 17));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0ad8, viewGroup, false);
    }

    public final void BV(long j, final View view, final boolean z, final boolean z2) {
        boolean z3;
        if (!wV().Zk1().LIZJ && C1356410lIC.LIZ(wV().Zk1())) {
            z3 = true;
        } else {
            z3 = false;
        }
        C1356400lIB.LIZ(new C1355750lH8(C1378310lrW.LIZ(wV().Zk1().LJIILLIIL, z3, wV().Zk1().LJIILL), j, view, z), new Consumer() { // from class: X.0lFT
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                View view_$_findCachedViewById;
                if (z) {
                    if (z2 && (view_$_findCachedViewById = this._$_findCachedViewById(R.id.sbz)) != null) {
                        view_$_findCachedViewById.setVisibility(0);
                    }
                    view.setVisibility(0);
                }
            }
        }, new Consumer() { // from class: X.0lFU
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                View view_$_findCachedViewById;
                if (!z) {
                    view.setVisibility(8);
                    if (z2 && (view_$_findCachedViewById = this._$_findCachedViewById(R.id.sbz)) != null) {
                        view_$_findCachedViewById.setVisibility(8);
                    }
                }
            }
        }, null);
    }
}
