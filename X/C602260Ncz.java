package X;

import Y.AObjectS152S0100000_14;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.shopping.store.home.event.ChangeStateType;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.android.shopping.store.home.view.TopSheetLayout;
import com.bytedance.android.shopping.store.tabkit.container.TabKitBottomSheetBehavior;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.android.shopping.store.viewmodel.ShopStatus;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ncz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C602260Ncz extends ECShopBasePresenter implements InterfaceC602180Ncr {
    public TabKitBottomSheetBehavior<View> r;
    public TopSheetLayout s;

    /* renamed from: t, reason: collision with root package name */
    public Integer f1871t;
    public boolean u;
    public boolean v;
    public final C602230Ncw w;
    public final C602300Nd3 x;
    public final C602320Nd5 y;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        ECStoreViewModel eCStoreViewModelD0 = d0();
        eCStoreViewModelD0.getClass();
        ((ArrayList) eCStoreViewModelD0.U4).remove(this);
    }

    @Override // X.InterfaceC602180Ncr
    public final void LLILII(C602230Ncw headerStateEvent) {
        Intrinsics.checkNotNullParameter(headerStateEvent, "headerStateEvent");
        Q0(headerStateEvent);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Nd3] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Nd5] */
    public C602260Ncz(Fragment fragment) {
        super(fragment);
        this.w = new C602230Ncw(0, ChangeStateType.HAND);
        this.x = new InterfaceC602790Ndq() { // from class: X.0Nd3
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
        this.y = new InterfaceC602350Nd8() { // from class: X.0Nd5
            @Override // X.InterfaceC602350Nd8
            public final void onScrollStateChanged(int i) {
                this.LIZ.d0().p4.setValue(Integer.valueOf(i));
            }
        };
    }

    @Override // X.InterfaceC602180Ncr
    public final void LLZILL(C602170Ncq changeStateEvent) {
        Intrinsics.checkNotNullParameter(changeStateEvent, "changeStateEvent");
        ShopStatus shopStatus = changeStateEvent.LIZJ;
        if (shopStatus != null) {
            R0(shopStatus);
        } else {
            M0(changeStateEvent.LIZ);
        }
    }

    public final void M0(int i) {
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
            this.f1871t = Integer.valueOf(i);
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

    public final void Q0(C602230Ncw c602230Ncw) {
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
                M0(3);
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

    public final void R0(ShopStatus shopStatus) {
        TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior = null;
        if (shopStatus == ShopStatus.NORMAL) {
            M0(3);
            TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior2 = this.r;
            if (tabKitBottomSheetBehavior2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("behavior");
            } else {
                tabKitBottomSheetBehavior = tabKitBottomSheetBehavior2;
            }
            tabKitBottomSheetBehavior.f = false;
            return;
        }
        if (shopStatus.getValue() >= ShopStatus.PREVIEW_COLLAPSE.getValue() && shopStatus.getValue() <= ShopStatus.HIDE.getValue()) {
            M0(shopStatus.getValue());
        } else {
            ILogger.DefaultImpls.w$default(ECLogService.INSTANCE.tag("shop_frame"), "updateShopStatus, ignore", null, 2, null);
        }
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
            d0().V1.setValue(ShopStatus.PREVIEW_EXPANDED);
        } else {
            TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior5 = this.r;
            if (tabKitBottomSheetBehavior5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("behavior");
                tabKitBottomSheetBehavior5 = null;
            }
            tabKitBottomSheetBehavior5.setState(3);
            d0().Hl1(1.0f);
            d0().P.setValue(3);
            d0().V1.setValue(ShopStatus.NORMAL);
        }
        TabKitBottomSheetBehavior<View> tabKitBottomSheetBehavior6 = this.r;
        if (tabKitBottomSheetBehavior6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("behavior");
        } else {
            tabKitBottomSheetBehavior = tabKitBottomSheetBehavior6;
        }
        InterfaceC618860O8z interfaceC618860O8z = new InterfaceC618860O8z() { // from class: X.0Nd0
            @Override // X.InterfaceC618860O8z
            public final void LIZ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x009d  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00cd  */
            @Override // X.InterfaceC618860O8z
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onStateChanged(android.view.View r8, int r9) {
                /*
                    Method dump skipped, instructions count: 314
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C602270Nd0.onStateChanged(android.view.View, int):void");
            }

            @Override // X.InterfaceC618860O8z
            public final void LIZIZ(float f, int i, int i2, int i3, View bottomSheet) {
                int i4;
                boolean z;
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
                } else {
                    tabKitBottomSheetBehavior8 = tabKitBottomSheetBehavior9;
                }
                eCStoreViewModelD02.L1 = tabKitBottomSheetBehavior8.h;
                this.LIZ.d0().Hl1(f);
                this.LIZ.d0().x1.setValue(Integer.valueOf(i));
                this.LIZ.d0().P.setValue(Integer.valueOf(i3));
                ECStoreViewModel eCStoreViewModelD03 = this.LIZ.d0();
                if (i3 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                eCStoreViewModelD03.G2 = z;
                if (i3 == 1) {
                    this.LIZ.d0().xl1();
                }
            }
        };
        tabKitBottomSheetBehavior.getClass();
        tabKitBottomSheetBehavior.D.add(interfaceC618860O8z);
        d0().f7288m.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 370), false);
        d0().C.LIZIZ(getQContext().lifecycleOwner(), new AObjectS152S0100000_14(this, 371), false);
        d0().G.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 372), false);
        d0().z.LIZIZ(getQContext().lifecycleOwner(), new AObjectS152S0100000_14(this, 373), false);
        d0().A.LIZIZ(getQContext().lifecycleOwner(), new AObjectS152S0100000_14(this, 374), false);
        d0().F.LIZIZ(i0(), new AObjectS152S0100000_14(this, 375), false);
        ECStoreViewModel eCStoreViewModelD0 = d0();
        eCStoreViewModelD0.getClass();
        ((ArrayList) eCStoreViewModelD0.U4).add(this);
        d0().C1.LIZIZ(i0(), new AObjectS152S0100000_14(this, 376), false);
    }
}
