package X;

import Y.AObjectS152S0100000_14;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.store.home.entity.Module;
import com.bytedance.android.shopping.store.home.event.ChangeStateType;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.android.shopping.store.home.view.TopSheetLayout;
import com.bytedance.android.shopping.store.tabkit.container.TabKitBottomSheetBehavior;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0Ncy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C602250Ncy extends ECShopBasePresenter implements InterfaceC602180Ncr {
    public TabKitBottomSheetBehavior<View> r;
    public TopSheetLayout s;

    /* renamed from: t, reason: collision with root package name */
    public Integer f1870t;
    public boolean u;
    public boolean v;
    public final C602230Ncw w;
    public final C602290Nd2 x;
    public final C602310Nd4 y;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        ECStoreViewModel eCStoreViewModelD0 = d0();
        eCStoreViewModelD0.getClass();
        ((ArrayList) eCStoreViewModelD0.U4).remove(this);
    }

    public final int Q0() {
        QContext qContext = getQContext();
        Activity activityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
        Context context = null;
        if (!(activityFindFragmentActivity instanceof FragmentActivity) || activityFindFragmentActivity == null) {
            Context context2 = qContext.context();
            if (context2 instanceof FragmentActivity) {
                context = context2;
            }
            activityFindFragmentActivity = (Activity) context;
        }
        return ScreenUtils.getNavigationBarBgHeight(activityFindFragmentActivity);
    }

    @Override // X.InterfaceC602180Ncr
    public final void LLILII(C602230Ncw headerStateEvent) {
        Intrinsics.checkNotNullParameter(headerStateEvent, "headerStateEvent");
        U0(headerStateEvent);
    }

    @Override // X.InterfaceC602180Ncr
    public final void LLZILL(C602170Ncq changeStateEvent) {
        Intrinsics.checkNotNullParameter(changeStateEvent, "changeStateEvent");
        S0(changeStateEvent.LIZ);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Nd2] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Nd4] */
    public C602250Ncy(Fragment fragment) {
        super(fragment);
        this.w = new C602230Ncw(0, ChangeStateType.HAND);
        this.x = new InterfaceC602790Ndq() { // from class: X.0Nd2
            @Override // X.InterfaceC602790Ndq
            public final void LIZ(View sheetView) {
                Intrinsics.checkNotNullParameter(sheetView, "sheetView");
            }

            @Override // X.InterfaceC602790Ndq
            public final void LIZIZ(float f, boolean z) {
                ECStoreViewModel eCStoreViewModelD0 = this.LIZ.d0();
                eCStoreViewModelD0.P1 = z;
                eCStoreViewModelD0.y1.setValue(Float.valueOf(f));
                if (z) {
                    this.LIZ.d0().xl1();
                }
            }
        };
        this.y = new InterfaceC602350Nd8() { // from class: X.0Nd4
            @Override // X.InterfaceC602350Nd8
            public final void onScrollStateChanged(int i) {
                this.LIZ.d0().p4.setValue(Integer.valueOf(i));
            }
        };
    }

    public final int R0(int i) {
        return PluginResourcesKt.pluginContext(getQContext().context(), true).getResources().getDimensionPixelOffset(i);
    }

    public static int M0(C0NXQ c0nxq) {
        int intOrNull;
        Map<String, String> moduleExtra;
        String str;
        Module module = c0nxq.LJIIJJI;
        if (module == null || (moduleExtra = module.getModuleExtra()) == null || (str = moduleExtra.get("module_height")) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null) {
            intOrNull = 104;
        }
        return C357840Dtj.LIZIZ(intOrNull);
    }

    public final void S0(int i) {
        TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior = null;
        if (d0().f7285O == 0) {
            TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior2 = this.r;
            if (tabKitBottomSheetBehavior2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("behavior");
                tabKitBottomSheetBehavior2 = null;
            }
            if (tabKitBottomSheetBehavior2.a == i) {
                d0().f7285O = 1;
                return;
            }
            TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior3 = this.r;
            if (tabKitBottomSheetBehavior3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("behavior");
            } else {
                tabKitBottomSheetBehavior = tabKitBottomSheetBehavior3;
            }
            tabKitBottomSheetBehavior.setState(i);
            this.f1870t = Integer.valueOf(i);
            return;
        }
        TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior4 = this.r;
        if (tabKitBottomSheetBehavior4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("behavior");
        } else {
            tabKitBottomSheetBehavior = tabKitBottomSheetBehavior4;
        }
        tabKitBottomSheetBehavior.setState(i);
    }

    public final void U0(C602230Ncw c602230Ncw) {
        int i = c602230Ncw.LIZ;
        TopSheetLayout topSheetLayout = null;
        if (i != 0) {
            boolean z = true;
            if (i == 1) {
                if (Intrinsics.areEqual(d0().C1.getValue(), 1.0f)) {
                    TopSheetLayout topSheetLayout2 = this.s;
                    if (topSheetLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("topSheetLayout");
                    } else {
                        topSheetLayout = topSheetLayout2;
                    }
                    if (c602230Ncw.LIZIZ != ChangeStateType.HAND) {
                        z = false;
                    }
                    topSheetLayout.LIZ(z);
                    return;
                }
                S0(3);
                this.v = true;
                return;
            }
            return;
        }
        TopSheetLayout topSheetLayout3 = this.s;
        if (topSheetLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topSheetLayout");
        } else {
            topSheetLayout = topSheetLayout3;
        }
        topSheetLayout.LJII();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.g80);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TopSheetLayout topSheetLayout = (TopSheetLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.s = topSheetLayout;
        TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior = null;
        if (topSheetLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topSheetLayout");
            topSheetLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = topSheetLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
        Intrinsics.checkNotNull(behavior, "null cannot be cast to non-null type com.bytedance.android.shopping.store.tabkit.container.TabKitBottomSheetBehavior<android.view.View>");
        this.r = (TabKitBottomSheetBehavior) behavior;
        TopSheetLayout topSheetLayout2 = this.s;
        if (topSheetLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topSheetLayout");
            topSheetLayout2 = null;
        }
        topSheetLayout2.setOnTopSheetOffsetChangeListener(this.x);
        TopSheetLayout topSheetLayout3 = this.s;
        if (topSheetLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topSheetLayout");
            topSheetLayout3 = null;
        }
        topSheetLayout3.setScrollListener(this.y);
        TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior2 = this.r;
        if (tabKitBottomSheetBehavior2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("behavior");
            tabKitBottomSheetBehavior2 = null;
        }
        tabKitBottomSheetBehavior2.setHideable(true);
        TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior3 = this.r;
        if (tabKitBottomSheetBehavior3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("behavior");
            tabKitBottomSheetBehavior3 = null;
        }
        tabKitBottomSheetBehavior3.j = true;
        if (d0().i) {
            TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior4 = this.r;
            if (tabKitBottomSheetBehavior4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("behavior");
                tabKitBottomSheetBehavior4 = null;
            }
            tabKitBottomSheetBehavior4.setState(4);
            d0().Hl1(0.0f);
            d0().P.setValue(4);
        } else {
            TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior5 = this.r;
            if (tabKitBottomSheetBehavior5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("behavior");
                tabKitBottomSheetBehavior5 = null;
            }
            tabKitBottomSheetBehavior5.setState(3);
            d0().Hl1(1.0f);
            d0().P.setValue(3);
        }
        TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior6 = this.r;
        if (tabKitBottomSheetBehavior6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("behavior");
        } else {
            tabKitBottomSheetBehavior = tabKitBottomSheetBehavior6;
        }
        InterfaceC618860O8z interfaceC618860O8z = new InterfaceC618860O8z() { // from class: X.0Nd1
            @Override // X.InterfaceC618860O8z
            public final void LIZ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // X.InterfaceC618860O8z
            public final void onStateChanged(View bottomSheet, int i) {
                float f;
                Integer num;
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                TopSheetLayout topSheetLayout4 = null;
                if (i != 3) {
                    if (i == 4) {
                        TopSheetLayout topSheetLayout5 = this.LIZ.s;
                        if (topSheetLayout5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("topSheetLayout");
                        } else {
                            topSheetLayout4 = topSheetLayout5;
                        }
                        topSheetLayout4.setEnableSheetScroll(false);
                    }
                } else {
                    TopSheetLayout topSheetLayout6 = this.LIZ.s;
                    if (topSheetLayout6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("topSheetLayout");
                    } else {
                        topSheetLayout4 = topSheetLayout6;
                    }
                    topSheetLayout4.setEnableSheetScroll(true);
                }
                if (this.LIZ.d0().f7285O == 0 && (num = this.LIZ.f1870t) != null && i == num.intValue()) {
                    this.LIZ.d0().f7285O = 1;
                }
                this.LIZ.d0().P.setValue(Integer.valueOf(i));
                if (i != 3) {
                    if (i == 4) {
                        f = 0.0f;
                    } else {
                        return;
                    }
                } else {
                    f = 1.0f;
                }
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ECStoreInteractionPresenter");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStateChanged try update factor, newFactor=");
                sb.append(f);
                sb.append(", currentFactor=");
                sb.append(this.LIZ.d0().C1.getValue());
                eCLoggerTag.d(StringBuilderCache.release(sb));
                if (!Intrinsics.areEqual(f, this.LIZ.d0().C1.getValue())) {
                    this.LIZ.d0().Hl1(f);
                }
            }

            @Override // X.InterfaceC618860O8z
            public final void LIZIZ(float f, int i, int i2, int i3, View bottomSheet) {
                int i4;
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("上滑动距离");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSlide:");
                sb.append(i);
                sb.append(",slideOffset:");
                sb.append(f);
                sb.append(", slideByAuto:");
                TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior7 = this.LIZ.r;
                TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior8 = null;
                if (tabKitBottomSheetBehavior7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("behavior");
                    tabKitBottomSheetBehavior7 = null;
                }
                sb.append(tabKitBottomSheetBehavior7.h);
                eCLoggerTag.d(StringBuilderCache.release(sb));
                ECStoreViewModel eCStoreViewModelD0 = this.LIZ.d0();
                if (i2 > 0) {
                    i4 = 1;
                } else {
                    i4 = -1;
                }
                eCStoreViewModelD0.H1 = i4;
                ECStoreViewModel eCStoreViewModelD02 = this.LIZ.d0();
                TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior9 = this.LIZ.r;
                if (tabKitBottomSheetBehavior9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("behavior");
                    tabKitBottomSheetBehavior9 = null;
                }
                eCStoreViewModelD02.L1 = tabKitBottomSheetBehavior9.h;
                this.LIZ.d0().Hl1(f);
                this.LIZ.d0().x1.setValue(Integer.valueOf(i));
                TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior10 = this.LIZ.r;
                if (tabKitBottomSheetBehavior10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("behavior");
                } else {
                    tabKitBottomSheetBehavior8 = tabKitBottomSheetBehavior10;
                }
                tabKitBottomSheetBehavior8.setState(i3);
                if (i3 == 1) {
                    this.LIZ.d0().xl1();
                }
            }
        };
        tabKitBottomSheetBehavior.getClass();
        tabKitBottomSheetBehavior.D.add(interfaceC618860O8z);
        d0().f7288m.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 92), false);
        d0().C.LIZIZ(getQContext().lifecycleOwner(), new AObjectS152S0100000_14(this, 93), false);
        d0().G.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 94), false);
        d0().z.LIZIZ(getQContext().lifecycleOwner(), new AObjectS152S0100000_14(this, 95), false);
        d0().A.LIZIZ(getQContext().lifecycleOwner(), new AObjectS152S0100000_14(this, 96), false);
        d0().F.LIZIZ(i0(), new AObjectS152S0100000_14(this, 97), false);
        ECStoreViewModel eCStoreViewModelD0 = d0();
        eCStoreViewModelD0.getClass();
        ((ArrayList) eCStoreViewModelD0.U4).add(this);
        d0().C1.LIZIZ(i0(), new AObjectS152S0100000_14(this, 98), false);
    }
}
