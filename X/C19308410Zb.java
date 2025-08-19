package X;

import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.ugc.aweme.MateRelationStructData;

/* renamed from: X.10Zb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19308410Zb {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(User user) {
        MateRelationStructData mateRelation;
        if (user != null && (mateRelation = user.getMateRelation()) != null) {
            mateRelation.setMateApplyForward(0);
        }
    }

    public static void LIZIZ(User user) {
        MateRelationStructData mateRelation = user.getMateRelation();
        if (mateRelation != null) {
            mateRelation.setMateApplyReverse(0);
        }
    }

    public static String LIZJ(MateRelationStructData mateRelationStructData) {
        if (LJ(mateRelationStructData)) {
            return "add_pass";
        }
        if (LIZLLL(mateRelationStructData)) {
            return "applied";
        }
        return "add_friend";
    }

    public static boolean LIZLLL(MateRelationStructData mateRelationStructData) {
        if (mateRelationStructData.getMateStatus() == 0 && mateRelationStructData.getMateApplyReverse() == 0 && mateRelationStructData.getMateApplyForward() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LJ(MateRelationStructData mateRelationStructData) {
        if (mateRelationStructData.getMateStatus() == 0 && mateRelationStructData.getMateApplyForward() == 0 && mateRelationStructData.getMateApplyReverse() == 1) {
            return true;
        }
        return false;
    }

    public static void LJFF(User user) {
        MateRelationStructData mateRelation;
        if (user != null && (mateRelation = user.getMateRelation()) != null) {
            mateRelation.setMateStatus(0);
            mateRelation.setMateCreateTime(0L);
        }
    }

    public static void LJI(User user, MateRelationStructData mateRelationStructData) {
        if (mateRelationStructData == null) {
            return;
        }
        if (user.getMateRelation() == null) {
            user.setMateRelation(new MateRelationStructData());
        }
        MateRelationStructData mateRelation = user.getMateRelation();
        if (mateRelation != null) {
            mateRelation.setMateStatus(mateRelationStructData.getMateStatus());
            mateRelation.setMateApplyForward(mateRelationStructData.getMateApplyForward());
            mateRelation.setMateApplyReverse(mateRelationStructData.getMateApplyReverse());
            long mateCreateTime = 0;
            if (mateRelationStructData.getMateStatus() != 1) {
                RelationLog.i("OperateMateUtils", "updateMateCreateTime 非好友,还原时间");
            } else if (mateRelationStructData.getMateCreateTime() == 0) {
                RelationLog.i("OperateMateUtils", "updateMateCreateTime 好友&无有效时间,获取当前时间");
                mateCreateTime = NetworkUtils.getServerTime();
            } else {
                RelationLog.i("OperateMateUtils", "updateMateCreateTime 好友&有效时间,直接使用");
                mateCreateTime = mateRelationStructData.getMateCreateTime();
            }
            mateRelation.setMateCreateTime(mateCreateTime);
        }
    }
}
