package X;

import com.bytedance.android.live.browser.jsbridge.base.HandleBattleBgImageResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.171q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210051171q extends C17NC<InterfaceC210052171r, HandleBattleBgImageResultModel> {
    public final InterfaceC20901816k1 a;
    public final C172M b;
    public final C21247817yj c;

    @Override // X.C17NC
    public final C21247817yj LJIIIIZZ() {
        return this.c;
    }

    public C210051171q(InterfaceC20901816k1 interfaceC20901816k1, C172M c172m) {
        this.a = interfaceC20901816k1;
        this.b = c172m;
        InterfaceC210052171r.LJJ.getClass();
        this.c = C17TO.LJFF;
    }

    @Override // X.C17NC
    public final void LJIIIZ(InterfaceC21248317yo interfaceC21248317yo, CallContext callContext) {
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20908616l7 interfaceC20908616l7Q;
        InterfaceC210052171r param = (InterfaceC210052171r) interfaceC21248317yo;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        C172M c172mP0 = this.b;
        if (c172mP0 == null) {
            InterfaceC20901816k1 interfaceC20901816k12 = this.a;
            if (interfaceC20901816k12 != null) {
                c172mP0 = interfaceC20901816k12.p0();
            } else {
                c172mP0 = null;
            }
        }
        C20911216lX c20911216lX = new C20911216lX();
        c20911216lX.LIZ = param.getTopBgImage();
        c20911216lX.LIZIZ = param.getBottomBgImage();
        param.getWholeBgImage();
        c20911216lX.LIZJ = Boolean.valueOf(param.isAnim());
        if (c172mP0 != null) {
            c172mP0.F6(c20911216lX);
        }
        InterfaceC20901816k1 interfaceC20901816k13 = this.a;
        if (interfaceC20901816k13 != null && interfaceC20901816k13.Q() != null && (interfaceC20901816k1 = this.a) != null && (interfaceC20908616l7Q = interfaceC20901816k1.Q()) != null) {
            interfaceC20908616l7Q.F6(c20911216lX);
        }
        HandleBattleBgImageResultModel handleBattleBgImageResultModel = new HandleBattleBgImageResultModel();
        handleBattleBgImageResultModel.LIZ(HandleBattleBgImageResultModel.Code.Success);
        finishWithResult(handleBattleBgImageResultModel);
    }
}
