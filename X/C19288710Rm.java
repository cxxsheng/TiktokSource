package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.MateRelationStructData;
import org.json.JSONObject;

/* renamed from: X.10Rm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19288710Rm {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(User user, String str, String str2) {
        MateRelationStructData mateRelation;
        MateRelationStructData mateRelation2;
        MateRelationStructData mateRelation3;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        if (user == null) {
            return;
        }
        C1DCZ c1dcz = C1DCZ.LIZIZ;
        int i = 1;
        if (!c1dcz.LIZ().LJI(user, "MateDataMonitor") || C19315810an.LIZJ(user)) {
            MateRelationStructData mateRelation4 = user.getMateRelation();
            if (mateRelation4 != null && mateRelation4.getMateApplyForward() == 1 && !C19315810an.LIZIZ(user)) {
                i = 2;
            } else {
                MateRelationStructData mateRelation5 = user.getMateRelation();
                if (mateRelation5 != null && mateRelation5.getMateApplyReverse() == 1 && !C19315810an.LJIIJ(user)) {
                    i = 3;
                } else if (c1dcz.LIZ().LJI(user, "MateDataMonitor") && (mateRelation3 = user.getMateRelation()) != null && mateRelation3.getMateApplyForward() == 1) {
                    i = 4;
                } else if (c1dcz.LIZ().LJI(user, "MateDataMonitor") && (mateRelation2 = user.getMateRelation()) != null && mateRelation2.getMateApplyReverse() == 1) {
                    i = 5;
                } else {
                    MateRelationStructData mateRelation6 = user.getMateRelation();
                    if (mateRelation6 == null || mateRelation6.getMateApplyForward() != 1 || (mateRelation = user.getMateRelation()) == null || mateRelation.getMateApplyReverse() != 1) {
                        return;
                    } else {
                        i = 6;
                    }
                }
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("user_id", user.getUid());
        jSONObject.put("follow_status", user.getFollowStatus());
        jSONObject.put("follower_status", user.getFollowerStatus());
        MateRelationStructData mateRelation7 = user.getMateRelation();
        if (mateRelation7 != null) {
            numValueOf = Integer.valueOf(mateRelation7.getMateApplyForward());
        } else {
            numValueOf = null;
        }
        jSONObject.put("mate_apply_forward", numValueOf);
        MateRelationStructData mateRelation8 = user.getMateRelation();
        if (mateRelation8 != null) {
            numValueOf2 = Integer.valueOf(mateRelation8.getMateApplyReverse());
        } else {
            numValueOf2 = null;
        }
        jSONObject.put("mate_apply_reverse", numValueOf2);
        MateRelationStructData mateRelation9 = user.getMateRelation();
        if (mateRelation9 != null) {
            numValueOf3 = Integer.valueOf(mateRelation9.getMateStatus());
        } else {
            numValueOf3 = null;
        }
        jSONObject.put("mate_status", numValueOf3);
        jSONObject.put(Scene.SCENE_SERVICE, str);
        jSONObject.put("log_id", str2);
        jSONObject.put("status", i);
        ApmAgent.monitorStatusAndEvent("mate_relation_valid_check", i, jSONObject, null, null);
    }
}
