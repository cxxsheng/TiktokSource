package X;

import X.C0GON;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.im.infra.view.MaxHeightRecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.view.widget.ViewPagerBottomSheetBehavior;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.0GS4, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GS4 extends UIScene<C0GON, C1244004n5> {
    public ViewGroup a;
    public View b;
    public View c;
    public MaxHeightRecyclerView d;
    public GridLayoutManager e;
    public View f;
    public ViewGroup g;
    public C0GS0 h;
    public Integer i;
    public ViewPagerBottomSheetBehavior<?> j;

    public final void LLJJIJIIJIL() {
        View view = this.f;
        ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dismissBtn");
            view = null;
        }
        view.setAlpha(0.0f);
        ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior2 = this.j;
        if (viewPagerBottomSheetBehavior2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelBehavior");
        } else {
            viewPagerBottomSheetBehavior = viewPagerBottomSheetBehavior2;
        }
        viewPagerBottomSheetBehavior.setState(5);
        getUiActions().LIZ.invoke();
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0GS2] */
    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.roa);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.f = viewRequireViewById;
        ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById, new ACListenerS40S0100000_2(this, 3740));
        View viewRequireViewById2 = requireViewById(R.id.rob);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewRequireViewById2;
        this.g = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            viewGroup = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS40S0100000_2(viewGroup, 3739));
        View viewRequireViewById3 = requireViewById(R.id.ilh);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.b = viewRequireViewById3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById3, new ACListenerS40S0100000_2(this, 3741));
        View viewRequireViewById4 = requireViewById(R.id._2r8_res_0x7f0abae8);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.c = viewRequireViewById4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById4, new ACListenerS16S0200000_2(viewRequireViewById4, this, 970));
        View viewRequireViewById5 = requireViewById(R.id.ucq);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        this.d = (MaxHeightRecyclerView) viewRequireViewById5;
        this.h = new C0GS0(new InterfaceC1750106mW() { // from class: X.0GS2
            @Override // X.InterfaceC1750106mW
            public final void onClick(int i) {
                this.LIZ.i = Integer.valueOf(i);
            }
        });
        MaxHeightRecyclerView maxHeightRecyclerView = this.d;
        if (maxHeightRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            maxHeightRecyclerView = null;
        }
        maxHeightRecyclerView.setAdapter(this.h);
        this.e = new GridLayoutManager(requireSceneContext(), 5);
        MaxHeightRecyclerView maxHeightRecyclerView2 = this.d;
        if (maxHeightRecyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            maxHeightRecyclerView2 = null;
        }
        GridLayoutManager gridLayoutManager = this.e;
        if (gridLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerViewLayoutManager");
            gridLayoutManager = null;
        }
        maxHeightRecyclerView2.setLayoutManager(gridLayoutManager);
        MaxHeightRecyclerView maxHeightRecyclerView3 = this.d;
        if (maxHeightRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            maxHeightRecyclerView3 = null;
        }
        ViewGroup viewGroup2 = this.g;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            viewGroup2 = null;
        }
        Context context = viewGroup2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iLIZ = C427150GiE.LIZ(58.0d);
        Object systemService = context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
        maxHeightRecyclerView3.setMaxHeight((displayMetrics.widthPixels - iLIZ) / 5);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.lora.duet.MultiLoraDuetPanelScene$initObservers$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0GON) obj).LIZ;
            }
        }, null, new ALambdaS893S0100000_9(this, 398), 2, null);
        ViewGroup viewGroup3 = this.g;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            viewGroup3 = null;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup3.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        ((CoordinatorLayout.LayoutParams) layoutParams).setBehavior(new ViewPagerBottomSheetBehavior(requireActivity()));
        ViewGroup viewGroup4 = this.g;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            viewGroup4 = null;
        }
        ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehaviorFrom = ViewPagerBottomSheetBehavior.from(viewGroup4);
        Intrinsics.checkNotNullExpressionValue(viewPagerBottomSheetBehaviorFrom, "from(...)");
        this.j = viewPagerBottomSheetBehaviorFrom;
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = -1.0f;
        ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior2 = this.j;
        if (viewPagerBottomSheetBehavior2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelBehavior");
        } else {
            viewPagerBottomSheetBehavior = viewPagerBottomSheetBehavior2;
        }
        viewPagerBottomSheetBehavior.setBottomSheetCallback(new AbstractC2260801DUd() { // from class: X.0GS5
            @Override // X.AbstractC2260801DUd
            public final void LIZJ(View bottomSheet, int i) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i != 4) {
                    if (i == 5) {
                        this.LIZ.LLJJIJIIJIL();
                        return;
                    }
                    return;
                }
                this.LIZ.LLJJIJIIJIL();
            }

            @Override // X.AbstractC2260801DUd
            public final void LIZIZ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                Ref.FloatRef floatRef2 = floatRef;
                if (floatRef2.element == -1.0f) {
                    floatRef2.element = f;
                    return;
                }
                ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior3 = this.LIZ.j;
                if (viewPagerBottomSheetBehavior3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("panelBehavior");
                    viewPagerBottomSheetBehavior3 = null;
                }
                if (viewPagerBottomSheetBehavior3.getState() != 2 || f >= floatRef.element) {
                    return;
                }
                this.LIZ.LLJJIJIIJIL();
            }
        });
        viewPagerBottomSheetBehavior.setHideable(true);
        viewPagerBottomSheetBehavior.setState(5);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = getView();
        if (view2 != null) {
            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0GS6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior = this.a.j;
                    if (viewPagerBottomSheetBehavior == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("panelBehavior");
                        viewPagerBottomSheetBehavior = null;
                    }
                    viewPagerBottomSheetBehavior.setState(3);
                }
            });
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e4b, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.a = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return viewGroup;
    }
}
