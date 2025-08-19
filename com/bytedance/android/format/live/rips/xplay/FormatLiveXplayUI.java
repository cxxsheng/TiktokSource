package com.bytedance.android.format.live.rips.xplay;

import X.C0UUC;
import X.C2277041Dxj;
import X.C2277931DzA;
import X.InterfaceC1728110uxi;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes46.dex */
public final class FormatLiveXplayUI extends RipsUI<FormatLiveXplayLogic, C0UUC> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C2277041Dxj Companion;
    public FrameLayout container;
    public final Lazy formatRoomContext$delegate;
    public boolean isEnterWithCache;
    public final ReadOnlyProperty liveServiceLogic$delegate;
    public FrameLayout xplayContainer;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1249;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final C2277931DzA getFormatRoomContext() {
        return (C2277931DzA) this.formatRoomContext$delegate.getValue();
    }

    public final void addXplayView() {
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS880S0100000_49(this, 63));
    }

    public final FormatLiveServiceLogic getLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.liveServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C0UUC initialState() {
        return new C0UUC(false);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        FrameLayout frameLayout;
        super.onDestroy();
        if (!this.isEnterWithCache && (frameLayout = this.xplayContainer) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1Dxj] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveXplayUI.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Object() { // from class: X.1Dxj
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveXplayUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.liveServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatLiveServiceLogic.class, null);
        this.formatRoomContext$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 64));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008e  */
    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r6) {
        /*
            r5 = this;
            java.lang.String r0 = "myView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            super.onViewCreated(r6)
            r0 = 2131378435(0x7f0a4103, float:1.8377102E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r5.container = r0
            r0 = 2131377588(0x7f0a3db4, float:1.8375384E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r5.xplayContainer = r0
            X.1DzA r0 = r5.getFormatRoomContext()
            if (r0 == 0) goto L8e
            X.06eo r0 = r0.Pl1()
            if (r0 == 0) goto L8e
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
            r0 = 1
            if (r1 != r0) goto L8e
        L37:
            r5.isEnterWithCache = r0
            android.widget.FrameLayout r0 = r5.xplayContainer
            r4 = 0
            if (r0 == 0) goto L8c
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            if (r2 == 0) goto L65
            X.1E03 r0 = X.C1E03.LIZ
            r0.getClass()
            kotlin.Pair r1 = X.C1E03.LIZIZ()
            java.lang.Object r0 = r1.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r2.width = r0
            java.lang.Object r0 = r1.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r2.height = r0
        L65:
            android.widget.FrameLayout r0 = r5.xplayContainer
            if (r0 == 0) goto L6c
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r2)
        L6c:
            androidx.lifecycle.LiveData r3 = r5.getUiState()
            com.ss.android.ugc.aweme.rips.InjectionAware r1 = r5.getInjectionAware()
            java.lang.Class<androidx.lifecycle.LifecycleOwner> r0 = androidx.lifecycle.LifecycleOwner.class
            java.lang.Object r2 = r1.get(r0, r4)
            androidx.lifecycle.LifecycleOwner r2 = (androidx.lifecycle.LifecycleOwner) r2
            kotlin.jvm.internal.ALambdaS933S0100000_49 r1 = new kotlin.jvm.internal.ALambdaS933S0100000_49
            r0 = 70
            r1.<init>(r5, r0)
            X.0JmA r0 = new X.0JmA
            r0.<init>(r1)
            r3.observe(r2, r0)
            return
        L8c:
            r2 = r4
            goto L65
        L8e:
            r0 = 0
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.format.live.rips.xplay.FormatLiveXplayUI.onViewCreated(android.view.View):void");
    }
}
