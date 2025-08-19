package X;

import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.172Q, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C172Q extends C17NC<C172R, Object> {
    public final InterfaceC20901816k1 a;
    public final C172S b;
    public final C21247817yj c;

    @Override // X.C17NC
    public final C21247817yj LJIIIIZZ() {
        return this.c;
    }

    public C172Q(InterfaceC20901816k1 interfaceC20901816k1, C172S c172s) {
        this.a = interfaceC20901816k1;
        this.b = c172s;
        C172R.LJJII.getClass();
        this.c = C21077017Th.LIZJ;
    }

    @Override // X.C17NC
    public final void LJIIIZ(InterfaceC21248317yo interfaceC21248317yo, CallContext callContext) {
        C172R param = (C172R) interfaceC21248317yo;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        C21223317um.LIZLLL("ModifyAnchorTopOffsetMethod", String.valueOf(param.getOffset()));
        C172S c172sLLLJL = this.b;
        if (c172sLLLJL == null) {
            InterfaceC20901816k1 interfaceC20901816k1 = this.a;
            if (interfaceC20901816k1 != null) {
                c172sLLLJL = interfaceC20901816k1.LLLJL();
            } else {
                c172sLLLJL = null;
            }
        }
        int offset = param.getOffset();
        if (c172sLLLJL != null) {
            c172sLLLJL.LJFF(offset);
        }
        finishWithSuccess();
    }
}
