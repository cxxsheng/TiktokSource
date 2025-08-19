package X;

import com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.PrivacyIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.ReverseNotOtherShowModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0Eoe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380170Eoe implements InterfaceC379210En6<ReverseNotOtherShowModel, PrivacyIdlModel, C380390Ep0> {
    public static final C380170Eoe LIZ = new C380170Eoe();

    @Override // X.InterfaceC379210En6
    public final Class<PrivacyIdlModel> LIZIZ() {
        return PrivacyIdlModel.class;
    }

    @Override // X.InterfaceC379210En6
    public final Class<C380390Ep0> LIZJ() {
        return C380390Ep0.class;
    }

    @Override // X.InterfaceC379210En6
    public final /* bridge */ /* synthetic */ ReverseNotOtherShowModel LIZ(PrivacyIdlModel privacyIdlModel) {
        return LJIIIIZZ(privacyIdlModel);
    }

    @Override // X.InterfaceC379210En6
    public final /* bridge */ /* synthetic */ Object LJ(AbstractC380560EpH abstractC380560EpH) {
        return LJII((C380390Ep0) abstractC380560EpH);
    }

    @Override // X.InterfaceC379210En6
    public final Object LIZLLL(BaseIdlModel baseIdlModel) {
        PrivacyIdlModel from = (PrivacyIdlModel) baseIdlModel;
        Intrinsics.checkNotNullParameter(from, "from");
        C380390Ep0 c380390Ep0 = new C380390Ep0();
        LJI(from, c380390Ep0);
        return c380390Ep0;
    }

    public static PrivacyIdlModel LJII(C380390Ep0 from) {
        Intrinsics.checkNotNullParameter(from, "from");
        PrivacyIdlModel privacyIdlModel = new PrivacyIdlModel();
        String strLIZ = from.LJ;
        if (strLIZ == null) {
            strLIZ = C453470Hja.LIZ(from.LIZLLL);
        }
        byte[] bytes = strLIZ.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        privacyIdlModel.setOriginUid(C453470Hja.LIZLLL(bytes));
        privacyIdlModel.setDecryptedUid(strLIZ);
        return privacyIdlModel;
    }

    public static ReverseNotOtherShowModel LJIIIIZZ(PrivacyIdlModel from) {
        Intrinsics.checkNotNullParameter(from, "from");
        ReverseNotOtherShowModel reverseNotOtherShowModel = new ReverseNotOtherShowModel();
        reverseNotOtherShowModel.setOriginUid(from.getOriginUid());
        String decryptedUid = from.getDecryptedUid();
        if (decryptedUid == null) {
            decryptedUid = C453470Hja.LIZIZ(from.getOriginUid());
        }
        reverseNotOtherShowModel.setDecryptedUid(decryptedUid);
        return reverseNotOtherShowModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC379210En6
    public final Object LJFF(InterfaceC379220En7 interfaceC379220En7) {
        PrivacyIdlModel from = (PrivacyIdlModel) interfaceC379220En7;
        Intrinsics.checkNotNullParameter(from, "from");
        C380390Ep0 c380390Ep0 = new C380390Ep0();
        String decryptedUid = from.getDecryptedUid();
        if (decryptedUid == null) {
            decryptedUid = C453470Hja.LIZIZ(from.getOriginUid());
        }
        String strLIZJ = C453470Hja.LIZJ(decryptedUid);
        Intrinsics.checkNotNullParameter(strLIZJ, "<set-?>");
        c380390Ep0.LIZLLL = strLIZJ;
        c380390Ep0.LJ = decryptedUid;
        return c380390Ep0;
    }

    public static void LJI(PrivacyIdlModel from, C380390Ep0 to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        String decryptedUid = from.getDecryptedUid();
        if (decryptedUid == null) {
            decryptedUid = C453470Hja.LIZIZ(from.getOriginUid());
        }
        String strLIZJ = C453470Hja.LIZJ(decryptedUid);
        Intrinsics.checkNotNullParameter(strLIZJ, "<set-?>");
        to.LIZLLL = strLIZJ;
        to.LJ = decryptedUid;
    }
}
