package X;

import com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.MateIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.MateModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eo9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379860Eo9 implements InterfaceC379210En6<MateModel, MateIdlModel, C380410Ep2> {
    public static final C379860Eo9 LIZ = new C379860Eo9();

    @Override // X.InterfaceC379210En6
    public final Class<MateIdlModel> LIZIZ() {
        return MateIdlModel.class;
    }

    @Override // X.InterfaceC379210En6
    public final Class<C380410Ep2> LIZJ() {
        return C380410Ep2.class;
    }

    @Override // X.InterfaceC379210En6
    public final /* bridge */ /* synthetic */ Object LJ(AbstractC380560EpH abstractC380560EpH) {
        return LJII((C380410Ep2) abstractC380560EpH);
    }

    @Override // X.InterfaceC379210En6
    public final MateModel LIZ(MateIdlModel mateIdlModel) {
        MateIdlModel from = mateIdlModel;
        Intrinsics.checkNotNullParameter(from, "from");
        MateModel mateModel = new MateModel();
        mateModel.copyFrom(from);
        return mateModel;
    }

    @Override // X.InterfaceC379210En6
    public final Object LIZLLL(BaseIdlModel baseIdlModel) {
        MateIdlModel from = (MateIdlModel) baseIdlModel;
        Intrinsics.checkNotNullParameter(from, "from");
        C380410Ep2 c380410Ep2 = new C380410Ep2();
        LJI(from, c380410Ep2);
        return c380410Ep2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC379210En6
    public final Object LJFF(InterfaceC379220En7 interfaceC379220En7) {
        MateIdlModel from = (MateIdlModel) interfaceC379220En7;
        Intrinsics.checkNotNullParameter(from, "from");
        C380410Ep2 c380410Ep2 = new C380410Ep2();
        LJI(from, c380410Ep2);
        return c380410Ep2;
    }

    public static MateIdlModel LJII(C380410Ep2 from) {
        Intrinsics.checkNotNullParameter(from, "from");
        MateIdlModel mateIdlModel = new MateIdlModel();
        mateIdlModel.setUid(from.LIZLLL);
        mateIdlModel.setStatus(from.LJ);
        return mateIdlModel;
    }

    public static void LJI(MateIdlModel from, C380410Ep2 to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        String uid = from.getUid();
        if (uid == null) {
            uid = "";
        }
        to.LIZLLL = uid;
        to.LJ = from.getStatus();
    }
}
