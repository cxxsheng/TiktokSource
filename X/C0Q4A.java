package X;

import android.view.View;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Q4A, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q4A implements InterfaceC668390Q3m, InterfaceC21135817gf {
    public final HybridCard a;
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final Boolean c;
    public Disposable d;
    public final boolean e;

    @Override // X.InterfaceC668390Q3m
    public final void SX0() {
    }

    @Override // X.InterfaceC668390Q3m
    public final void YN(long j) {
    }

    @Override // X.InterfaceC668390Q3m
    public final void updateData(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC668390Q3m
    public final View GQ() {
        return this.a;
    }

    @Override // X.InterfaceC668390Q3m
    public final void release() {
        dispose();
    }

    @Override // X.InterfaceC668390Q3m
    public final Boolean vM0() {
        return this.c;
    }

    @Override // X.InterfaceC668390Q3m
    public final void FN() {
        HybridCard hybridCard = this.a;
        if (hybridCard != null) {
            UtilityKotlinExtentionsKt.removeFromParent(hybridCard);
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.b.get();
    }

    @Override // X.InterfaceC668390Q3m
    public final View getHybridView() {
        HybridCard hybridCard = this.a;
        if (hybridCard != null) {
            return hybridCard.getHybridView();
        }
        return null;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        HybridCard hybridCard;
        this.d.dispose();
        if (!this.b.getAndSet(true) && (hybridCard = this.a) != null) {
            hybridCard.release();
        }
    }

    @Override // X.InterfaceC668390Q3m
    public final void Z90() {
        this.d.dispose();
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC654300Pej.class);
        if (objLJFF != null) {
            this.d = ((InterfaceC654300Pej) objLJFF).LIZ(this);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.live.kmp.aiolink.service.IAioLinkRegisterService");
    }

    @Override // X.InterfaceC668390Q3m
    public final void updateGlobalProps(Map<String, ? extends Object> map) {
        HybridCard hybridCard = this.a;
        if (hybridCard != null) {
            hybridCard.updateGlobalProps(map);
        }
    }

    public C0Q4A(HybridCard hybridCard) {
        Boolean boolValueOf;
        this.a = hybridCard;
        if (hybridCard != null) {
            hybridCard.containerId();
            boolValueOf = Boolean.valueOf(hybridCard.getLoadSuccess());
        } else {
            boolValueOf = null;
        }
        this.c = boolValueOf;
        EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
        this.d = emptyDisposable;
        this.e = C668970Q5s.LJI().enableJsbTransferOpt();
    }

    @Override // X.InterfaceC668390Q3m
    public final void yp0(Map map, Map map2) {
        HybridCard hybridCard = this.a;
        if (hybridCard != null) {
            hybridCard.load(null, null);
        }
    }

    @Override // X.InterfaceC21135817gf
    public final void LIZ(String eventName, final C21135317ga method) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(method, "method");
        registerMethod(eventName, new BaseStatefulMethod.Provider() { // from class: X.0Pn8
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return method;
            }
        });
    }

    @Override // X.InterfaceC668390Q3m
    public final void registerMethod(String name, BaseStatefulMethod.Provider methodProvider) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(methodProvider, "methodProvider");
        HybridCard hybridCard = this.a;
        if (hybridCard != null) {
            hybridCard.registerMethod(name, methodProvider);
        }
    }

    @Override // X.InterfaceC668390Q3m, X.InterfaceC21135817gf
    public final void sendJsEvent(String name, Object data) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            if (this.e && (data instanceof JsonObject)) {
                JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(data);
                HybridCard hybridCard = this.a;
                if (hybridCard != null) {
                    Intrinsics.checkNotNull(jSONObjectAnyToJSONObject);
                    hybridCard.sendJsEvent(name, jSONObjectAnyToJSONObject);
                    return;
                }
                return;
            }
            HybridCard hybridCard2 = this.a;
            if (hybridCard2 != null) {
                hybridCard2.sendJsEvent(name, data);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.ann1.AnnieCardImpl", "senjse", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("AnnieCardImpl_MultiLink", "sendJsEvent error", e);
        }
    }
}
