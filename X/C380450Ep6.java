package X;

import com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.FriendIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.FriendModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ep6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380450Ep6 implements InterfaceC379210En6<FriendModel, FriendIdlModel, C380470Ep8> {
    public static final C380450Ep6 LIZ = new C380450Ep6();

    @Override // X.InterfaceC379210En6
    public final Class<FriendIdlModel> LIZIZ() {
        return FriendIdlModel.class;
    }

    @Override // X.InterfaceC379210En6
    public final Class<C380470Ep8> LIZJ() {
        return C380470Ep8.class;
    }

    @Override // X.InterfaceC379210En6
    public final /* bridge */ /* synthetic */ FriendModel LIZ(FriendIdlModel friendIdlModel) {
        return LJIIIIZZ(friendIdlModel);
    }

    @Override // X.InterfaceC379210En6
    public final /* bridge */ /* synthetic */ Object LJ(AbstractC380560EpH abstractC380560EpH) {
        return LJII((C380470Ep8) abstractC380560EpH);
    }

    public static FriendModel LJIIIIZZ(FriendIdlModel from) {
        Intrinsics.checkNotNullParameter(from, "from");
        FriendModel friendModel = new FriendModel();
        friendModel.copyFrom(from);
        return friendModel;
    }

    @Override // X.InterfaceC379210En6
    public final Object LIZLLL(BaseIdlModel baseIdlModel) {
        FriendIdlModel from = (FriendIdlModel) baseIdlModel;
        Intrinsics.checkNotNullParameter(from, "from");
        C380470Ep8 c380470Ep8 = new C380470Ep8();
        LJI(from, c380470Ep8);
        return c380470Ep8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC379210En6
    public final Object LJFF(InterfaceC379220En7 interfaceC379220En7) {
        FriendIdlModel from = (FriendIdlModel) interfaceC379220En7;
        Intrinsics.checkNotNullParameter(from, "from");
        C380470Ep8 c380470Ep8 = new C380470Ep8();
        LJI(from, c380470Ep8);
        return c380470Ep8;
    }

    public static FriendIdlModel LJII(C380470Ep8 from) {
        Intrinsics.checkNotNullParameter(from, "from");
        FriendIdlModel friendIdlModel = new FriendIdlModel();
        friendIdlModel.setUid(from.LIZLLL);
        friendIdlModel.setTimeIndex(from.LJ);
        friendIdlModel.setAffinityIndex(from.LJFF);
        friendIdlModel.setCloseFriend(from.LJI);
        friendIdlModel.setCloseTime(from.LJII);
        friendIdlModel.setRevCloseTime(from.LJIIIIZZ);
        return friendIdlModel;
    }

    public static void LJI(FriendIdlModel from, C380470Ep8 to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        String uid = from.getUid();
        if (uid == null) {
            uid = "";
        }
        to.LIZLLL = uid;
        to.LJ = from.getTimeIndex();
        to.LJFF = from.getAffinityIndex();
        to.LJI = from.isCloseFriend();
        to.LJII = from.getCloseTime();
        to.LJIIIIZZ = from.getRevCloseTime();
    }
}
