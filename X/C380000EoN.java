package X;

import com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.FamiliarConfidenceIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.FamiliarConfidenceModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EoN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380000EoN implements InterfaceC379210En6<FamiliarConfidenceModel, FamiliarConfidenceIdlModel, C380400Ep1> {
    public static final C380000EoN LIZ = new C380000EoN();

    @Override // X.InterfaceC379210En6
    public final Class<FamiliarConfidenceIdlModel> LIZIZ() {
        return FamiliarConfidenceIdlModel.class;
    }

    @Override // X.InterfaceC379210En6
    public final Class<C380400Ep1> LIZJ() {
        return C380400Ep1.class;
    }

    @Override // X.InterfaceC379210En6
    public final /* bridge */ /* synthetic */ Object LJ(AbstractC380560EpH abstractC380560EpH) {
        return LJII((C380400Ep1) abstractC380560EpH);
    }

    @Override // X.InterfaceC379210En6
    public final FamiliarConfidenceModel LIZ(FamiliarConfidenceIdlModel familiarConfidenceIdlModel) {
        FamiliarConfidenceIdlModel from = familiarConfidenceIdlModel;
        Intrinsics.checkNotNullParameter(from, "from");
        FamiliarConfidenceModel familiarConfidenceModel = new FamiliarConfidenceModel();
        familiarConfidenceModel.copyFrom(from);
        return familiarConfidenceModel;
    }

    @Override // X.InterfaceC379210En6
    public final Object LIZLLL(BaseIdlModel baseIdlModel) {
        FamiliarConfidenceIdlModel from = (FamiliarConfidenceIdlModel) baseIdlModel;
        Intrinsics.checkNotNullParameter(from, "from");
        C380400Ep1 c380400Ep1 = new C380400Ep1();
        LJI(from, c380400Ep1);
        return c380400Ep1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC379210En6
    public final Object LJFF(InterfaceC379220En7 interfaceC379220En7) {
        FamiliarConfidenceIdlModel from = (FamiliarConfidenceIdlModel) interfaceC379220En7;
        Intrinsics.checkNotNullParameter(from, "from");
        C380400Ep1 c380400Ep1 = new C380400Ep1();
        LJI(from, c380400Ep1);
        return c380400Ep1;
    }

    public static FamiliarConfidenceIdlModel LJII(C380400Ep1 from) {
        Intrinsics.checkNotNullParameter(from, "from");
        FamiliarConfidenceIdlModel familiarConfidenceIdlModel = new FamiliarConfidenceIdlModel();
        String str = from.LIZLLL;
        if (str == null) {
            str = "";
        }
        familiarConfidenceIdlModel.setUid(str);
        familiarConfidenceIdlModel.setRelationType(from.LJ);
        return familiarConfidenceIdlModel;
    }

    public static void LJI(FamiliarConfidenceIdlModel from, C380400Ep1 to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        String uid = from.getUid();
        if (uid == null) {
            uid = "";
        }
        to.LIZLLL = uid;
        to.LJ = from.getRelationType();
    }
}
