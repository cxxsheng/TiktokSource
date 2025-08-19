package X;

import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.MixRowData;
import com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.BasicUserModel;
import com.ss.android.ugc.aweme.usercenter.model.BasicUserV2IdlModel;
import com.ss.android.ugc.aweme.usercenter.model.BasicUserV2Model;
import com.ss.android.ugc.aweme.usercenter.model.BlockModel;
import com.ss.android.ugc.aweme.usercenter.model.CloseFriendIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.CloseFriendModel;
import com.ss.android.ugc.aweme.usercenter.model.ColorRingModel;
import com.ss.android.ugc.aweme.usercenter.model.FamiliarConfidenceIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.FamiliarConfidenceModel;
import com.ss.android.ugc.aweme.usercenter.model.FamiliarModel;
import com.ss.android.ugc.aweme.usercenter.model.FriendModel;
import com.ss.android.ugc.aweme.usercenter.model.MateIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.MateModel;
import com.ss.android.ugc.aweme.usercenter.model.NotOtherShowModel;
import com.ss.android.ugc.aweme.usercenter.model.NotShowModel;
import com.ss.android.ugc.aweme.usercenter.model.PrivacyIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.ReverseBlockModel;
import com.ss.android.ugc.aweme.usercenter.model.ReverseNotOtherShowModel;
import com.ss.android.ugc.aweme.usercenter.model.table.follow.FollowIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.table.follow.FollowRelationModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0EoB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379880EoB {
    public static final /* synthetic */ int LIZ = 0;

    public static C379630Enm LIZLLL(C379360EnL from) {
        C381450Eqi c381450Eqi;
        FamiliarModel familiarModelLJIIIZ;
        FriendModel friendModelLJIIIIZZ;
        FollowRelationModel followRelationModel;
        BasicUserModel basicUserModelLJIIIIZZ;
        ColorRingModel colorRingModelLJIIIIZZ;
        CloseFriendModel closeFriendModel;
        BlockModel blockModel;
        ReverseBlockModel reverseBlockModelLJIIIIZZ;
        NotShowModel notShowModel;
        NotOtherShowModel notOtherShowModel;
        ReverseNotOtherShowModel reverseNotOtherShowModelLJIIIIZZ;
        MateModel mateModel;
        BasicUserV2Model basicUserV2Model;
        C380400Ep1 c380400Ep1;
        C381410Eqe c381410Eqe;
        C380410Ep2 c380410Ep2;
        C380390Ep0 c380390Ep0;
        C380430Ep4 c380430Ep4;
        C380440Ep5 c380440Ep5;
        C380380Eoz c380380Eoz;
        C380420Ep3 c380420Ep3;
        C381420Eqf c381420Eqf;
        C381460Eqj c381460Eqj;
        C381400Eqd c381400Eqd;
        C380520EpD c380520EpD;
        C380470Ep8 c380470Ep8;
        Intrinsics.checkNotNullParameter(from, "from");
        C379630Enm c379630Enm = new C379630Enm();
        AbstractC380560EpH abstractC380560EpHLIZ = from.LIZ(UCTable.FAMILIAR);
        FamiliarConfidenceModel familiarConfidenceModel = null;
        if (abstractC380560EpHLIZ instanceof C381450Eqi) {
            c381450Eqi = (C381450Eqi) abstractC380560EpHLIZ;
        } else {
            c381450Eqi = null;
        }
        if (c381450Eqi != null) {
            familiarModelLJIIIZ = C381520Eqp.LJIIIZ(C381520Eqp.LJIIIIZZ(c381450Eqi));
        } else {
            familiarModelLJIIIZ = null;
        }
        c379630Enm.LIZ = familiarModelLJIIIZ;
        AbstractC380560EpH abstractC380560EpHLIZ2 = from.LIZ(UCTable.FRIEND);
        if ((abstractC380560EpHLIZ2 instanceof C380470Ep8) && (c380470Ep8 = (C380470Ep8) abstractC380560EpHLIZ2) != null) {
            friendModelLJIIIIZZ = C380450Ep6.LJIIIIZZ(C380450Ep6.LJII(c380470Ep8));
        } else {
            friendModelLJIIIIZZ = null;
        }
        c379630Enm.LIZIZ = friendModelLJIIIIZZ;
        AbstractC380560EpH abstractC380560EpHLIZ3 = from.LIZ(UCTable.FOLLOW);
        if ((abstractC380560EpHLIZ3 instanceof C380520EpD) && (c380520EpD = (C380520EpD) abstractC380560EpHLIZ3) != null) {
            FollowIdlModel from2 = C380510EpC.LJII(c380520EpD);
            Intrinsics.checkNotNullParameter(from2, "from");
            followRelationModel = new FollowRelationModel();
            followRelationModel.copyFrom(from2);
        } else {
            followRelationModel = null;
        }
        c379630Enm.LJIILIIL = followRelationModel;
        AbstractC380560EpH abstractC380560EpHLIZ4 = from.LIZ(UCTable.BASIC_USER);
        if ((abstractC380560EpHLIZ4 instanceof C381400Eqd) && (c381400Eqd = (C381400Eqd) abstractC380560EpHLIZ4) != null) {
            basicUserModelLJIIIIZZ = C381540Eqr.LJIIIIZZ(C381540Eqr.LJII(c381400Eqd));
        } else {
            basicUserModelLJIIIIZZ = null;
        }
        c379630Enm.LIZJ = basicUserModelLJIIIIZZ;
        AbstractC380560EpH abstractC380560EpHLIZ5 = from.LIZ(UCTable.COLOR_RING);
        if ((abstractC380560EpHLIZ5 instanceof C381460Eqj) && (c381460Eqj = (C381460Eqj) abstractC380560EpHLIZ5) != null) {
            colorRingModelLJIIIIZZ = C381490Eqm.LJIIIIZZ(C381490Eqm.LJII(c381460Eqj));
        } else {
            colorRingModelLJIIIIZZ = null;
        }
        c379630Enm.LJI = colorRingModelLJIIIIZZ;
        AbstractC380560EpH abstractC380560EpHLIZ6 = from.LIZ(UCTable.CLOSE_FRIEND);
        if ((abstractC380560EpHLIZ6 instanceof C381420Eqf) && (c381420Eqf = (C381420Eqf) abstractC380560EpHLIZ6) != null) {
            CloseFriendIdlModel from3 = C381430Eqg.LJII(c381420Eqf);
            Intrinsics.checkNotNullParameter(from3, "from");
            closeFriendModel = new CloseFriendModel();
            closeFriendModel.copyFrom(from3);
        } else {
            closeFriendModel = null;
        }
        c379630Enm.LJII = closeFriendModel;
        AbstractC380560EpH abstractC380560EpHLIZ7 = from.LIZ(UCTable.BLOCK);
        if ((abstractC380560EpHLIZ7 instanceof C380420Ep3) && (c380420Ep3 = (C380420Ep3) abstractC380560EpHLIZ7) != null) {
            PrivacyIdlModel privacyIdlModel = new PrivacyIdlModel();
            privacyIdlModel.setOriginUid(c380420Ep3.LIZLLL);
            blockModel = new BlockModel();
            blockModel.setOriginUid(privacyIdlModel.getOriginUid());
        } else {
            blockModel = null;
        }
        c379630Enm.LJIIIIZZ = blockModel;
        AbstractC380560EpH abstractC380560EpHLIZ8 = from.LIZ(UCTable.REVERSE_BLOCK);
        if ((abstractC380560EpHLIZ8 instanceof C380380Eoz) && (c380380Eoz = (C380380Eoz) abstractC380560EpHLIZ8) != null) {
            reverseBlockModelLJIIIIZZ = C380160Eod.LJIIIIZZ(C380160Eod.LJII(c380380Eoz));
        } else {
            reverseBlockModelLJIIIIZZ = null;
        }
        c379630Enm.LJIIIZ = reverseBlockModelLJIIIIZZ;
        AbstractC380560EpH abstractC380560EpHLIZ9 = from.LIZ(UCTable.NOT_SHOW);
        if ((abstractC380560EpHLIZ9 instanceof C380440Ep5) && (c380440Ep5 = (C380440Ep5) abstractC380560EpHLIZ9) != null) {
            PrivacyIdlModel privacyIdlModel2 = new PrivacyIdlModel();
            privacyIdlModel2.setOriginUid(c380440Ep5.LIZLLL);
            notShowModel = new NotShowModel();
            notShowModel.setOriginUid(privacyIdlModel2.getOriginUid());
        } else {
            notShowModel = null;
        }
        c379630Enm.LJIIJ = notShowModel;
        AbstractC380560EpH abstractC380560EpHLIZ10 = from.LIZ(UCTable.NOT_OTHER_SHOW);
        if ((abstractC380560EpHLIZ10 instanceof C380430Ep4) && (c380430Ep4 = (C380430Ep4) abstractC380560EpHLIZ10) != null) {
            PrivacyIdlModel privacyIdlModel3 = new PrivacyIdlModel();
            privacyIdlModel3.setOriginUid(c380430Ep4.LIZLLL);
            notOtherShowModel = new NotOtherShowModel();
            notOtherShowModel.setOriginUid(privacyIdlModel3.getOriginUid());
        } else {
            notOtherShowModel = null;
        }
        c379630Enm.LJIIJJI = notOtherShowModel;
        AbstractC380560EpH abstractC380560EpHLIZ11 = from.LIZ(UCTable.REVERSE_NOT_OTHER_SHOW);
        if ((abstractC380560EpHLIZ11 instanceof C380390Ep0) && (c380390Ep0 = (C380390Ep0) abstractC380560EpHLIZ11) != null) {
            reverseNotOtherShowModelLJIIIIZZ = C380170Eoe.LJIIIIZZ(C380170Eoe.LJII(c380390Ep0));
        } else {
            reverseNotOtherShowModelLJIIIIZZ = null;
        }
        c379630Enm.LJIIL = reverseNotOtherShowModelLJIIIIZZ;
        AbstractC380560EpH abstractC380560EpHLIZ12 = from.LIZ(UCTable.MATE);
        if ((abstractC380560EpHLIZ12 instanceof C380410Ep2) && (c380410Ep2 = (C380410Ep2) abstractC380560EpHLIZ12) != null) {
            MateIdlModel from4 = C379860Eo9.LJII(c380410Ep2);
            Intrinsics.checkNotNullParameter(from4, "from");
            mateModel = new MateModel();
            mateModel.copyFrom(from4);
        } else {
            mateModel = null;
        }
        c379630Enm.LIZLLL = mateModel;
        AbstractC380560EpH abstractC380560EpHLIZ13 = from.LIZ(UCTable.BASIC_USER_V2);
        if ((abstractC380560EpHLIZ13 instanceof C381410Eqe) && (c381410Eqe = (C381410Eqe) abstractC380560EpHLIZ13) != null) {
            BasicUserV2IdlModel from5 = C381530Eqq.LJII(c381410Eqe);
            Intrinsics.checkNotNullParameter(from5, "from");
            basicUserV2Model = new BasicUserV2Model();
            basicUserV2Model.copyFrom(from5);
        } else {
            basicUserV2Model = null;
        }
        c379630Enm.LJ = basicUserV2Model;
        AbstractC380560EpH abstractC380560EpHLIZ14 = from.LIZ(UCTable.FAMILIAR_CONFIDENCE);
        if ((abstractC380560EpHLIZ14 instanceof C380400Ep1) && (c380400Ep1 = (C380400Ep1) abstractC380560EpHLIZ14) != null) {
            FamiliarConfidenceIdlModel from6 = C380000EoN.LJII(c380400Ep1);
            Intrinsics.checkNotNullParameter(from6, "from");
            familiarConfidenceModel = new FamiliarConfidenceModel();
            familiarConfidenceModel.copyFrom(from6);
        }
        c379630Enm.LJFF = familiarConfidenceModel;
        return c379630Enm;
    }

    public static BaseIdlModel LIZJ(UCTable table, MixRowData from) {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(from, "from");
        switch (C379900EoD.LIZ[table.ordinal()]) {
            case 7:
                return from.getBlock();
            case 8:
                return from.getReverseBlock();
            case 9:
                return from.getNotShow();
            case 10:
                return from.getNotOtherShow();
            case 11:
                return from.getReverseNotOtherShow();
            case 12:
                return from.getMate();
            case 13:
                return from.getBasicUserV2();
            case 14:
                return from.getFamiliarConfidence();
            default:
                return null;
        }
    }

    public static MixRowData LIZ(String str, String str2) {
        if (str2 != null && str2.length() != 0 && str != null && str.length() != 0) {
            if (Intrinsics.areEqual(str, UCTable.BLOCK.getIdlTableName())) {
                PrivacyIdlModel privacyIdlModel = new PrivacyIdlModel();
                privacyIdlModel.setOriginUid(str2);
                return new MixRowData(0, privacyIdlModel, null, null, null, null);
            }
            if (Intrinsics.areEqual(str, UCTable.NOT_OTHER_SHOW.getIdlTableName())) {
                PrivacyIdlModel privacyIdlModel2 = new PrivacyIdlModel();
                privacyIdlModel2.setOriginUid(str2);
                return new MixRowData(0, null, null, null, privacyIdlModel2, null);
            }
            if (Intrinsics.areEqual(str, UCTable.NOT_SHOW.getIdlTableName())) {
                PrivacyIdlModel privacyIdlModel3 = new PrivacyIdlModel();
                privacyIdlModel3.setOriginUid(str2);
                return new MixRowData(0, null, null, privacyIdlModel3, null, null);
            }
            if (Intrinsics.areEqual(str, UCTable.REVERSE_BLOCK.getIdlTableName())) {
                PrivacyIdlModel privacyIdlModel4 = new PrivacyIdlModel();
                byte[] bytes = str2.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                privacyIdlModel4.setOriginUid(C453470Hja.LIZLLL(bytes));
                return new MixRowData(0, null, privacyIdlModel4, null, null, null);
            }
            if (Intrinsics.areEqual(str, UCTable.REVERSE_NOT_OTHER_SHOW.getIdlTableName())) {
                PrivacyIdlModel privacyIdlModel5 = new PrivacyIdlModel();
                byte[] bytes2 = str2.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                privacyIdlModel5.setOriginUid(C453470Hja.LIZLLL(bytes2));
                return new MixRowData(0, null, null, null, null, privacyIdlModel5);
            }
            return null;
        }
        return null;
    }

    public static AbstractC380560EpH LIZIZ(UCTable table, MixRowData mixRowData) {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(mixRowData, "mixRowData");
        switch (C379900EoD.LIZ[table.ordinal()]) {
            case 7:
                PrivacyIdlModel block = mixRowData.getBlock();
                if (block == null) {
                    return null;
                }
                C380420Ep3 c380420Ep3 = new C380420Ep3();
                C380090EoW.LJI(block, c380420Ep3);
                return c380420Ep3;
            case 8:
                PrivacyIdlModel reverseBlock = mixRowData.getReverseBlock();
                if (reverseBlock == null) {
                    return null;
                }
                C380380Eoz c380380Eoz = new C380380Eoz();
                C380160Eod.LJI(reverseBlock, c380380Eoz);
                return c380380Eoz;
            case 9:
                PrivacyIdlModel notShow = mixRowData.getNotShow();
                if (notShow == null) {
                    return null;
                }
                C380440Ep5 c380440Ep5 = new C380440Ep5();
                C380220Eoj.LJI(notShow, c380440Ep5);
                return c380440Ep5;
            case 10:
                PrivacyIdlModel notOtherShow = mixRowData.getNotOtherShow();
                if (notOtherShow == null) {
                    return null;
                }
                C380430Ep4 c380430Ep4 = new C380430Ep4();
                C380110EoY.LJI(notOtherShow, c380430Ep4);
                return c380430Ep4;
            case 11:
                PrivacyIdlModel reverseNotOtherShow = mixRowData.getReverseNotOtherShow();
                if (reverseNotOtherShow == null) {
                    return null;
                }
                C380390Ep0 c380390Ep0 = new C380390Ep0();
                C380170Eoe.LJI(reverseNotOtherShow, c380390Ep0);
                return c380390Ep0;
            case 12:
                MateIdlModel mate = mixRowData.getMate();
                if (mate == null) {
                    return null;
                }
                C380410Ep2 c380410Ep2 = new C380410Ep2();
                C379860Eo9.LJI(mate, c380410Ep2);
                return c380410Ep2;
            case 13:
                BasicUserV2IdlModel basicUserV2 = mixRowData.getBasicUserV2();
                if (basicUserV2 == null) {
                    return null;
                }
                C381410Eqe c381410Eqe = new C381410Eqe();
                C381530Eqq.LJI(basicUserV2, c381410Eqe);
                return c381410Eqe;
            case 14:
                FamiliarConfidenceIdlModel familiarConfidence = mixRowData.getFamiliarConfidence();
                if (familiarConfidence == null) {
                    return null;
                }
                C380400Ep1 c380400Ep1 = new C380400Ep1();
                C380000EoN.LJI(familiarConfidence, c380400Ep1);
                return c380400Ep1;
            default:
                return null;
        }
    }
}
