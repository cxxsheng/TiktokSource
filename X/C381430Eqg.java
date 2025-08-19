package X;

import com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.CloseFriendIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.CloseFriendModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eqg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381430Eqg implements InterfaceC379210En6<CloseFriendModel, CloseFriendIdlModel, C381420Eqf> {
    public static final C381430Eqg LIZ = new C381430Eqg();

    @Override // X.InterfaceC379210En6
    public final Class<CloseFriendIdlModel> LIZIZ() {
        return CloseFriendIdlModel.class;
    }

    @Override // X.InterfaceC379210En6
    public final Class<C381420Eqf> LIZJ() {
        return C381420Eqf.class;
    }

    @Override // X.InterfaceC379210En6
    public final /* bridge */ /* synthetic */ Object LJ(AbstractC380560EpH abstractC380560EpH) {
        return LJII((C381420Eqf) abstractC380560EpH);
    }

    @Override // X.InterfaceC379210En6
    public final CloseFriendModel LIZ(CloseFriendIdlModel closeFriendIdlModel) {
        CloseFriendIdlModel from = closeFriendIdlModel;
        Intrinsics.checkNotNullParameter(from, "from");
        CloseFriendModel closeFriendModel = new CloseFriendModel();
        closeFriendModel.copyFrom(from);
        return closeFriendModel;
    }

    @Override // X.InterfaceC379210En6
    public final Object LIZLLL(BaseIdlModel baseIdlModel) {
        CloseFriendIdlModel from = (CloseFriendIdlModel) baseIdlModel;
        Intrinsics.checkNotNullParameter(from, "from");
        C381420Eqf c381420Eqf = new C381420Eqf();
        LJI(from, c381420Eqf);
        return c381420Eqf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC379210En6
    public final Object LJFF(InterfaceC379220En7 interfaceC379220En7) {
        CloseFriendIdlModel from = (CloseFriendIdlModel) interfaceC379220En7;
        Intrinsics.checkNotNullParameter(from, "from");
        C381420Eqf c381420Eqf = new C381420Eqf();
        LJI(from, c381420Eqf);
        return c381420Eqf;
    }

    public static CloseFriendIdlModel LJII(C381420Eqf from) {
        Intrinsics.checkNotNullParameter(from, "from");
        CloseFriendIdlModel closeFriendIdlModel = new CloseFriendIdlModel();
        closeFriendIdlModel.setUid(from.LIZLLL);
        closeFriendIdlModel.setCloseFriendType(from.LJ);
        closeFriendIdlModel.setCloseTime(from.LJFF);
        closeFriendIdlModel.setReverseCloseTime(from.LJI);
        return closeFriendIdlModel;
    }

    public static void LJI(CloseFriendIdlModel from, C381420Eqf to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        String uid = from.getUid();
        if (uid == null) {
            uid = "";
        }
        to.LIZLLL = uid;
        to.LJ = from.getCloseFriendType();
        to.LJFF = from.getCloseTime();
        to.LJI = from.getReverseCloseTime();
    }
}
