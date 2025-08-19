package X;

import com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.PrivacyIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.ReverseBlockModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0Eod, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380160Eod implements InterfaceC379210En6<ReverseBlockModel, PrivacyIdlModel, C380380Eoz> {
    public static final C380160Eod LIZ = new C380160Eod();

    @Override // X.InterfaceC379210En6
    public final Class<PrivacyIdlModel> LIZIZ() {
        return PrivacyIdlModel.class;
    }

    @Override // X.InterfaceC379210En6
    public final Class<C380380Eoz> LIZJ() {
        return C380380Eoz.class;
    }

    @Override // X.InterfaceC379210En6
    public final /* bridge */ /* synthetic */ ReverseBlockModel LIZ(PrivacyIdlModel privacyIdlModel) {
        return LJIIIIZZ(privacyIdlModel);
    }

    @Override // X.InterfaceC379210En6
    public final /* bridge */ /* synthetic */ Object LJ(AbstractC380560EpH abstractC380560EpH) {
        return LJII((C380380Eoz) abstractC380560EpH);
    }

    @Override // X.InterfaceC379210En6
    public final Object LIZLLL(BaseIdlModel baseIdlModel) {
        PrivacyIdlModel from = (PrivacyIdlModel) baseIdlModel;
        Intrinsics.checkNotNullParameter(from, "from");
        C380380Eoz c380380Eoz = new C380380Eoz();
        LJI(from, c380380Eoz);
        return c380380Eoz;
    }

    public static PrivacyIdlModel LJII(C380380Eoz from) {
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

    public static ReverseBlockModel LJIIIIZZ(PrivacyIdlModel from) {
        Intrinsics.checkNotNullParameter(from, "from");
        ReverseBlockModel reverseBlockModel = new ReverseBlockModel();
        reverseBlockModel.setOriginUid(from.getOriginUid());
        String decryptedUid = from.getDecryptedUid();
        if (decryptedUid == null) {
            decryptedUid = C453470Hja.LIZIZ(from.getOriginUid());
        }
        reverseBlockModel.setDecryptedUid(decryptedUid);
        return reverseBlockModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC379210En6
    public final Object LJFF(InterfaceC379220En7 interfaceC379220En7) {
        PrivacyIdlModel from = (PrivacyIdlModel) interfaceC379220En7;
        Intrinsics.checkNotNullParameter(from, "from");
        C380380Eoz c380380Eoz = new C380380Eoz();
        String decryptedUid = from.getDecryptedUid();
        if (decryptedUid == null) {
            decryptedUid = C453470Hja.LIZIZ(from.getOriginUid());
        }
        String strLIZJ = C453470Hja.LIZJ(decryptedUid);
        Intrinsics.checkNotNullParameter(strLIZJ, "<set-?>");
        c380380Eoz.LIZLLL = strLIZJ;
        c380380Eoz.LJ = decryptedUid;
        return c380380Eoz;
    }

    public static void LJI(PrivacyIdlModel from, C380380Eoz to) {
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
