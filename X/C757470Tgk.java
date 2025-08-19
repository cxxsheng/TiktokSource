package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.TaskMentionedUser;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.NationalTask;
import com.ss.android.ugc.aweme.shortvideo.model.AVTextExtraStructHelper;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.Mission;
import com.ss.ugc.aweme.creative.PublishModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Tgk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757470Tgk {
    @JvmStatic
    public static final void LIZ(BaseShortVideoContext editModel, String str) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        DraftMonitorLog.LIZIZ(O.C("filterLiveCommerceDataAndTitle  liveMissionParmas = ", str));
        if (str != null && str.length() != 0) {
            try {
                String strOptString = new JSONObject(str).optString("nationalTask");
                if (!TextUtils.isEmpty(strOptString)) {
                    editModel.nationalTaskId = ((AVNationalTask) C09E0.LIZ().fromJson(strOptString, AVNationalTask.class)).getId();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.liv187", "fil1taid", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @JvmStatic
    public static final void LIZJ(String str, PublishModel publishModel) {
        AVNationalTask aVNationalTask;
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        if (str != null && str.length() != 0) {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("nationalTask");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String strOptString2 = jSONObject.optString("avChallenge");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            AVChallenge aVChallenge = null;
            if (!TextUtils.isEmpty(strOptString)) {
                aVNationalTask = (AVNationalTask) GsonProtectorUtils.fromJson(C2325508x8.LIZIZ(), strOptString, AVNationalTask.class);
            } else {
                aVNationalTask = null;
            }
            if (!TextUtils.isEmpty(strOptString2)) {
                aVChallenge = (AVChallenge) GsonProtectorUtils.fromJson(C2325508x8.LIZIZ(), strOptString2, AVChallenge.class);
            }
            if (aVNationalTask != null) {
                if (!C410370FwG.LIZ(aVNationalTask.getChallengeNames()) || !C410370FwG.LIZ(aVNationalTask.getMentionedUsers())) {
                    StringBuilder sb = new StringBuilder();
                    if (!C410370FwG.LIZ(aVNationalTask.getChallengeNames())) {
                        List<String> challengeNames = aVNationalTask.getChallengeNames();
                        Intrinsics.checkNotNull(challengeNames);
                        for (String str2 : challengeNames) {
                            sb.append("#");
                            sb.append(str2);
                            sb.append(" ");
                        }
                    }
                    if (!C410370FwG.LIZ(aVNationalTask.getMentionedUsers())) {
                        ArrayList arrayList = new ArrayList();
                        List<TaskMentionedUser> mentionedUsers = aVNationalTask.getMentionedUsers();
                        Intrinsics.checkNotNull(mentionedUsers);
                        for (TaskMentionedUser taskMentionedUser : mentionedUsers) {
                            if (!TextUtils.isEmpty(taskMentionedUser.getNickname())) {
                                int length = sb.length();
                                sb.append("@");
                                sb.append(taskMentionedUser.getNickname());
                                sb.append(" ");
                                int length2 = sb.length() - 1;
                                String userId = taskMentionedUser.getUserId();
                                if (userId == null) {
                                    userId = "";
                                }
                                arrayList.add(AVTextExtraStructHelper.LIZ(length, length2, userId, taskMentionedUser.getSecUid()));
                            }
                        }
                        publishModel.setTextExtra(arrayList);
                    }
                    publishModel.setText(sb.toString());
                    return;
                }
                return;
            }
            if (aVChallenge != null) {
                C701580RXd.LIZ = aVChallenge;
                List<TaskMentionedUser> mentionedUsers2 = C702220RZp.LIZJ(aVChallenge).getMentionedUsers();
                if (!TextUtils.isEmpty(aVChallenge.getChallengeName()) || !C410370FwG.LIZ(mentionedUsers2)) {
                    StringBuilder sb2 = new StringBuilder();
                    if (!TextUtils.isEmpty(aVChallenge.getChallengeName())) {
                        sb2.append("#");
                        sb2.append(aVChallenge.getChallengeName());
                        sb2.append(" ");
                    }
                    if (!C410370FwG.LIZ(mentionedUsers2)) {
                        ArrayList arrayList2 = new ArrayList();
                        Intrinsics.checkNotNull(mentionedUsers2);
                        for (TaskMentionedUser taskMentionedUser2 : mentionedUsers2) {
                            if (taskMentionedUser2 != null) {
                                String nickname = taskMentionedUser2.getNickname();
                                if (!TextUtils.isEmpty(nickname)) {
                                    sb2.append("@");
                                    sb2.append(nickname);
                                    sb2.append(" ");
                                    int iIndexOf = sb2.indexOf(nickname) - 1;
                                    Intrinsics.checkNotNull(nickname);
                                    int length3 = iIndexOf + 1 + nickname.length();
                                    String userId2 = taskMentionedUser2.getUserId();
                                    if (userId2 == null) {
                                        userId2 = "";
                                    }
                                    arrayList2.add(AVTextExtraStructHelper.LIZ(iIndexOf, length3, userId2, taskMentionedUser2.getSecUid()));
                                }
                            }
                        }
                        publishModel.setTextExtra(arrayList2);
                    }
                    publishModel.setText(sb2.toString());
                }
            }
        }
    }

    public static CommerceModel LIZIZ(String str, String str2, CommerceModel commerceModel) {
        Object objFromJson;
        CommerceModel commerceModel2 = commerceModel;
        if (commerceModel2 == null) {
            commerceModel2 = new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
        }
        AVChallenge aVChallenge = null;
        if (!TextUtils.isEmpty(str)) {
            objFromJson = GsonProtectorUtils.fromJson(C2325508x8.LIZIZ(), str, (Class<Object>) AVNationalTask.class);
        } else {
            objFromJson = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            aVChallenge = (AVChallenge) GsonProtectorUtils.fromJson(C2325508x8.LIZIZ(), str2, AVChallenge.class);
        }
        if (objFromJson != null) {
            Mission mission = commerceModel2.getMission();
            if (mission == null) {
                mission = new Mission(null, null, null, false, false, true, null);
            }
            commerceModel2.setMission(mission);
            try {
                commerceModel2.setTaskId(((AVNationalTask) objFromJson).getId());
                Mission mission2 = commerceModel2.getMission();
                if (mission2 != null) {
                    mission2.setId(((AVNationalTask) objFromJson).getMissionId());
                    mission2.setName(((AVNationalTask) objFromJson).getMissionName());
                    mission2.setType(((AVNationalTask) objFromJson).getMissionType());
                }
                if (((AVNationalTask) objFromJson).getAnchor() != null) {
                    commerceModel2.setAnchor(C1346890l2q.LIZ(((AVNationalTask) objFromJson).getAnchor()));
                    return commerceModel2;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.liv187", "hcom7dflivrecp", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else if (aVChallenge != null) {
            NationalTask nationalTaskLIZJ = C702220RZp.LIZJ(aVChallenge);
            try {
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
                    return commerceModel2;
                }
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.edi.liv187", "hcom7dflivrecp", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return commerceModel2;
            }
        }
        return commerceModel2;
    }
}
