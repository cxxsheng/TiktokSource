package X;

import android.content.Context;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18ZH, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18ZH implements InterfaceC21375318eC {
    public C18ZZ LIZ;
    public AbstractC21360818br LIZIZ;
    public C21363718cK LIZJ;

    @Override // X.InterfaceC21375318eC
    public final void LIZIZ() {
        InterfaceC21346718Za interfaceC21346718Za;
        C18ZZ c18zz = this.LIZ;
        if (c18zz != null && (interfaceC21346718Za = c18zz.LIZJ) != null) {
            interfaceC21346718Za.LIZJ();
        }
    }

    @Override // X.InterfaceC21375318eC
    public final void LIZJ() {
        InterfaceC21346718Za interfaceC21346718Za;
        C18ZZ c18zz = this.LIZ;
        if (c18zz != null && (interfaceC21346718Za = c18zz.LIZJ) != null) {
            interfaceC21346718Za.LJ();
        }
    }

    @Override // X.InterfaceC21375318eC
    public final void LIZLLL() {
        InterfaceC21346718Za interfaceC21346718Za;
        C18ZZ c18zz = this.LIZ;
        if (c18zz != null && (interfaceC21346718Za = c18zz.LIZJ) != null) {
            interfaceC21346718Za.LJFF(2);
        }
    }

    @Override // X.InterfaceC21375318eC
    public final ViewGroup LIZ(C21363818cL c21363818cL, C21352418aV c21352418aV, C21351818aP c21351818aP) {
        C21363718cK c21363718cK = this.LIZJ;
        if (c21363718cK != null) {
            C18ZZ c18zzLJI = c21363718cK.LJI(c21363818cL, c21352418aV, c21351818aP, this.LIZIZ);
            this.LIZ = c18zzLJI;
            if (c18zzLJI.LIZ) {
                return c18zzLJI.LIZIZ();
            }
            return null;
        }
        return null;
    }

    public final void LJ(Context context, C21347418Zh helper, AbstractC21360818br callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(helper, "helper");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ = callback;
        this.LIZJ = new C21363718cK(context, helper);
    }
}
