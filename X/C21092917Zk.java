package X;

import Y.AObjectS332S0100000_43;
import android.view.View;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Zk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21092917Zk extends AbstractC21093117Zm implements C17MI {
    public final InterfaceC21093017Zl c;
    public final View d;
    public final C21092817Zj e;

    @Override // X.C17MI
    public final View Md() {
        return this.d;
    }

    @Override // X.InterfaceC1641950sik
    public final C17NE<View> m8() {
        return this.e;
    }

    @Override // X.InterfaceC1641950sik
    public final C17NE<?> qv() {
        return this.e;
    }

    @Override // X.AbstractC21093117Zm
    public final View getHybridView() {
        return this.e.b;
    }

    @Override // X.AbstractC21093117Zm, X.AbstractC1546330qEW
    public final void LIZ() {
        super.LIZ();
        this.c.dispose();
    }

    @Override // X.C17MI
    public final void yB0() {
        IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
        if (iMiddlewareHostBusiness != null) {
            iMiddlewareHostBusiness.loadLynxSoLib(this.d);
        }
    }

    @Override // X.InterfaceC1641950sik
    public final void A20(Function1<? super InterfaceC1641160shT, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        action.invoke(new InterfaceC1641160shT() { // from class: X.17Zi
            @Override // X.InterfaceC1641160shT
            public final void sendJsEvent(String str, Object data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.a.e.sendJsEvent("rpcChannelMessage", data);
            }

            @Override // X.InterfaceC1641160shT
            public final void registerMethod(String name, BaseStatefulMethod.Provider methodProvider) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(methodProvider, "methodProvider");
                this.a.e.registerMethod(name, methodProvider);
            }

            @Override // X.InterfaceC1641160shT
            public final void registerMethod(String name, BaseStatelessMethod<?, ?> method) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(method, "method");
                this.a.e.registerMethod(name, method);
            }
        });
    }

    public C21092917Zk(InterfaceC21093017Zl originalCard) {
        Intrinsics.checkNotNullParameter(originalCard, "originalCard");
        this.c = originalCard;
        this.d = originalCard.Md();
        this.e = new C21092817Zj(this);
        A20(new AObjectS332S0100000_43(this, 442));
    }
}
