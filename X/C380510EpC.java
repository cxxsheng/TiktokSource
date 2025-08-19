package X;

import com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.table.follow.FollowIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.table.follow.FollowRelationModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EpC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380510EpC implements InterfaceC379210En6<FollowRelationModel, FollowIdlModel, C380520EpD> {
    public static final C380510EpC LIZ = new C380510EpC();

    @Override // X.InterfaceC379210En6
    public final Class<FollowIdlModel> LIZIZ() {
        return FollowIdlModel.class;
    }

    @Override // X.InterfaceC379210En6
    public final Class<C380520EpD> LIZJ() {
        return C380520EpD.class;
    }

    @Override // X.InterfaceC379210En6
    public final /* bridge */ /* synthetic */ Object LJ(AbstractC380560EpH abstractC380560EpH) {
        return LJII((C380520EpD) abstractC380560EpH);
    }

    @Override // X.InterfaceC379210En6
    public final FollowRelationModel LIZ(FollowIdlModel followIdlModel) {
        FollowIdlModel from = followIdlModel;
        Intrinsics.checkNotNullParameter(from, "from");
        FollowRelationModel followRelationModel = new FollowRelationModel();
        followRelationModel.copyFrom(from);
        return followRelationModel;
    }

    @Override // X.InterfaceC379210En6
    public final Object LIZLLL(BaseIdlModel baseIdlModel) {
        FollowIdlModel from = (FollowIdlModel) baseIdlModel;
        Intrinsics.checkNotNullParameter(from, "from");
        C380520EpD c380520EpD = new C380520EpD();
        LJI(from, c380520EpD);
        return c380520EpD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC379210En6
    public final Object LJFF(InterfaceC379220En7 interfaceC379220En7) {
        FollowIdlModel from = (FollowIdlModel) interfaceC379220En7;
        Intrinsics.checkNotNullParameter(from, "from");
        C380520EpD c380520EpD = new C380520EpD();
        LJI(from, c380520EpD);
        return c380520EpD;
    }

    public static FollowIdlModel LJII(C380520EpD from) {
        Intrinsics.checkNotNullParameter(from, "from");
        FollowIdlModel followIdlModel = new FollowIdlModel();
        followIdlModel.setUid(from.LIZLLL);
        followIdlModel.setFollowStatus(from.LJ);
        followIdlModel.setFollowType(from.LJFF);
        followIdlModel.setForwardTime(from.LJI);
        followIdlModel.setReverseTime(from.LJII);
        return followIdlModel;
    }

    public static void LJI(FollowIdlModel from, C380520EpD to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        String uid = from.getUid();
        if (uid == null) {
            uid = "";
        }
        to.LIZLLL = uid;
        to.LJ = from.getFollowStatus();
        to.LJFF = from.getFollowType();
        to.LJI = from.getForwardTime();
        to.LJII = from.getReverseTime();
    }
}
