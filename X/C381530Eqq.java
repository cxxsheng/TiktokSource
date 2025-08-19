package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.BasicUserV2IdlModel;
import com.ss.android.ugc.aweme.usercenter.model.BasicUserV2Model;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Eqq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381530Eqq implements InterfaceC379210En6<BasicUserV2Model, BasicUserV2IdlModel, C381410Eqe> {
    public static final C381530Eqq LIZ = new C381530Eqq();

    @Override // X.InterfaceC379210En6
    public final Class<BasicUserV2IdlModel> LIZIZ() {
        return BasicUserV2IdlModel.class;
    }

    @Override // X.InterfaceC379210En6
    public final Class<C381410Eqe> LIZJ() {
        return C381410Eqe.class;
    }

    @Override // X.InterfaceC379210En6
    public final /* bridge */ /* synthetic */ Object LJ(AbstractC380560EpH abstractC380560EpH) {
        return LJII((C381410Eqe) abstractC380560EpH);
    }

    @Override // X.InterfaceC379210En6
    public final BasicUserV2Model LIZ(BasicUserV2IdlModel basicUserV2IdlModel) {
        BasicUserV2IdlModel from = basicUserV2IdlModel;
        Intrinsics.checkNotNullParameter(from, "from");
        BasicUserV2Model basicUserV2Model = new BasicUserV2Model();
        basicUserV2Model.copyFrom(from);
        return basicUserV2Model;
    }

    @Override // X.InterfaceC379210En6
    public final Object LIZLLL(BaseIdlModel baseIdlModel) {
        BasicUserV2IdlModel from = (BasicUserV2IdlModel) baseIdlModel;
        Intrinsics.checkNotNullParameter(from, "from");
        C381410Eqe c381410Eqe = new C381410Eqe();
        LJI(from, c381410Eqe);
        return c381410Eqe;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC379210En6
    public final Object LJFF(InterfaceC379220En7 interfaceC379220En7) {
        BasicUserV2IdlModel from = (BasicUserV2IdlModel) interfaceC379220En7;
        Intrinsics.checkNotNullParameter(from, "from");
        C381410Eqe c381410Eqe = new C381410Eqe();
        LJI(from, c381410Eqe);
        return c381410Eqe;
    }

    public static BasicUserV2IdlModel LJII(C381410Eqe from) {
        Intrinsics.checkNotNullParameter(from, "from");
        BasicUserV2IdlModel basicUserV2IdlModel = new BasicUserV2IdlModel();
        String str = from.LIZLLL;
        if (str == null) {
            str = "";
        }
        basicUserV2IdlModel.setUid(str);
        basicUserV2IdlModel.setSecUid(from.LJ);
        basicUserV2IdlModel.setShortId(from.LJFF);
        basicUserV2IdlModel.setUniqueId(from.LJI);
        basicUserV2IdlModel.setNickname(from.LJII);
        String str2 = from.LJIIIIZZ;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            C381500Eqn c381500Eqn = C381500Eqn.LIZ;
            String str3 = from.LJIIIIZZ;
            c381500Eqn.getClass();
            basicUserV2IdlModel.setAvatarThumb((UrlModel) C381500Eqn.LIZ(str3, UrlModel.class));
        }
        basicUserV2IdlModel.setRemarkName(from.LJIIIZ);
        basicUserV2IdlModel.setFollowStatus(from.LJIIJ);
        basicUserV2IdlModel.setFollowerStatus(from.LJIIJJI);
        basicUserV2IdlModel.setSignature(from.LJIIL);
        basicUserV2IdlModel.setCustomVerify(from.LJIILIIL);
        basicUserV2IdlModel.setEnterpriseVerifyReason(from.LJIILJJIL);
        basicUserV2IdlModel.setAccountCertInfo(from.LJIILL);
        basicUserV2IdlModel.setVerificationType(from.LJIILLIIL);
        basicUserV2IdlModel.setSecret(from.LJIIZILJ);
        basicUserV2IdlModel.setGender(from.LJIJ);
        return basicUserV2IdlModel;
    }

    public static void LJI(BasicUserV2IdlModel from, C381410Eqe to) {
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
