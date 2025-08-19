package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.anniex.web.AnnieXWebKit;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback;
import com.bytedance.android.ec.window.base.product.lynxcard.ECLynxCardEvent;
import com.bytedance.android.ec.window.base.status.WindowLazyStatusView;
import com.bytedance.android.window.shop.holder.presenter.ECWindowHolderBasePresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Njn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606480Njn extends ECWindowHolderBasePresenter implements LifecycleEventObserver {
    public final Function2<C0NJY, ECLynxCardEvent, Unit> c;
    public final Fragment d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final C606470Njm h;
    public AnnieXWebKit i;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        this.d.getLifecycle().addObserver(this);
        ((WindowLazyStatusView) this.g.getValue()).LIZIZ(C606570Njw.LIZ);
        this.f.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0Njm] */
    public C606480Njn(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.c = null;
        this.d = fragment;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 751));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 748));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 750));
        this.h = new IECLiveHybridCallback() { // from class: X.0Njm
            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onFirstScreen(View lynxView) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                IECLiveHybridCallback.DefaultImpls.onFirstScreen(this, lynxView);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onLoadSuccess(View lynxView) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                IECLiveHybridCallback.DefaultImpls.onLoadSuccess(this, lynxView);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onRuntimeReady(View lynxView) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                IECLiveHybridCallback.DefaultImpls.onRuntimeReady(this, lynxView);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onTemplateLoaded(View view, boolean z) {
                IECLiveHybridCallback.DefaultImpls.onTemplateLoaded(this, view, z);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final boolean onFallback(int i, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                return IECLiveHybridCallback.DefaultImpls.onFallback(this, i, errorMessage);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onInnerFallback(int i, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                IECLiveHybridCallback.DefaultImpls.onInnerFallback(this, i, errorMessage);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onPageFinished(View view, String str) {
                Intrinsics.checkNotNullParameter(view, "view");
                IECLiveHybridCallback.DefaultImpls.onPageFinished(this, view, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onLoadFailed(View lynxView, String str) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                IECLiveHybridCallback.DefaultImpls.onLoadFailed(this, lynxView, str);
                ((WindowLazyStatusView) this.a.g.getValue()).LIZIZ(C606560Njv.LIZ);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onPageStart(View lynxView, String str) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                IECLiveHybridCallback.DefaultImpls.onPageStart(this, lynxView, str);
                ((WindowLazyStatusView) this.a.g.getValue()).LIZ();
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final boolean enableInvoke(String str, JSONObject jSONObject, String str2) {
                return IECLiveHybridCallback.DefaultImpls.enableInvoke(this, str, jSONObject, str2);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onTemplateLoaded(View view, boolean z, String str) {
                IECLiveHybridCallback.DefaultImpls.onTemplateLoaded(this, view, z, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onReceivedError(View view, String str, String str2) {
                Intrinsics.checkNotNullParameter(view, "view");
                IECLiveHybridCallback.DefaultImpls.onReceivedError(this, view, str, str2);
                view.setVisibility(8);
                ((WindowLazyStatusView) this.a.g.getValue()).LIZIZ(C606560Njv.LIZ);
            }
        };
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner owner, Lifecycle.Event event) {
        AnnieXWebKit annieXWebKit;
        AnnieXWebKit annieXWebKit2;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_RESUME && (annieXWebKit2 = this.i) != null) {
            annieXWebKit2.onShow();
        }
        if (event == Lifecycle.Event.ON_PAUSE && (annieXWebKit = this.i) != null) {
            annieXWebKit.onHide();
        }
    }
}
