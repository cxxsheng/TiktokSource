package X;

import com.bytedance.android.live.browser.jsbridge.base.HandlePkLynxViewResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.170s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210027170s extends C17NC<InterfaceC210028170t, HandlePkLynxViewResultModel> {
    public final InterfaceC20901816k1 a;
    public final InterfaceC20971716vI b;
    public final int c = 1;
    public final int d = 2;
    public final int e = 3;
    public final int f = 4;
    public final int g = 11;
    public final int h = 12;
    public final C21247817yj i;

    @Override // X.C17NC
    public final C21247817yj LJIIIIZZ() {
        return this.i;
    }

    public C210027170s(InterfaceC20901816k1 interfaceC20901816k1, InterfaceC20971716vI interfaceC20971716vI) {
        this.a = interfaceC20901816k1;
        this.b = interfaceC20971716vI;
        InterfaceC210028170t.LJJI.getClass();
        this.i = C17TF.LIZLLL;
    }

    @Override // X.C17NC
    public final void LJIIIZ(InterfaceC21248317yo interfaceC21248317yo, CallContext callContext) {
        InterfaceC210028170t param = (InterfaceC210028170t) interfaceC21248317yo;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        InterfaceC20971716vI interfaceC20971716vIY = this.b;
        if (interfaceC20971716vIY == null) {
            InterfaceC20901816k1 interfaceC20901816k1 = this.a;
            if (interfaceC20901816k1 != null) {
                interfaceC20971716vIY = interfaceC20901816k1.Y();
            } else {
                interfaceC20971716vIY = null;
            }
        }
        int type = param.getType();
        if (type == this.c) {
            if (interfaceC20971716vIY != null) {
                interfaceC20971716vIY.LJIIL(C210029170u.LIZ(param));
            }
        } else if (type == this.d) {
            if (interfaceC20971716vIY != null) {
                interfaceC20971716vIY.LJIIIIZZ(C210029170u.LIZ(param));
            }
        } else if (type == this.e) {
            if (interfaceC20971716vIY != null) {
                interfaceC20971716vIY.LIZLLL(C210029170u.LIZ(param));
            }
        } else if (type == this.f) {
            if (interfaceC20971716vIY != null) {
                interfaceC20971716vIY.LJ(C210029170u.LIZ(param));
            }
        } else if (type == this.g) {
            if (interfaceC20971716vIY != null) {
                C210029170u.LIZ(param);
                interfaceC20971716vIY.LJI();
            }
        } else if (type == this.h && interfaceC20971716vIY != null) {
            C210029170u.LIZ(param);
            interfaceC20971716vIY.LIZIZ();
        }
        HandlePkLynxViewResultModel handlePkLynxViewResultModel = new HandlePkLynxViewResultModel();
        handlePkLynxViewResultModel.LIZ(HandlePkLynxViewResultModel.Code.Success);
        finishWithResult(handlePkLynxViewResultModel);
    }
}
