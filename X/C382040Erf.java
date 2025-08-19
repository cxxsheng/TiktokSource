package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.ugc.aweme.MateRelationStructData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Erf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382040Erf {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ() {
        return ABManager.getInstance().getBooleanValue(true, "uc_mate_support_single_relation_enable", 31744, false);
    }

    public static void LJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        RelationLog.i("mate_relation", msg);
    }

    public static MateRelationStructData LIZ(int i) {
        int i2;
        int i3;
        MateRelationStructData mateRelationStructData = new MateRelationStructData();
        int i4 = 0;
        if (i == 3) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        mateRelationStructData.setMateStatus(i2);
        if (i == 1) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        mateRelationStructData.setMateApplyForward(i3);
        if (i == 2) {
            i4 = 1;
        }
        mateRelationStructData.setMateApplyReverse(i4);
        return mateRelationStructData;
    }

    public static Boolean LIZLLL(User user) {
        MateRelationStructData mateRelation;
        if (user != null && (mateRelation = user.getMateRelation()) != null) {
            int mateStatus = mateRelation.getMateStatus();
            boolean z = true;
            if (mateStatus != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        return null;
    }

    public static Integer LIZIZ(MateRelationStructData from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (from.getMateStatus() == 1) {
            return 3;
        }
        if (from.getMateApplyForward() == 1) {
            return 1;
        }
        if (from.getMateApplyReverse() == 1) {
            return 2;
        }
        return null;
    }
}
