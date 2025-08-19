package com.bytedance.android.live.broadcast.preview.base;

import X.AbstractC1444290nZw;
import X.C1134804Pf;
import X.C1440830nUM;
import X.C1441490nVQ;
import X.C1444370na4;
import X.C280670AsY;
import X.C945200aax;
import X.InterfaceC1443180nY9;
import X.InterfaceC1443200nYB;
import X.InterfaceC1443210nYC;
import X.InterfaceC1445080nbD;
import Y.AConsumerS117S0100000_30;
import Y.AConsumerS281S0200000_30;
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
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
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
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public abstract class AbsPreviewWidget extends LiveWidget implements IPreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] o;
    public PreviewWidgetContext b;
    public Fragment c;
    public InterfaceC1443210nYC d;
    public boolean e;
    public InterfaceC1445080nbD f;
    public C1441490nVQ h;
    public Function1<? super View, Unit> k;
    public Function0<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public Function0<Unit> f5620m;
    public InterfaceC1443200nYB n;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 155));
    public String g = "live_start";
    public final Lazy i = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(145));
    public final List<InterfaceC1443180nY9> j = new ArrayList();

    public void LLJ() {
    }

    public void LLJI() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public void th(LiveMode liveMode) {
    }

    public void uh(AbstractC1444290nZw titleType) {
        Intrinsics.checkNotNullParameter(titleType, "titleType");
    }

    public final InterfaceC1445080nbD Kg() {
        return this.f;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final Context LLLLIIL() {
        return this.context;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final C1441490nVQ getItem() {
        return this.h;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final Function0<Unit> jc() {
        return this.l;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final Function0<Unit> kc() {
        return this.f5620m;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public void dc() {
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

    public void xh() {
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            UtilityKotlinExtentionsKt.LJIL(viewGroup);
        }
    }

    public final PreviewWidgetContext Jg() {
        return (PreviewWidgetContext) IPreviewWidget.DefaultImpls.LIZLLL(this.a, this, o[0]);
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
        return (CompositeDisposable) this.i.getValue();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        super.onDestroy();
        getCompositeDisposable().dispose();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AbsPreviewWidget.class, "dataContext", "getDataContext()Lcom/bytedance/android/live/broadcast/preview/PreviewWidgetContext;", 0);
        Reflection.property1(propertyReference1Impl);
        o = new KProperty[]{propertyReference1Impl};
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
    public void onStart() {
        View view;
        Disposable disposableSubscribe;
        super.onStart();
        if (this.k != null && (view = this.contentView) != null && (disposableSubscribe = new C945200aax(view).throttleFirst(500L, TimeUnit.MILLISECONDS).subscribe(new AConsumerS281S0200000_30(this, view, 2))) != null) {
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        InterfaceC1445080nbD interfaceC1445080nbD;
        C280670AsY c280670AsYLIZIZ;
        C1444370na4 c1444370na4;
        Observable<AbstractC1444290nZw> observableLIZ;
        Disposable disposableSubscribe;
        super.onCreate();
        DataContextExtensionKt.LIZ(Jg().gl1(), new ALambdaS890S0100000_6(this, 29));
        if (new SettingKey<Boolean>() { // from class: X.0819
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && (interfaceC1445080nbD = this.f) != null && (c280670AsYLIZIZ = interfaceC1445080nbD.LIZIZ()) != null && (c1444370na4 = (C1444370na4) c280670AsYLIZIZ.getAbility(C1444370na4.class)) != null && (observableLIZ = c1444370na4.LIZ()) != null && (disposableSubscribe = observableLIZ.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 180), 113))) != null) {
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        }
        InterfaceC1443200nYB interfaceC1443200nYB = this.n;
        if (interfaceC1443200nYB != null) {
            interfaceC1443200nYB.onLoad();
        }
    }

    @Override // X.InterfaceC1443190nYA
    public final void V6(PreviewWidgetConfigLoaderNew$loadTask$1$1$2$1 previewWidgetConfigLoaderNew$loadTask$1$1$2$1) {
        this.n = previewWidgetConfigLoaderNew$loadTask$1$1$2$1;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final void ec(C1441490nVQ c1441490nVQ) {
        IPreviewWidget.DefaultImpls.LJFF(this, c1441490nVQ);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final void hc(Function0<Unit> function0) {
        this.f5620m = function0;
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
        this.h = c1441490nVQ;
    }

    public final void vh(Function0<Unit> function0) {
        this.l = function0;
    }

    public final void wh(Function1<? super View, Unit> function1) {
        this.k = function1;
    }

    public void Ig(int i) {
        View view = this.contentView;
        if (view != null) {
            view.setVisibility(i);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final void gc(RoomCreateInfo data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final void lc(String str) {
        this.g = "live_start";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final void oc(InterfaceC1443210nYC data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.d = data;
    }

    @Override // X.InterfaceC1441500nVR
    public final void t5(InterfaceC1445080nbD sc) {
        Intrinsics.checkNotNullParameter(sc, "sc");
        this.f = sc;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final void fc(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Iterator it = ((ArrayList) this.j).iterator();
        while (it.hasNext()) {
            if (((InterfaceC1443180nY9) it.next()).process()) {
                return;
            }
        }
        Function1<? super View, Unit> function1 = this.k;
        if (function1 != null) {
            function1.invoke(v);
        }
    }

    public final void Lg(LiveMode liveMode) {
        boolean z;
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        if (this.d == null) {
            return;
        }
        int iLIZ = C1134804Pf.LIZ(liveMode);
        InterfaceC1443210nYC interfaceC1443210nYC = this.d;
        if (interfaceC1443210nYC != null && interfaceC1443210nYC.LIZ(iLIZ)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            View view = this.contentView;
            if (view == null || view.getVisibility() == 0) {
                this.e = true;
                String strLLIZ = LLIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hide ");
                sb.append(LLIZ());
                sb.append(" by remote config in ");
                sb.append(liveMode);
                sb.append('.');
                ALogger.i(strLLIZ, StringBuilderCache.release(sb));
                Ig(4);
                return;
            }
            return;
        }
        if (!this.e) {
            return;
        }
        String strLLIZ2 = LLIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("recover ");
        sb2.append(LLIZ());
        sb2.append(" by remote config in ");
        sb2.append(liveMode);
        sb2.append('.');
        ALogger.i(strLLIZ2, StringBuilderCache.release(sb2));
        this.e = false;
        Ig(0);
    }
}
