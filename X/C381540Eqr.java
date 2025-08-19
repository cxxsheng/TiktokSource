package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.BasicUserIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.BasicUserModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Eqr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381540Eqr implements InterfaceC379210En6<BasicUserModel, BasicUserIdlModel, C381400Eqd> {
    public static final C381540Eqr LIZ = new C381540Eqr();

    @Override // X.InterfaceC379210En6
    public final Class<BasicUserIdlModel> LIZIZ() {
        return BasicUserIdlModel.class;
    }

    @Override // X.InterfaceC379210En6
    public final Class<C381400Eqd> LIZJ() {
        return C381400Eqd.class;
    }

    @Override // X.InterfaceC379210En6
    public final /* bridge */ /* synthetic */ BasicUserModel LIZ(BasicUserIdlModel basicUserIdlModel) {
        return LJIIIIZZ(basicUserIdlModel);
    }

    @Override // X.InterfaceC379210En6
    public final /* bridge */ /* synthetic */ Object LJ(AbstractC380560EpH abstractC380560EpH) {
        return LJII((C381400Eqd) abstractC380560EpH);
    }

    public static BasicUserModel LJIIIIZZ(BasicUserIdlModel from) {
        Intrinsics.checkNotNullParameter(from, "from");
        BasicUserModel basicUserModel = new BasicUserModel();
        basicUserModel.copyFrom(from);
        return basicUserModel;
    }

    @Override // X.InterfaceC379210En6
    public final Object LIZLLL(BaseIdlModel baseIdlModel) {
        BasicUserIdlModel from = (BasicUserIdlModel) baseIdlModel;
        Intrinsics.checkNotNullParameter(from, "from");
        C381400Eqd c381400Eqd = new C381400Eqd();
        LJI(from, c381400Eqd);
        return c381400Eqd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC379210En6
    public final Object LJFF(InterfaceC379220En7 interfaceC379220En7) {
        BasicUserIdlModel from = (BasicUserIdlModel) interfaceC379220En7;
        Intrinsics.checkNotNullParameter(from, "from");
        C381400Eqd c381400Eqd = new C381400Eqd();
        LJI(from, c381400Eqd);
        return c381400Eqd;
    }

    public static BasicUserIdlModel LJII(C381400Eqd from) {
        Intrinsics.checkNotNullParameter(from, "from");
        BasicUserIdlModel basicUserIdlModel = new BasicUserIdlModel();
        String str = from.LIZLLL;
        if (str == null) {
            str = "";
        }
        basicUserIdlModel.setUid(str);
        basicUserIdlModel.setSecUid(from.LJ);
        basicUserIdlModel.setShortId(from.LJFF);
        basicUserIdlModel.setUniqueId(from.LJI);
        basicUserIdlModel.setNickname(from.LJII);
        String str2 = from.LJIIIIZZ;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            C381500Eqn c381500Eqn = C381500Eqn.LIZ;
            String str3 = from.LJIIIIZZ;
            c381500Eqn.getClass();
            basicUserIdlModel.setAvatarThumb((UrlModel) C381500Eqn.LIZ(str3, UrlModel.class));
        }
        basicUserIdlModel.setRemarkName(from.LJIIIZ);
        basicUserIdlModel.setFollowStatus(from.LJIIJ);
        basicUserIdlModel.setFollowerStatus(from.LJIIJJI);
        basicUserIdlModel.setSignature(from.LJIIL);
        basicUserIdlModel.setCustomVerify(from.LJIILIIL);
        basicUserIdlModel.setEnterpriseVerifyReason(from.LJIILJJIL);
        basicUserIdlModel.setAccountCertInfo(from.LJIILL);
        basicUserIdlModel.setVerificationType(from.LJIILLIIL);
        basicUserIdlModel.setSecret(from.LJIIZILJ);
        basicUserIdlModel.setGender(from.LJIJ);
        return basicUserIdlModel;
    }

    public static void LJI(BasicUserIdlModel from, C381400Eqd to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        String uid = from.getUid();
        if (uid == null) {
            uid = "";
        }
        to.LIZLLL = uid;
        to.LJ = from.getSecUid();
        to.LJFF = from.getShortId();
        to.LJI = from.getUniqueId();
        to.LJII = from.getNickname();
        UrlModel avatarThumb = from.getAvatarThumb();
        if (avatarThumb != null) {
            C381500Eqn.LIZ.getClass();
            to.LJIIIIZZ = C381500Eqn.LIZIZ(avatarThumb);
        }
        to.LJIIIZ = from.getRemarkName();
        to.LJIIJ = from.getFollowStatus();
        to.LJIIJJI = from.getFollowerStatus();
        to.LJIIL = from.getSignature();
        to.LJIILIIL = from.getCustomVerify();
        to.LJIILJJIL = from.getEnterpriseVerifyReason();
        to.LJIILL = from.getAccountCertInfo();
        to.LJIILLIIL = from.getVerificationType();
        to.LJIIZILJ = from.getSecret();
        to.LJIJ = from.getGender();
    }
}
