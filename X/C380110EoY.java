package X;

import com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.NotOtherShowModel;
import com.ss.android.ugc.aweme.usercenter.model.PrivacyIdlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EoY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380110EoY implements InterfaceC379210En6<NotOtherShowModel, PrivacyIdlModel, C380430Ep4> {
    public static final C380110EoY LIZ = new C380110EoY();

    @Override // X.InterfaceC379210En6
    public final Class<PrivacyIdlModel> LIZIZ() {
        return PrivacyIdlModel.class;
    }

    @Override // X.InterfaceC379210En6
    public final Class<C380430Ep4> LIZJ() {
        return C380430Ep4.class;
    }

    @Override // X.InterfaceC379210En6
    public final Object LIZLLL(BaseIdlModel baseIdlModel) {
        PrivacyIdlModel from = (PrivacyIdlModel) baseIdlModel;
        Intrinsics.checkNotNullParameter(from, "from");
        C380430Ep4 c380430Ep4 = new C380430Ep4();
        LJI(from, c380430Ep4);
        return c380430Ep4;
    }

    @Override // X.InterfaceC379210En6
    public final NotOtherShowModel LIZ(PrivacyIdlModel privacyIdlModel) {
        PrivacyIdlModel from = privacyIdlModel;
        Intrinsics.checkNotNullParameter(from, "from");
        NotOtherShowModel notOtherShowModel = new NotOtherShowModel();
        notOtherShowModel.setOriginUid(from.getOriginUid());
        return notOtherShowModel;
    }

    @Override // X.InterfaceC379210En6
    public final Object LJ(AbstractC380560EpH abstractC380560EpH) {
        C380430Ep4 from = (C380430Ep4) abstractC380560EpH;
        Intrinsics.checkNotNullParameter(from, "from");
        PrivacyIdlModel privacyIdlModel = new PrivacyIdlModel();
        privacyIdlModel.setOriginUid(from.LIZLLL);
        return privacyIdlModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC379210En6
    public final Object LJFF(InterfaceC379220En7 interfaceC379220En7) {
        PrivacyIdlModel from = (PrivacyIdlModel) interfaceC379220En7;
        Intrinsics.checkNotNullParameter(from, "from");
        C380430Ep4 c380430Ep4 = new C380430Ep4();
        String originUid = from.getOriginUid();
        if (originUid == null) {
            originUid = "";
        }
        c380430Ep4.LIZLLL = originUid;
        return c380430Ep4;
    }

    public static void LJI(PrivacyIdlModel from, C380430Ep4 to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        String originUid = from.getOriginUid();
        if (originUid == null) {
            originUid = "";
        }
        to.LIZLLL = originUid;
    }
}
