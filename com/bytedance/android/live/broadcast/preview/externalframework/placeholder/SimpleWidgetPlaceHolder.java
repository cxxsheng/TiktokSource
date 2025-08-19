package com.bytedance.android.live.broadcast.preview.externalframework.placeholder;

import X.C1441490nVQ;
import X.C1441520nVT;
import X.InterfaceC1447630nfK;
import X.InterfaceC1721506hu;
import Y.AConsumerS117S0100000_30;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.externalframework.placeholder.SimpleWidgetPlaceHolder;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.room.IExternalFunctionInjector;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.LiveLoginEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import com.bytedance.android.livesdkapi.room.state.UserState;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

@ToolAreaItem(key = "COMMODITY")
/* loaded from: classes25.dex */
public final class SimpleWidgetPlaceHolder extends AbsPreviewWidget {
    public final Function0<UserState> p;
    public ViewGroup q;
    public InterfaceC1721506hu r;
    public InterfaceC1721506hu s;

    /* renamed from: t, reason: collision with root package name */
    public CompositeDisposable f5623t;
    public final Function1<Integer, Unit> u;

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "SimpleWidgetPlaceHolder";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4166;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        InterfaceC1721506hu interfaceC1721506hu = this.r;
        if (interfaceC1721506hu != null) {
            interfaceC1721506hu.onUnload();
        }
        CompositeDisposable compositeDisposable = this.f5623t;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        this.r = null;
    }

    public final Rect getContainerRect() {
        ViewGroup viewGroup = this.q;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("placeHolderView");
            viewGroup = null;
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(viewGroup.getX());
        ViewGroup viewGroup3 = this.q;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("placeHolderView");
            viewGroup3 = null;
        }
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(viewGroup3.getY());
        ViewGroup viewGroup4 = this.q;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("placeHolderView");
            viewGroup4 = null;
        }
        int width = viewGroup4.getWidth();
        ViewGroup viewGroup5 = this.q;
        if (viewGroup5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("placeHolderView");
        } else {
            viewGroup2 = viewGroup5;
        }
        return new Rect(iRoundToInt, iRoundToInt2, width, viewGroup2.getHeight());
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterceptFrameLayout interceptFrameLayout;
        CompositeDisposable compositeDisposable;
        super.onCreate();
        dc();
        View view = this.contentView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        this.q = (ViewGroup) view;
        CompositeDisposable compositeDisposable2 = this.f5623t;
        if (compositeDisposable2 != null && !compositeDisposable2.isDisposed() && (compositeDisposable = this.f5623t) != null) {
            compositeDisposable.clear();
        }
        if (this.f5623t == null) {
            this.f5623t = new CompositeDisposable();
        }
        CompositeDisposable compositeDisposable3 = this.f5623t;
        if (compositeDisposable3 != null) {
            compositeDisposable3.add(RxBus.LIZJ().LIZIZ(LiveLoginEvent.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 198), 118)));
        }
        InterfaceC1721506hu interfaceC1721506hu = this.r;
        if (interfaceC1721506hu != null) {
            interfaceC1721506hu.onLoad();
        }
        InterfaceC1721506hu interfaceC1721506hu2 = this.s;
        if (interfaceC1721506hu2 != null) {
            requestShow(interfaceC1721506hu2);
        }
        ViewGroup viewGroup = this.q;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("placeHolderView");
            viewGroup = null;
        }
        if ((viewGroup instanceof InterceptFrameLayout) && (interceptFrameLayout = (InterceptFrameLayout) viewGroup) != null) {
            interceptFrameLayout.setIntercept(false);
        }
        Disposable disposableSubscribe = Jg().dl1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 199), 118));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
    }

    public SimpleWidgetPlaceHolder(Function0<UserState> userStateSrc) {
        Intrinsics.checkNotNullParameter(userStateSrc, "userStateSrc");
        this.p = userStateSrc;
        this.u = new ALambdaS914S0100000_30(this, CameraPositionSearchWaitTime.DEFAULT);
    }

    public final void onEvent(LiveLoginEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IExternalFunctionInjector iExternalFunctionInjector = (IExternalFunctionInjector) ServiceManager.getService(IExternalFunctionInjector.class);
        if (iExternalFunctionInjector != null) {
            InterfaceC1447630nfK startLivePreviewController = iExternalFunctionInjector.getStartLivePreviewController();
            UserState userStateInvoke = this.p.invoke();
            if (userStateInvoke != null) {
                startLivePreviewController.LIZIZ(userStateInvoke);
            }
        }
    }

    public final void requestDismiss(InterfaceC1721506hu widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        ViewGroup viewGroup = null;
        if (Intrinsics.areEqual(this.s, widget)) {
            this.s = null;
        }
        if (this.isViewValid && Intrinsics.areEqual(widget, this.r)) {
            widget.onViewWillDetach();
            ViewGroup viewGroup2 = this.q;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("placeHolderView");
            } else {
                viewGroup = viewGroup2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            widget.onViewDetached();
        }
        dc();
    }

    public final void requestShow(final InterfaceC1721506hu widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (this.isViewValid) {
            if (Intrinsics.areEqual(widget, this.r)) {
                ViewGroup viewGroup = this.q;
                if (viewGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("placeHolderView");
                    viewGroup = null;
                }
                if (viewGroup.getChildCount() > 0) {
                    requestDismiss(widget);
                }
                widget.onViewWillAttach(getContainerRect());
                ViewGroup viewGroup2 = this.q;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("placeHolderView");
                    viewGroup2 = null;
                }
                viewGroup2.addView(widget.getView());
                ViewGroup viewGroup3 = this.q;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("placeHolderView");
                    viewGroup3 = null;
                }
                TimonTransmit.android_view_View_post(viewGroup3, new Runnable(this) { // from class: X.0nfL
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ SimpleWidgetPlaceHolder b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        widget.onViewAttached(this.b.getContainerRect());
                    }
                });
                if (Intrinsics.areEqual(this.s, widget)) {
                    this.s = null;
                }
            }
        } else {
            this.s = widget;
        }
        widget.getView().setTag(this.u);
        vh(new ALambdaS555S0200000_30(this, widget, 3));
        xh();
    }

    public final void zh(int i) {
        C1441490nVQ c1441490nVQ = this.h;
        if (c1441490nVQ != null && i == c1441490nVQ.u && C1441520nVT.LJIIIZ(Jg().tl1().getValue().booleanValue(), Jg().sl1().getValue().booleanValue())) {
            return;
        }
        C1441490nVQ c1441490nVQ2 = this.h;
        if (c1441490nVQ2 != null) {
            c1441490nVQ2.u = i;
            c1441490nVQ2.LJIJ(false);
        }
        if (i > 0) {
            C1441490nVQ c1441490nVQ3 = this.h;
            if (c1441490nVQ3 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("已添加");
                sb.append(i);
                sb.append("件商品");
                c1441490nVQ3.LJIIJ(StringBuilderCache.release(sb), false);
            }
            C1441490nVQ c1441490nVQ4 = this.h;
            if (c1441490nVQ4 != null) {
                c1441490nVQ4.LJIJI();
                return;
            }
            return;
        }
        C1441490nVQ c1441490nVQ5 = this.h;
        if (c1441490nVQ5 != null) {
            c1441490nVQ5.LJIIIZ();
        }
        C1441490nVQ c1441490nVQ6 = this.h;
        if (c1441490nVQ6 == null) {
            return;
        }
        c1441490nVQ6.LJIJJ();
    }
}
