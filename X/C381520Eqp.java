package X;

import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCenterAdjustment;
import com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.FamiliarIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.FamiliarModel;
import com.ss.ugc.aweme.RecommendReasonData;
import com.ss.ugc.aweme.RecommendTemplateStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eqp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381520Eqp implements InterfaceC379210En6<FamiliarModel, FamiliarIdlModel, C381450Eqi> {
    public static final C381520Eqp LIZ = new C381520Eqp();

    @Override // X.InterfaceC379210En6
    public final Class<FamiliarIdlModel> LIZIZ() {
        return FamiliarIdlModel.class;
    }

    @Override // X.InterfaceC379210En6
    public final Class<C381450Eqi> LIZJ() {
        return C381450Eqi.class;
    }

    @Override // X.InterfaceC379210En6
    public final /* bridge */ /* synthetic */ FamiliarModel LIZ(FamiliarIdlModel familiarIdlModel) {
        return LJIIIZ(familiarIdlModel);
    }

    @Override // X.InterfaceC379210En6
    public final /* bridge */ /* synthetic */ Object LJ(AbstractC380560EpH abstractC380560EpH) {
        return LJIIIIZZ((C381450Eqi) abstractC380560EpH);
    }

    public static FamiliarModel LJIIIZ(FamiliarIdlModel from) {
        Intrinsics.checkNotNullParameter(from, "from");
        FamiliarModel familiarModel = new FamiliarModel();
        familiarModel.copyFrom(from);
        return familiarModel;
    }

    @Override // X.InterfaceC379210En6
    public final Object LIZLLL(BaseIdlModel baseIdlModel) {
        FamiliarIdlModel from = (FamiliarIdlModel) baseIdlModel;
        Intrinsics.checkNotNullParameter(from, "from");
        C381450Eqi c381450Eqi = new C381450Eqi();
        LJII(from, c381450Eqi);
        return c381450Eqi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC379210En6
    public final Object LJFF(InterfaceC379220En7 interfaceC379220En7) {
        FamiliarIdlModel from = (FamiliarIdlModel) interfaceC379220En7;
        Intrinsics.checkNotNullParameter(from, "from");
        C381450Eqi c381450Eqi = new C381450Eqi();
        LJII(from, c381450Eqi);
        return c381450Eqi;
    }

    public static FamiliarIdlModel LJIIIIZZ(C381450Eqi from) {
        Intrinsics.checkNotNullParameter(from, "from");
        FamiliarIdlModel familiarIdlModel = new FamiliarIdlModel();
        familiarIdlModel.setUid(from.LIZLLL);
        familiarIdlModel.setScore(from.LJIIIIZZ);
        familiarIdlModel.setExtra(from.LJIIIZ);
        familiarIdlModel.setReasonCode(from.LJII);
        C381500Eqn c381500Eqn = C381500Eqn.LIZ;
        String str = from.LJFF;
        c381500Eqn.getClass();
        familiarIdlModel.setRecommendTemplateStruct((RecommendTemplateStruct) C381500Eqn.LIZ(str, RecommendTemplateStruct.class));
        familiarIdlModel.setRecommendReason(from.LJ);
        familiarIdlModel.setRecommendReasonData((RecommendReasonData) C381500Eqn.LIZ(from.LJI, RecommendReasonData.class));
        return familiarIdlModel;
    }

    public static void LJI(User user, C381450Eqi to) {
        String reasonCode;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(to, "to");
        String uid = user.getUid();
        if (uid == null) {
            uid = "";
        }
        to.LIZLLL = uid;
        to.LJ = user.getRecommendReason();
        RecommendTemplateStruct recommendTemplateStruct = user.recommendTemplate;
        if (recommendTemplateStruct != null) {
            C381500Eqn.LIZ.getClass();
            to.LJFF = C381500Eqn.LIZIZ(recommendTemplateStruct);
        }
        RecommendReasonData recommendReasonData = user.recommendReasonData;
        if (recommendReasonData != null) {
            C381500Eqn.LIZ.getClass();
            to.LJI = C381500Eqn.LIZIZ(recommendReasonData);
        }
        UserCenterAdjustment userCenterAdjustment = user.getUserCenterAdjustment();
        if (userCenterAdjustment != null) {
            reasonCode = userCenterAdjustment.getReasonCode();
        } else {
            reasonCode = null;
        }
        to.LJII = reasonCode;
    }

    public static void LJII(FamiliarIdlModel from, C381450Eqi to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        String uid = from.getUid();
        if (uid == null) {
            uid = "";
        }
        to.LIZLLL = uid;
        to.LJIIIIZZ = from.getScore();
        to.LJII = from.getReasonCode();
        to.LJ = from.getRecommendReason();
        C381500Eqn c381500Eqn = C381500Eqn.LIZ;
        RecommendTemplateStruct recommendTemplateStruct = from.getRecommendTemplateStruct();
        c381500Eqn.getClass();
        to.LJFF = C381500Eqn.LIZIZ(recommendTemplateStruct);
        to.LJI = C381500Eqn.LIZIZ(from.getRecommendReasonData());
        to.LJIIIZ = from.getExtra();
    }
}
