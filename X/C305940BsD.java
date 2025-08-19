package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.preview.StartLiveEventViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0BsD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C305940BsD extends AbsPreviewWidget {
    public final String p = "PreviewJsbRegisterWidget";
    public C305950BsE q = new AbstractC1419370mvk() { // from class: X.0BsE
        @Override // X.AbstractC1419370mvk
        public final Map<String, BaseStatelessMethod<?, ?>> LJII(InterfaceC945780abt manager) {
            Intrinsics.checkNotNullParameter(manager, "manager");
            C305940BsD c305940BsD = this.LIZ;
            if (c305940BsD.context != null) {
                PreviewDataContext.c.getClass();
                final StartLiveEventViewModel startLiveEventViewModel = (StartLiveEventViewModel) C302980BnR.LIZ(StartLiveEventViewModel.class);
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("clickStartLiveBtn", new BaseStatelessMethod<JSONObject, Object>(startLiveEventViewModel) { // from class: X.0BsG
                    public final StartLiveEventViewModel a;

                    {
                        this.a = startLiveEventViewModel;
                    }

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                    public final Object invoke(JSONObject json, CallContext context) {
                        InterfaceC1616790s4A interfaceC1616790s4A;
                        Intrinsics.checkNotNullParameter(json, "json");
                        Intrinsics.checkNotNullParameter(context, "context");
                        StartLiveEventViewModel startLiveEventViewModel2 = this.a;
                        if (startLiveEventViewModel2 != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) startLiveEventViewModel2.o.LIZ(startLiveEventViewModel2, StartLiveEventViewModel.q[0])) != null) {
                            interfaceC1616790s4A.LIZ(Unit.INSTANCE);
                        }
                        return new Object();
                    }
                }));
            }
            ALogger.e(c305940BsD.p, "provideStatelessMethods: null context");
            return MapsKt__MapsKt.emptyMap();
        }
    };
    public C305710Brq r = new AbstractC1419370mvk() { // from class: X.0Brq
        @Override // X.AbstractC1419370mvk
        public final Map<String, BaseStatefulMethod.Provider> LJ(InterfaceC945780abt manager) {
            Intrinsics.checkNotNullParameter(manager, "manager");
            final C305940BsD c305940BsD = this.LIZ;
            return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("game.liveCastGuideClick", new BaseStatefulMethod.Provider() { // from class: X.0Bln
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C301700BlN(c305940BsD.context);
                }
            }));
        }
    };

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.q = null;
        this.r = null;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        C305950BsE c305950BsE = this.q;
        if (c305950BsE != null) {
            Disposable disposableSubscribe = ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerExternalMethodFactory(c305950BsE).subscribe();
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        }
        C305710Brq c305710Brq = this.r;
        if (c305710Brq != null) {
            Disposable disposableSubscribe2 = ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerExternalMethodFactory(c305710Brq).subscribe();
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe2);
        }
    }
}
