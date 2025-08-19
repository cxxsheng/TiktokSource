package X;

import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16no, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20925316no {
    public final InterfaceC20901816k1 LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(331));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(332));

    public C20925316no(InterfaceC20901816k1 interfaceC20901816k1) {
        this.LIZ = interfaceC20901816k1;
    }

    public final void LIZ(C20986916xk params) {
        IBaseUser owner;
        String idString;
        Intrinsics.checkNotNullParameter(params, "params");
        IRoom iRoom = params.LJII;
        if (iRoom != null && (owner = iRoom.getOwner()) != null && (idString = owner.getIdString()) != null) {
            ((Map) this.LIZJ.getValue()).put(idString, params);
        }
    }

    public final void LIZIZ(String str) {
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20872216fF interfaceC20872216fFO0;
        InterfaceC20941316qO linkUserCenter;
        List<IBaseUser> listLLILII;
        if (str == null) {
            return;
        }
        ((Map) this.LIZJ.getValue()).remove(str);
        ((Map) this.LIZIZ.getValue()).remove(str);
        if (!((Map) this.LIZJ.getValue()).isEmpty() && (interfaceC20901816k1 = this.LIZ) != null && (interfaceC20872216fFO0 = interfaceC20901816k1.O0()) != null && (linkUserCenter = interfaceC20872216fFO0.getLinkUserCenter()) != null && (listLLILII = linkUserCenter.LLILII()) != null && !listLLILII.isEmpty()) {
            return;
        }
        ((Map) this.LIZJ.getValue()).clear();
        ((Map) this.LIZIZ.getValue()).clear();
    }
}
