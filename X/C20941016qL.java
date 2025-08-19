package X;

import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16qL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20941016qL {
    public final InterfaceC20901816k1 LIZ;
    public boolean LIZIZ;
    public int LIZJ;
    public AnchorLinkUserCenterV2 LIZLLL;
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(351));

    public final Map<String, Pair<Integer, C20986916xk>> LIZ() {
        return (Map) this.LJ.getValue();
    }

    public C20941016qL(InterfaceC20901816k1 interfaceC20901816k1) {
        this.LIZ = interfaceC20901816k1;
    }

    public final void LIZIZ(C20986916xk params) {
        IBaseUser owner;
        String idString;
        Intrinsics.checkNotNullParameter(params, "params");
        IRoom iRoom = params.LJII;
        if (iRoom != null && (owner = iRoom.getOwner()) != null && (idString = owner.getIdString()) != null) {
            this.LIZJ++;
            LIZ().put(idString, TuplesKt.to(Integer.valueOf(this.LIZJ), params));
        }
    }

    public final void LIZJ(String str) {
        AnchorLinkUserCenterV2 anchorLinkUserCenterV2;
        List<IBaseUser> listLLILII;
        C20875916fq c20875916fqJ2;
        InterfaceC1702406ep<AnchorLinkUserCenterV2> interfaceC1702406epAl1;
        if (str == null) {
            return;
        }
        LIZ().remove(str);
        if (this.LIZLLL == null) {
            InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
            AnchorLinkUserCenterV2 value = null;
            if (interfaceC20901816k1 != null && (c20875916fqJ2 = interfaceC20901816k1.j2()) != null && (interfaceC1702406epAl1 = c20875916fqJ2.al1()) != null) {
                value = interfaceC1702406epAl1.getValue();
            }
            this.LIZLLL = value;
        }
        if (!LIZ().isEmpty() && (anchorLinkUserCenterV2 = this.LIZLLL) != null && (listLLILII = anchorLinkUserCenterV2.LLILII()) != null && !listLLILII.isEmpty()) {
            return;
        }
        this.LIZIZ = false;
        LIZ().clear();
    }
}
