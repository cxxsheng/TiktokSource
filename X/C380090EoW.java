package X;

import com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.BlockModel;
import com.ss.android.ugc.aweme.usercenter.model.PrivacyIdlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EoW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380090EoW implements InterfaceC379210En6<BlockModel, PrivacyIdlModel, C380420Ep3> {
    public static final C380090EoW LIZ = new C380090EoW();

    @Override // X.InterfaceC379210En6
    public final Class<PrivacyIdlModel> LIZIZ() {
        return PrivacyIdlModel.class;
    }

    @Override // X.InterfaceC379210En6
    public final Class<C380420Ep3> LIZJ() {
        return C380420Ep3.class;
    }

    @Override // X.InterfaceC379210En6
    public final Object LIZLLL(BaseIdlModel baseIdlModel) {
        PrivacyIdlModel from = (PrivacyIdlModel) baseIdlModel;
        Intrinsics.checkNotNullParameter(from, "from");
        C380420Ep3 c380420Ep3 = new C380420Ep3();
        LJI(from, c380420Ep3);
        return c380420Ep3;
    }

    @Override // X.InterfaceC379210En6
    public final BlockModel LIZ(PrivacyIdlModel privacyIdlModel) {
        PrivacyIdlModel from = privacyIdlModel;
        Intrinsics.checkNotNullParameter(from, "from");
        BlockModel blockModel = new BlockModel();
        blockModel.setOriginUid(from.getOriginUid());
        return blockModel;
    }

    @Override // X.InterfaceC379210En6
    public final Object LJ(AbstractC380560EpH abstractC380560EpH) {
        C380420Ep3 from = (C380420Ep3) abstractC380560EpH;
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
        C380420Ep3 c380420Ep3 = new C380420Ep3();
        String originUid = from.getOriginUid();
        if (originUid == null) {
            originUid = "";
        }
        c380420Ep3.LIZLLL = originUid;
        return c380420Ep3;
    }

    public static void LJI(PrivacyIdlModel from, C380420Ep3 to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        String originUid = from.getOriginUid();
        if (originUid == null) {
            originUid = "";
        }
        to.LIZLLL = originUid;
    }
}
