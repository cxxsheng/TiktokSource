package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ability.ReturnLogicCommonFunctionKt;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S8c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C720550S8c implements InterfaceC2397871In8, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final InterfaceC720530S8a b;
    public final InterfaceC720540S8b c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC2397871In8
    public final void LIZ() {
        ReturnLogicCommonFunctionKt.LIZJ(this.a, this.b, this.c);
    }

    @Override // X.InterfaceC2397871In8
    public final void LIZIZ() {
        ReturnLogicCommonFunctionKt.LJ(this.a, this.b, this.c);
    }

    @Override // X.InterfaceC2397871In8
    public final void LIZLLL() {
        ReturnLogicCommonFunctionKt.LIZJ(this.a, this.b, this.c);
    }

    @Override // X.InterfaceC2397871In8
    public final void LJ() {
        ReturnLogicCommonFunctionKt.LIZLLL(this.a, this.b, this.c);
    }

    @Override // X.InterfaceC2397871In8
    public final void LJII() {
        ReturnLogicCommonFunctionKt.LIZLLL(this.a, this.b, this.c);
    }

    @Override // X.InterfaceC2397871In8
    public final void LJIIIIZZ() {
        ReturnLogicCommonFunctionKt.LIZIZ(this.a, this.b, this.c);
    }

    @Override // X.InterfaceC2397871In8
    public final void LJFF() {
        ObjectContainer diContainer = this.a;
        InterfaceC720530S8a onPreLogic = this.b;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(onPreLogic, "onPreLogic");
        InfiniNextApi infiniNextApi = (InfiniNextApi) diContainer.LJIILIIL(null, InfiniNextApi.class);
        if (infiniNextApi != null) {
            infiniNextApi.sD0();
        }
        onPreLogic.LIZ();
    }

    @Override // X.InterfaceC2397871In8
    public final void LJI() {
        InterfaceC720530S8a onPreLogic = this.b;
        InterfaceC720540S8b onPostLogic = this.c;
        Intrinsics.checkNotNullParameter(onPreLogic, "onPreLogic");
        Intrinsics.checkNotNullParameter(onPostLogic, "onPostLogic");
        onPreLogic.LIZJ();
        onPostLogic.LIZ();
    }

    @Override // X.InterfaceC2397871In8
    public final void LIZJ() {
        ObjectContainer diContainer = this.a;
        InterfaceC720530S8a onPreLogic = this.b;
        InterfaceC720540S8b onPostLogic = this.c;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(onPreLogic, "onPreLogic");
        Intrinsics.checkNotNullParameter(onPostLogic, "onPostLogic");
        InterfaceC418310GLq interfaceC418310GLq = (InterfaceC418310GLq) diContainer.LJIILIIL(null, InterfaceC418310GLq.class);
        if (interfaceC418310GLq != null) {
            interfaceC418310GLq.g21();
        }
        ReturnLogicCommonFunctionKt.LIZLLL(diContainer, onPreLogic, onPostLogic);
    }

    public C720550S8c(ObjectContainer diContainer, InterfaceC720530S8a onPreLogic, InterfaceC720540S8b onPostLogic) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(onPreLogic, "onPreLogic");
        Intrinsics.checkNotNullParameter(onPostLogic, "onPostLogic");
        this.a = diContainer;
        this.b = onPreLogic;
        this.c = onPostLogic;
    }
}
