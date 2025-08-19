package com.bytedance.android.live.broadcast.preview.base;

import X.C1440830nUM;
import X.C1441490nVQ;
import X.C945200aax;
import X.InterfaceC1443180nY9;
import X.InterfaceC1443200nYB;
import X.InterfaceC1443210nYC;
import X.InterfaceC1445080nbD;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.widgetloadstrategy.PreviewWidgetConfigLoaderNew$loadTask$1$1$2$1;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public abstract class AbsRecyclablePreviewWidget extends LiveRecyclableWidget implements IPreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] n;
    public PreviewWidgetContext b;
    public Fragment c;
    public InterfaceC1443210nYC d;
    public boolean e;
    public Function1<? super View, Unit> h;
    public C1441490nVQ j;
    public Function0<Unit> k;
    public Function0<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1443200nYB f5621m;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 156));
    public final Lazy f = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(146));
    public final List<InterfaceC1443180nY9> g = new ArrayList();
    public String i = "live_start";

    public void Jg(LiveMode liveMode) {
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final void LLJ() {
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final void LLJI() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1441500nVR
    public final void t5(InterfaceC1445080nbD sc) {
        Intrinsics.checkNotNullParameter(sc, "sc");
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final Context LLLLIIL() {
        return this.context;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final C1441490nVQ getItem() {
        return this.j;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final Function0<Unit> jc() {
        return this.k;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final Function0<Unit> kc() {
        return this.l;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final void dc() {
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewGroup);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public Map<String, String> pc() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public Map<String, String> qc() {
        return MapsKt__MapsKt.emptyMap();
    }

    public void th() {
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            UtilityKotlinExtentionsKt.LJIL(viewGroup);
        }
    }

    public final PreviewWidgetContext Ig() {
        return (PreviewWidgetContext) IPreviewWidget.DefaultImpls.LIZLLL(this.a, this, n[0]);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final int cc() {
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            return viewGroup.getVisibility();
        }
        return 8;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final CompositeDisposable getCompositeDisposable() {
        return (CompositeDisposable) this.f.getValue();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onClear() {
        super.onClear();
        this.d = null;
        getCompositeDisposable().dispose();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AbsRecyclablePreviewWidget.class, "dataContext", "getDataContext()Lcom/bytedance/android/live/broadcast/preview/PreviewWidgetContext;", 0);
        Reflection.property1(propertyReference1Impl);
        n = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final Fragment getLifecycleFragment() {
        Fragment fragment = this.c;
        if (fragment == null) {
            WeakReference<Fragment> weakReference = C1440830nUM.LIZ;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }
        return fragment;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStart() {
        View view;
        Disposable disposableSubscribe;
        super.onStart();
        if (this.h != null && (view = this.contentView) != null && (disposableSubscribe = new C945200aax(view).throttleFirst(500L, TimeUnit.MILLISECONDS).subscribe(new AConsumerS117S0100000_30(this, 114))) != null) {
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        }
    }

    public final void Kg(Function0<Unit> function0) {
        this.k = function0;
    }

    public final void Lg(Function1<? super View, Unit> function1) {
        this.h = function1;
    }

    @Override // X.InterfaceC1443190nYA
    public final void V6(PreviewWidgetConfigLoaderNew$loadTask$1$1$2$1 previewWidgetConfigLoaderNew$loadTask$1$1$2$1) {
        this.f5621m = previewWidgetConfigLoaderNew$loadTask$1$1$2$1;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final void ec(C1441490nVQ c1441490nVQ) {
        IPreviewWidget.DefaultImpls.LJFF(this, c1441490nVQ);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final void hc(Function0<Unit> function0) {
        this.l = function0;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final void ic(Fragment fragment) {
        this.c = fragment;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final void nc(PreviewWidgetContext previewWidgetContext) {
        this.b = previewWidgetContext;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final void vg(C1441490nVQ c1441490nVQ) {
        this.j = c1441490nVQ;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final void gc(RoomCreateInfo data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final void lc(String str) {
        this.i = "live_start";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final void oc(InterfaceC1443210nYC data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.d = data;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(Object[] objArr) {
        InterfaceC1443200nYB interfaceC1443200nYB = this.f5621m;
        if (interfaceC1443200nYB != null) {
            interfaceC1443200nYB.onLoad();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onInit(Object[] objArr) {
        DataContextExtensionKt.LIZ(Ig().gl1(), new ALambdaS914S0100000_30(this, 181));
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final void fc(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Iterator it = ((ArrayList) this.g).iterator();
        while (it.hasNext()) {
            if (((InterfaceC1443180nY9) it.next()).process()) {
                return;
            }
        }
        Function1<? super View, Unit> function1 = this.h;
        if (function1 != null) {
            function1.invoke(v);
        }
    }
}
