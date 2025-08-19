package com.bytedance.android.livesdk.feedback;

import X.AbstractC930220aCn;
import X.C18485075s;
import X.C290110BIo;
import X.C905060ZVt;
import X.C910040ZgF;
import X.C910100ZgL;
import X.InterfaceC1418980mv7;
import X.InterfaceC910080ZgJ;
import X.InterfaceC915200ZoZ;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.annie.card.AnnieCard;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.feedback.LiveFeedbackLynxView;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveFeedbackLynxView implements InterfaceC915200ZoZ {
    public final InterfaceC910080ZgJ LIZ;
    public final Disposable LIZIZ;
    public final C910040ZgF LIZJ;
    public final HybridCard LIZLLL;

    @Override // X.InterfaceC915200ZoZ
    public final HybridCard getView() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC915200ZoZ
    public final void destroy() {
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        HybridCard hybridCard = this.LIZLLL;
        if (hybridCard != null) {
            hybridCard.release();
        }
    }

    @Override // X.InterfaceC915200ZoZ
    public final void LIZ() {
        WebView webView;
        HybridCard hybridCard = this.LIZLLL;
        if ((hybridCard instanceof AnnieCard) && hybridCard != null) {
            View hybridView = hybridCard.getHybridView();
            if ((hybridView instanceof WebView) && (webView = (WebView) hybridView) != null) {
                webView.getSettings().setCacheMode(2);
            }
            hybridCard.load(null, null);
        }
    }

    @Override // X.InterfaceC915200ZoZ
    public final void LIZIZ(Map<String, ? extends Object> info) {
        Intrinsics.checkNotNullParameter(info, "info");
        HybridCard hybridCard = this.LIZLLL;
        if (hybridCard != null) {
            hybridCard.load(null, info);
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0ZgF] */
    public LiveFeedbackLynxView(Context context, InterfaceC910080ZgJ callback, int i) {
        Uri uriLIZ;
        HybridCard hybridCard;
        Observable<C18485075s> observableRegisterJsEventSubscriber;
        Observable<C18485075s> observableObserveOn;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
        Disposable disposableSubscribe = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            uriLIZ = null;
                        } else {
                            uriLIZ = C290110BIo.LIZ(C905060ZVt.LIZ.getValue().LIZ(), null);
                        }
                    } else {
                        uriLIZ = C290110BIo.LIZ(C905060ZVt.LIZ.getValue().LJFF(), null);
                    }
                } else {
                    C905060ZVt c905060ZVt = C905060ZVt.LIZ;
                    uriLIZ = C290110BIo.LIZ(c905060ZVt.getValue().LIZIZ(), c905060ZVt.getValue().LIZJ());
                }
            } else {
                C905060ZVt c905060ZVt2 = C905060ZVt.LIZ;
                uriLIZ = C290110BIo.LIZ(c905060ZVt2.getValue().LIZLLL(), c905060ZVt2.getValue().LJ());
            }
        } else {
            uriLIZ = C290110BIo.LIZ(C905060ZVt.LIZ.getValue().LIZ(), null);
        }
        this.LIZJ = new AbstractC930220aCn<C910100ZgL, Object>() { // from class: X.0ZgF
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
            public final void invoke(Object obj, CallContext context2) {
                C910100ZgL params = (C910100ZgL) obj;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context2, "context");
                Integer numLIZ = params.LIZ();
                if (numLIZ != null) {
                    int iIntValue = numLIZ.intValue();
                    if (iIntValue != -1) {
                        if (iIntValue == 1) {
                            this.b.LIZ.LIZIZ(params.LIZIZ(), true);
                            return;
                        }
                    } else {
                        this.b.LIZ.LIZIZ(params.LIZIZ(), false);
                        return;
                    }
                }
                this.b.LIZ.onClose();
            }
        };
        if (uriLIZ != null) {
            hybridCard = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).getHybridCard(context, uriLIZ, new CommonLifecycle() { // from class: X.0ZgH
                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                public final void onLoadSuccess(View view) {
                    super.onLoadSuccess(view);
                    this.LIZ.LIZ.onLoadSucceed();
                    ALogger.d("LiveFeedbackLynxView", "onLoadSuccess");
                }

                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                public final void onLoadStart(View view, boolean z) {
                    super.onLoadStart(view, z);
                    ALogger.d("LiveFeedbackLynxView", "onLoadStart");
                }
            });
        } else {
            hybridCard = null;
        }
        this.LIZLLL = hybridCard;
        if (hybridCard != null) {
            hybridCard.setJSBridgeListener(new InterfaceC1418980mv7() { // from class: X.0ZgG
                @Override // X.InterfaceC1418980mv7
                public final void onJSBridgeCreated(IJSBridgeManager manager) {
                    Intrinsics.checkNotNullParameter(manager, "manager");
                    final LiveFeedbackLynxView liveFeedbackLynxView = this.a;
                    manager.registerMethod(liveFeedbackLynxView.LIZJ.a, new BaseStatefulMethod.Provider() { // from class: X.0ZgI
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return liveFeedbackLynxView.LIZJ;
                        }
                    });
                }
            });
        }
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
        if (iBaseBrowserService != null && (observableRegisterJsEventSubscriber = iBaseBrowserService.registerJsEventSubscriber("community_page_change")) != null && (observableObserveOn = observableRegisterJsEventSubscriber.observeOn(AndroidSchedulers.mainThread())) != null) {
            disposableSubscribe = observableObserveOn.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 189), 78));
        }
        this.LIZIZ = disposableSubscribe;
    }
}
