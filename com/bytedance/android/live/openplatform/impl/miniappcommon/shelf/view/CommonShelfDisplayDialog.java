package com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view;

import X.C07F3;
import X.C0XF0;
import X.C13386055p;
import X.C13388055r;
import X.C1472080oIl;
import X.C1472090oIm;
import X.C1473370oKq;
import X.C1774606qT;
import X.C639570Ow4;
import X.C849740XEz;
import X.InterfaceC13389055s;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS167S0100000_30;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonShelfDisplayDialog;
import com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.viewmodel.CommonShelfDisplayViewModel;
import com.bytedance.android.livesdk.widget.MaxHeightRecyclerView;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public abstract class CommonShelfDisplayDialog<VM extends CommonShelfDisplayViewModel<?>> extends BottomSheetDialogFragment {
    public static final C1472080oIl Companion = new Object() { // from class: X.0oIl
    };
    public static final int DEFAULT_MAX_HEIGHT = UtilityKotlinExtentionsKt.LJIIJ(592);
    public View rootView;
    public C849740XEz shelfDisplayAdapter;
    public View topView;
    public final /* synthetic */ C639570Ow4 $$delegate_0 = new C639570Ow4();
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Lazy shelfDisplayViewModel$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30((CommonShelfDisplayDialog) this, 629));

    public void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.$$delegate_0.LIZ(disposable);
    }

    public void dispose() {
        this.$$delegate_0.LIZIZ();
    }

    public abstract int getFixedHeight();

    public abstract View inflateTopView(View view);

    public abstract VM initViewModel();

    public void remove(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        this.$$delegate_0.LIZJ(d);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final View getRootView() {
        View view = this.rootView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }

    public final C849740XEz getShelfDisplayAdapter() {
        C849740XEz c849740XEz = this.shelfDisplayAdapter;
        if (c849740XEz != null) {
            return c849740XEz;
        }
        Intrinsics.throwUninitializedPropertyAccessException("shelfDisplayAdapter");
        return null;
    }

    public final VM getShelfDisplayViewModel() {
        return (VM) this.shelfDisplayViewModel$delegate.getValue();
    }

    public final View getTopView() {
        View view = this.topView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("topView");
        return null;
    }

    public void initDialog() {
        Window window;
        boolean z;
        int iIntValue;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
            int fixedHeight = getFixedHeight();
            View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu);
            if (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getLayoutParams().width = -1;
                viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getLayoutParams().height = -2;
                viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackgroundResource(android.R.color.transparent);
            }
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById);
            bottomSheetBehaviorFrom.setHideable(false);
            Integer numValueOf = Integer.valueOf(fixedHeight);
            if (numValueOf.intValue() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (Boolean.valueOf(z).booleanValue()) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = DEFAULT_MAX_HEIGHT;
            }
            bottomSheetBehaviorFrom.setPeekHeight(iIntValue);
            if (fixedHeight != 0) {
                View rootView = getRootView();
                Intrinsics.checkNotNull(rootView, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
                ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
                Intrinsics.checkNotNullParameter(constraintLayout, "<this>");
                constraintLayout.getLayoutParams().height = fixedHeight;
                constraintLayout.requestLayout();
                constraintLayout.setMinHeight(0);
                constraintLayout.setMaxHeight(UserPublishActiveness.INVALID_VALUE);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0oIk] */
    public void initView() {
        TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.x7e), new Runnable(this) { // from class: X.0oIj
            public CallbackRunnable _d_p;
            public final /* synthetic */ CommonShelfDisplayDialog<VM> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int iIntValue;
                MaxHeightRecyclerView maxHeightRecyclerView = (MaxHeightRecyclerView) this.a._$_findCachedViewById(R.id.x7e);
                Integer numValueOf = Integer.valueOf(this.a.getFixedHeight());
                if (numValueOf.intValue() != 0) {
                    iIntValue = numValueOf.intValue();
                } else {
                    CommonShelfDisplayDialog.Companion.getClass();
                    iIntValue = CommonShelfDisplayDialog.DEFAULT_MAX_HEIGHT;
                }
                maxHeightRecyclerView.setMaxHeight(iIntValue - this.a.getTopView().getHeight());
                ((RecyclerView) this.a._$_findCachedViewById(R.id.x7e)).requestLayout();
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id.x7e)).setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        ((RecyclerView) _$_findCachedViewById(R.id.x7e)).addItemDecoration(new C1472090oIm(1, UtilityKotlinExtentionsKt.LJIIJ(8), true));
        C849740XEz c849740XEz = new C849740XEz();
        ((RecyclerView) _$_findCachedViewById(R.id.x7e)).setAdapter(c849740XEz);
        setShelfDisplayAdapter(c849740XEz);
        C849740XEz shelfDisplayAdapter = getShelfDisplayAdapter();
        final ?? r0 = new InterfaceC13389055s(this) { // from class: X.0oIk
            public final /* synthetic */ CommonShelfDisplayDialog<VM> LIZ;

            @Override // X.InterfaceC13389055s
            public final void onClick() {
                this.LIZ.getShelfDisplayViewModel().cl1();
            }

            {
                this.LIZ = this;
            }
        };
        shelfDisplayAdapter.LLLLJI(C13388055r.class, new C0XF0<C13388055r, C13386055p>(r0) { // from class: X.055q
            public final InterfaceC13389055s b;

            {
                Intrinsics.checkNotNullParameter(r0, "callback");
                this.b = r0;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3f73, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C13386055p(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C13388055r c13388055r) {
                C13386055p vh = (C13386055p) viewHolder;
                C13388055r linkCastItemInfo = c13388055r;
                Intrinsics.checkNotNullParameter(vh, "vh");
                Intrinsics.checkNotNullParameter(linkCastItemInfo, "linkCastItemInfo");
                vh.getClass();
                vh.b.setText(linkCastItemInfo.LIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(vh.itemView, new ACListenerS40S0100000_2(vh, 477));
            }
        });
        getShelfDisplayViewModel().e.observe(this, new AObjectS167S0100000_30(this, 65));
    }

    public final void setRootView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.rootView = view;
    }

    public final void setShelfDisplayAdapter(C849740XEz c849740XEz) {
        Intrinsics.checkNotNullParameter(c849740XEz, "<set-?>");
        this.shelfDisplayAdapter = c849740XEz;
    }

    public final void setTopView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.topView = view;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.dismissAllowingStateLoss();
        C1774606qT.LIZIZ().LIZLLL();
        C07F3.LIZLLL().LJFF();
    }

    public final void show(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        show(supportFragmentManager, "CommonShelfDisplayDialog");
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initDialog();
        getShelfDisplayViewModel().initData();
        initView();
        C1473370oKq.LIZIZ(PerformanceScene.SHELF_DIALOG).LJIIL(null, "view_created");
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (isAdded() || manager.findFragmentByTag(str) != null) {
            return;
        }
        C1774606qT.LIZIZ().LIZ();
        C07F3.LIZLLL().LIZ();
        FragmentTransaction fragmentTransactionBeginTransaction = manager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.add(this, str);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3f83, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        setRootView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        setTopView(inflateTopView(getRootView()));
        return getRootView();
    }
}
