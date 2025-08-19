package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.shortvideo.NationalTask;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.Mission;
import java.util.ArrayList;
import org.json.JSONException;

/* renamed from: X.0Tgl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757480Tgl {
    public static final /* synthetic */ int LIZ = 0;

    public static CommerceModel LIZ(String str, String str2) {
        Object objFromJson;
        AVChallenge aVChallenge;
        CommerceModel commerceModel = null;
        if (!TextUtils.isEmpty(str)) {
            objFromJson = GsonProtectorUtils.fromJson(C09E0.LIZ(), str, (Class<Object>) AVNationalTask.class);
        } else {
            objFromJson = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            aVChallenge = (AVChallenge) GsonProtectorUtils.fromJson(C09E0.LIZ(), str2, AVChallenge.class);
        } else {
            aVChallenge = null;
        }
        if (objFromJson != null) {
            commerceModel = new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
            Mission mission = commerceModel.getMission();
            if (mission == null) {
                mission = new Mission(null, null, null, false, false, true, null);
            }
            commerceModel.setMission(mission);
            try {
                commerceModel.setTaskId(((AVNationalTask) objFromJson).getId());
                Mission mission2 = commerceModel.getMission();
                if (mission2 != null) {
                    mission2.setId(((AVNationalTask) objFromJson).getMissionId());
                    mission2.setName(((AVNationalTask) objFromJson).getMissionName());
                    mission2.setType(((AVNationalTask) objFromJson).getMissionType());
                }
                if (((AVNationalTask) objFromJson).getAnchor() != null) {
                    commerceModel.setAnchor(C1346890l2q.LIZ(((AVNationalTask) objFromJson).getAnchor()));
                    return commerceModel;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.com115", "hcom7dflivrecp", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else if (aVChallenge != null) {
            NationalTask nationalTaskLIZJ = C702220RZp.LIZJ(aVChallenge);
            try {
                CommerceModel commerceModel2 = new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
                Mission mission3 = commerceModel2.getMission();
                if (mission3 == null) {
                    mission3 = new Mission(null, null, null, false, false, true, null);
                }
                commerceModel2.setMission(mission3);
                commerceModel2.setTaskId(nationalTaskLIZJ.getTaskId());
                Mission mission4 = commerceModel2.getMission();
                if (mission4 != null) {
                    mission4.setId(nationalTaskLIZJ.getTaskId());
                    mission4.setType("3");
                }
                if (nationalTaskLIZJ.getAnchor() != null) {
                    commerceModel2.setAnchor(C1346890l2q.LIZ(nationalTaskLIZJ.getAnchor()));
                }
                return commerceModel2;
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv3.com115", "hcom7dflivrecp", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return null;
            }
        }
        return commerceModel;
    }
}
