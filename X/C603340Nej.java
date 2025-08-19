package X;

import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.core.widget.StatusView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.tabkit.DeviceUtil;
import com.bytedance.android.shopping.store.tabkit.anniex.component.TabHybridComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603340Nej extends FrameLayout {
    public C603350Nek a;
    public FrameLayout b;
    public boolean c;
    public StatusView d;
    public C601500Nbl e;
    public final Lazy f;

    public final boolean getShowTitle() {
        return this.c;
    }

    public final StatusView getStatusView() {
        return this.d;
    }

    public final C603350Nek getTabFragment() {
        return this.a;
    }

    public final FrameLayout getTitleContainer() {
        return this.b;
    }

    private final C603250Nea getTabKitViewModel() {
        C603350Nek c603350Nek = this.a;
        if (c603350Nek != null) {
            return c603350Nek.uH();
        }
        return null;
    }

    public final TabHybridComponent getComponent() {
        C603350Nek c603350Nek = this.a;
        if (c603350Nek != null) {
            return c603350Nek.f;
        }
        return null;
    }

    public final int getStatusBarHeight() {
        return ((Number) this.f.getValue()).intValue();
    }

    public final C603390Neo getTab() {
        C603350Nek c603350Nek = this.a;
        if (c603350Nek != null) {
            return c603350Nek.vV();
        }
        return null;
    }

    public final void LIZ() {
        LifecycleOwner viewLifecycleOwner;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        MutableLiveData<C598070NRa> mutableLiveData3;
        MutableLiveData<Float> mutableLiveData4;
        C603350Nek c603350Nek = this.a;
        if (c603350Nek != null && (viewLifecycleOwner = c603350Nek.getViewLifecycleOwner()) != null) {
            C603250Nea tabKitViewModel = getTabKitViewModel();
            if (tabKitViewModel != null && (mutableLiveData4 = tabKitViewModel.f) != null) {
                mutableLiveData4.observe(viewLifecycleOwner, new AObjectS152S0100000_14(this, 265));
            }
            C603250Nea tabKitViewModel2 = getTabKitViewModel();
            if (tabKitViewModel2 != null && (mutableLiveData3 = tabKitViewModel2.k) != null) {
                mutableLiveData3.observe(viewLifecycleOwner, new AObjectS152S0100000_14(this, 266));
            }
            C603250Nea tabKitViewModel3 = getTabKitViewModel();
            if (tabKitViewModel3 != null && (mutableLiveData2 = tabKitViewModel3.a) != null) {
                mutableLiveData2.observe(viewLifecycleOwner, new AObjectS152S0100000_14(this, 267));
            }
            C603250Nea tabKitViewModel4 = getTabKitViewModel();
            if (tabKitViewModel4 != null && (mutableLiveData = tabKitViewModel4.y) != null) {
                mutableLiveData.observe(viewLifecycleOwner, new AObjectS152S0100000_14(this, 268));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            r9 = this;
            X.0Nea r7 = r9.getTabKitViewModel()
            if (r7 != 0) goto L7
            return
        L7:
            X.0Nek r4 = r9.a
            if (r4 != 0) goto Lc
            return
        Lc:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r7.y
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto Lcf
            X.0Neo r0 = r9.getTab()
            r2 = 0
            if (r0 == 0) goto Lcc
            X.0Nf8 r1 = r0.LJIILL()
            if (r1 == 0) goto Lcc
            X.0Nea r0 = r9.getTabKitViewModel()
            X.0Nf7 r5 = com.bytedance.android.shopping.store.tabkit.ExtensionsKt.LJIILL(r1, r0)
        L2f:
            X.0Nbl r0 = r9.e
            if (r0 == 0) goto L36
            r0.setTabBarStyleConfig(r5)
        L36:
            X.0Nbl r1 = r9.e
            if (r1 == 0) goto L41
            boolean r0 = r7.isFullScreen()
            r1.setFullScreenState(r0)
        L41:
            if (r5 == 0) goto Lc9
            java.lang.Integer r8 = r5.LIZJ()
        L47:
            r3 = 0
            if (r8 == 0) goto Lc1
            int r1 = r8.intValue()
            r0 = 2
            if (r1 != r0) goto Lb2
            android.widget.FrameLayout r0 = r9.b
            if (r0 == 0) goto L58
            com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.gone(r0)
        L58:
            java.util.HashMap<X.0Neo, X.0Nfu> r1 = r7.u
            X.0Neo r0 = r9.getTab()
            java.lang.Object r1 = r1.get(r0)
            X.0Nfu r1 = (X.C604070Nfu) r1
            boolean r0 = r7.isFullScreen()
            if (r0 != 0) goto Lab
            if (r1 == 0) goto Lb0
            java.lang.Boolean r1 = r1.LIZ
        L6e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r0 == 0) goto L9b
            android.widget.FrameLayout r0 = r9.b
            if (r0 == 0) goto L7b
            r0.setVisibility(r3)
        L7b:
            android.widget.FrameLayout r3 = r9.b
            if (r5 == 0) goto L83
            java.lang.Integer r2 = r5.LIZ()
        L83:
            X.0NfO r0 = r4.xV()
            com.bytedance.android.shopping.store.tabkit.TabKitPresenter r0 = r0.g5()
            android.view.View r1 = r0.h
            X.0NfO r0 = r4.xV()
            com.bytedance.android.shopping.store.tabkit.TabKitPresenter r0 = r0.g5()
            com.bytedance.android.shopping.store.tabkit.view.RightItemView r0 = r0.g
            com.bytedance.android.shopping.store.tabkit.ExtensionsKt.LIZ(r3, r2, r1, r0)
        L9a:
            return
        L9b:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L7b
            android.widget.FrameLayout r0 = r9.b
            if (r0 == 0) goto L7b
            com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.gone(r0)
            goto L7b
        Lab:
            if (r1 == 0) goto Lb0
            java.lang.Boolean r1 = r1.LIZIZ
            goto L6e
        Lb0:
            r1 = r2
            goto L6e
        Lb2:
            int r1 = r8.intValue()
            r0 = 1
            if (r1 != r0) goto Lc1
            android.widget.FrameLayout r0 = r9.b
            if (r0 == 0) goto L58
            r0.setVisibility(r3)
            goto L58
        Lc1:
            android.widget.FrameLayout r0 = r9.b
            if (r0 == 0) goto L58
            r0.setVisibility(r3)
            goto L58
        Lc9:
            r8 = r2
            goto L47
        Lcc:
            r5 = r2
            goto L2f
        Lcf:
            android.widget.FrameLayout r0 = r9.b
            if (r0 == 0) goto L9a
            com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.gone(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C603340Nej.LIZJ():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C603340Nej.LIZIZ():void");
    }

    public final void setShowTitle(boolean z) {
        this.c = z;
    }

    public final void setStatusView(StatusView statusView) {
        this.d = statusView;
    }

    public final void setTabFragment(C603350Nek c603350Nek) {
        this.a = c603350Nek;
    }

    public final void setTitleContainer(FrameLayout frameLayout) {
        this.b = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C603340Nej(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(context, 533));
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.tab1.ann1.v.TabRootView", "com_bytedance_android_shopping_store_tabkit_anniex_view_TabRootView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TabHybridComponent component;
        super.onMeasure(i, i2);
        if (((Boolean) DeviceUtil.LIZ.getValue()).booleanValue() && (component = getComponent()) != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            LynxView lynxViewLIZ = component.LIZ();
            if (lynxViewLIZ != null) {
                lynxViewLIZ.updateScreenMetrics(measuredWidth, measuredHeight);
            }
        }
    }
}
