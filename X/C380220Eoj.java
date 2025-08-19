package X;

import com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.NotShowModel;
import com.ss.android.ugc.aweme.usercenter.model.PrivacyIdlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eoj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380220Eoj implements InterfaceC379210En6<NotShowModel, PrivacyIdlModel, C380440Ep5> {
    public static final C380220Eoj LIZ = new C380220Eoj();

    @Override // X.InterfaceC379210En6
    public final Class<PrivacyIdlModel> LIZIZ() {
        return PrivacyIdlModel.class;
    }

    @Override // X.InterfaceC379210En6
    public final Class<C380440Ep5> LIZJ() {
        return C380440Ep5.class;
    }

    @Override // X.InterfaceC379210En6
    public final Object LIZLLL(BaseIdlModel baseIdlModel) {
        PrivacyIdlModel from = (PrivacyIdlModel) baseIdlModel;
        Intrinsics.checkNotNullParameter(from, "from");
        C380440Ep5 c380440Ep5 = new C380440Ep5();
        LJI(from, c380440Ep5);
        return c380440Ep5;
    }

    @Override // X.InterfaceC379210En6
    public final NotShowModel LIZ(PrivacyIdlModel privacyIdlModel) {
        PrivacyIdlModel from = privacyIdlModel;
        Intrinsics.checkNotNullParameter(from, "from");
        NotShowModel notShowModel = new NotShowModel();
        notShowModel.setOriginUid(from.getOriginUid());
        return notShowModel;
    }

    @Override // X.InterfaceC379210En6
    public final Object LJ(AbstractC380560EpH abstractC380560EpH) {
        C380440Ep5 from = (C380440Ep5) abstractC380560EpH;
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
        C380440Ep5 c380440Ep5 = new C380440Ep5();
        String originUid = from.getOriginUid();
        if (originUid == null) {
            originUid = "";
        }
        c380440Ep5.LIZLLL = originUid;
        return c380440Ep5;
    }

    public static void LJI(PrivacyIdlModel from, C380440Ep5 to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        String originUid = from.getOriginUid();
        if (originUid == null) {
            originUid = "";
        }
        to.LIZLLL = originUid;
    }
}
