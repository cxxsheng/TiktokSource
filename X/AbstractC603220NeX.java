package X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.host.api.contact.IECContactService;
import com.bytedance.android.ec.hybrid.list.BGFilterUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.tabkit.DeviceUtil;
import com.bytedance.android.shopping.store.tabkit.TabKitAbilityConfig;
import com.bytedance.android.shopping.store.tabkit.TabKitPresenter;
import com.bytedance.android.shopping.store.tabkit.brandmall.TabkitPrefetchJobKey;
import com.bytedance.android.shopping.store.tabkit.container.ABSTabkitBottomSheetFragment;
import com.bytedance.android.shopping.store.tabkit.container.TabKitActivity;
import com.bytedance.android.shopping.store.tabkit.container.TabKitBottomSheetFragment;
import com.bytedance.android.shopping.store.tabkit.container.TabKitCompactActivity;
import com.bytedance.android.shopping.store.tabkit.container.TabKitDialogFragment;
import com.bytedance.android.shopping.store.tabkit.debug.TabKitDebugger;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitFirstFramePref;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitFramePref;
import com.bytedance.android.shopping.store.tabkit.router.TabKitRouterParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import defpackage.v2;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NeX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC603220NeX extends Fragment implements QViewModelOwner, InterfaceC603750NfO, SceneInterface {
    public static final /* synthetic */ int g = 0;
    public C603250Nea c;
    public Window d;
    public final TabKitPresenter e = new TabKitPresenter(this);
    public float f = 1.0f;

    public String getSceneFullName() {
        return "com/bytedance/android/shopping/store/tabkit/TabKitFragment";
    }

    public String getSceneSimpleName() {
        return "TabKitFragment";
    }

    public Integer xE() {
        return null;
    }

    @Override // X.InterfaceC603750NfO
    public final TabKitPresenter g5() {
        return this.e;
    }

    @Override // X.InterfaceC603750NfO
    public final C603250Nea uH() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    public void uV() {
        this.e.LLJJJ(2L);
    }

    @Override // X.InterfaceC603750NfO
    public final void od() {
        ABSTabkitBottomSheetFragment aBSTabkitBottomSheetFragment;
        Fragment parentFragment = getParentFragment();
        if ((parentFragment instanceof TabKitBottomSheetFragment) && (aBSTabkitBottomSheetFragment = (ABSTabkitBottomSheetFragment) parentFragment) != null) {
            aBSTabkitBottomSheetFragment.setEnablePullDownClose(false);
        }
    }

    @Override // X.InterfaceC603750NfO
    public final void xg() {
        ABSTabkitBottomSheetFragment aBSTabkitBottomSheetFragment;
        Fragment parentFragment = getParentFragment();
        if ((parentFragment instanceof TabKitBottomSheetFragment) && (aBSTabkitBottomSheetFragment = (ABSTabkitBottomSheetFragment) parentFragment) != null) {
            aBSTabkitBottomSheetFragment.setEnablePullUpExpand(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.e.unbind();
        Configuration configuration = getResources().getConfiguration();
        configuration.fontScale = this.f;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(requireActivity().getResources(), configuration, requireActivity().getResources().getDisplayMetrics());
    }

    @Override // X.InterfaceC603750NfO
    public void finish() {
        if (!(getActivity() instanceof TabKitActivity) && !(getActivity() instanceof TabKitCompactActivity)) {
            if (getParentFragment() instanceof TabKitBottomSheetFragment) {
                Fragment parentFragment = getParentFragment();
                Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.bytedance.android.shopping.store.tabkit.container.TabKitBottomSheetFragment");
                ((DialogFragment) parentFragment).dismissAllowingStateLoss();
                return;
            } else {
                if (!(getParentFragment() instanceof TabKitDialogFragment)) {
                    return;
                }
                Fragment parentFragment2 = getParentFragment();
                Intrinsics.checkNotNull(parentFragment2, "null cannot be cast to non-null type com.bytedance.android.shopping.store.tabkit.container.TabKitDialogFragment");
                ((DialogFragment) parentFragment2).dismissAllowingStateLoss();
                return;
            }
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        activity.finish();
    }

    @Override // X.InterfaceC603750NfO
    public final void Oe(boolean z) {
        Window window = this.d;
        if (window != null) {
            C2186791AbS.LIZ(window, z);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        TabKitRouterParams tabKitRouterParams;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        C603250Nea c603250Nea = (C603250Nea) new ViewModelProvider(this, getFactory()).get(C603250Nea.class);
        this.c = c603250Nea;
        if (c603250Nea != null) {
            Bundle arguments = getArguments();
            Serializable serializable = null;
            if (arguments != null) {
                serializable = arguments.getSerializable("tabkit_router_params");
            }
            if (!(serializable instanceof TabKitRouterParams) || (tabKitRouterParams = (TabKitRouterParams) serializable) == null) {
                tabKitRouterParams = new TabKitRouterParams();
            }
            c603250Nea.e = tabKitRouterParams;
            boolean z = false;
            if (arguments != null) {
                z = arguments.getBoolean("tabkit_lite_page", false);
            }
            c603250Nea.M = z;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Serializable serializable;
        Serializable serializable2;
        Long l;
        super.onCreate(bundle);
        C603250Nea c603250Nea = this.c;
        if (c603250Nea != null) {
            Bundle arguments = getArguments();
            TabkitPrefetchJobKey tabkitPrefetchJobKey = null;
            if (arguments != null) {
                serializable = arguments.getSerializable("tabkit_monitor");
            } else {
                serializable = null;
            }
            if ((serializable instanceof Long) && (l = (Long) serializable) != null) {
                long jLongValue = l.longValue();
                c603250Nea.E = Long.valueOf(jLongValue);
                TabkitFirstFramePref tabkitFirstFramePrefLIZ = C603240NeZ.LIZ(jLongValue);
                if (tabkitFirstFramePrefLIZ != null) {
                    C603290Nee c603290Nee = new C603290Nee(c603250Nea, tabkitFirstFramePrefLIZ);
                    c603250Nea.D = c603290Nee;
                    TabkitFirstFramePref tabkitFirstFramePref = c603290Nee.LIZIZ;
                    if (tabkitFirstFramePref != null) {
                        TabkitFramePref.recordTime$default(tabkitFirstFramePref, "t_page_init_end", null, 2, null);
                    }
                }
            }
            c603250Nea.B = new TabKitAbilityConfig(c603250Nea.hl1());
            if (arguments != null) {
                serializable2 = arguments.getSerializable("tabkit_prefetch");
            } else {
                serializable2 = null;
            }
            if (serializable2 instanceof TabkitPrefetchJobKey) {
                tabkitPrefetchJobKey = (TabkitPrefetchJobKey) serializable2;
            }
            c603250Nea.F = tabkitPrefetchJobKey;
        }
        TabKitDebugger.LIZIZ(getContext(), getArguments());
        Configuration configuration = getResources().getConfiguration();
        this.f = configuration.fontScale;
        configuration.fontScale = C0NV7.LIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(requireActivity().getResources(), configuration, requireActivity().getResources().getDisplayMetrics());
    }

    @Override // X.InterfaceC603750NfO
    public final void a2(int i, boolean z) {
        ABSTabkitBottomSheetFragment aBSTabkitBottomSheetFragment;
        Fragment parentFragment = getParentFragment();
        if ((parentFragment instanceof TabKitBottomSheetFragment) && (aBSTabkitBottomSheetFragment = (ABSTabkitBottomSheetFragment) parentFragment) != null) {
            if (i == 1) {
                aBSTabkitBottomSheetFragment.setScreenStatus(1);
            } else {
                aBSTabkitBottomSheetFragment.setScreenStatus(2);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        TabKitRouterParams tabKitRouterParamsHl1;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.e.bind(null, view, null);
        C603250Nea c603250Nea = this.c;
        if (c603250Nea != null && (tabKitRouterParamsHl1 = c603250Nea.hl1()) != null && tabKitRouterParamsHl1.getEnableGrey()) {
            BGFilterUtil.INSTANCE.setupOneKeyGrey(getView());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        TabKitPresenter tabKitPresenter = this.e;
        IECContactService iECContactService = tabKitPresenter.D;
        if (iECContactService != null) {
            Context context = tabKitPresenter.getView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iECContactService.onActivityResult(i, i2, intent, context);
        }
        SceneContextTracker.pop(zPush);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.04Cz, android.view.View, android.view.ViewGroup] */
    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        TabKitRouterParams tabKitRouterParamsHl1;
        TabKitRouterParams tabKitRouterParamsHl12;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C603250Nea c603250Nea = this.c;
        if (c603250Nea != null) {
            c603250Nea.I.clear();
        }
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        boolean z = false;
        View view = companion.get(contextRequireContext).getView(R.layout.__res_0x7f0d0edb, viewGroup, false);
        final Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ?? r2 = new FrameLayout(context) { // from class: X.04Cz
            public boolean a;
            public float b;

            public final boolean getEnablePadAdapter() {
                return this.a;
            }

            public final float getRatio() {
                return this.b;
            }

            private final boolean get_enablePadAdapter() {
                if (((Boolean) DeviceUtil.LIZ.getValue()).booleanValue() && this.a) {
                    return true;
                }
                return false;
            }

            public final void setEnablePadAdapter(boolean z2) {
                this.a = z2;
            }

            public final void setRatio(float f) {
                this.b = f;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
                this.a = true;
                this.b = 0.47368422f;
                setBackgroundColor(-1);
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
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.tab1.v.PadAdapterFrameLayout", "com_bytedance_android_shopping_store_tabkit_view_PadAdapterFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.widget.FrameLayout, android.view.View
            public final void onMeasure(int i, int i2) {
                if (get_enablePadAdapter()) {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i2);
                    float f = size2;
                    float f2 = size / f;
                    float f3 = this.b;
                    if (f2 > f3) {
                        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) (f * f3), View.MeasureSpec.getMode(i)), i2);
                    } else {
                        super.onMeasure(i, i2);
                    }
                    setMeasuredDimension(size, size2);
                    return;
                }
                super.onMeasure(i, i2);
            }

            @Override // android.view.ViewGroup
            public final void addView(View view2, int i, ViewGroup.LayoutParams layoutParams) {
                FrameLayout.LayoutParams layoutParams2;
                if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
                    layoutParams2.gravity = 17;
                }
                super.addView(view2, i, layoutParams);
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, new ViewGroup.LayoutParams(-1, -1));
        C603250Nea c603250Nea2 = this.c;
        if (c603250Nea2 != null && (tabKitRouterParamsHl12 = c603250Nea2.hl1()) != null && tabKitRouterParamsHl12.getEnablePadAdapter()) {
            z = true;
        }
        r2.setEnablePadAdapter(z);
        C603250Nea c603250Nea3 = this.c;
        if (c603250Nea3 != null && (tabKitRouterParamsHl1 = c603250Nea3.hl1()) != null) {
            r2.setRatio(tabKitRouterParamsHl1.getPadRatio());
        }
        r2.addView(view);
        return r2;
    }
}
