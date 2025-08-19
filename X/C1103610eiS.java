package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0eiS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103610eiS {
    public static final Gson LIZ = new Gson();

    public static C1103650eiW LIZIZ(ActionTaskModel actionTaskModel) {
        String string;
        String string2;
        if (actionTaskModel != null) {
            try {
                JSONObject cacheJson = actionTaskModel.getCacheJson();
                if (cacheJson != null) {
                    string2 = JSONObjectProtectorUtils.getString(cacheJson, "data");
                } else {
                    string2 = null;
                }
                return (C1103650eiW) LIZ.fromJson(string2, C1103650eiW.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.com20.vid4.ut.vid98", "gvitaf", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("VideoTaskLuckyDogHelper", O.C("getVideoTaskFrom:", e.getMessage()));
                JSONObject cacheJson2 = actionTaskModel.getCacheJson();
                if (cacheJson2 != null) {
                    string = JSONObjectProtectorUtils.getString(cacheJson2, "data");
                } else {
                    string = null;
                }
                ALog.e("VideoTaskLuckyDogHelper", O.C("getVideoTaskFrom:", string));
            }
        }
        return null;
    }

    public static ActionTaskModel LIZ(C1103650eiW c1103650eiW) throws JSONException {
        try {
            C1103580eiP c1103580eiP = c1103650eiW.LIZ;
            if (c1103580eiP != null) {
                String json = LIZ.toJson(c1103650eiW);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("data", json);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c1103650eiW.LIZIZ);
                sb.append('-');
                sb.append(c1103580eiP.getTaskKey());
                String strRelease = StringBuilderCache.release(sb);
                String strLJI = c1103580eiP.LIZIZ.LJI();
                String str = "";
                if (strLJI == null) {
                    strLJI = "";
                }
                String strLIZJ = c1103580eiP.LIZIZ.LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                String strLIZIZ = c1103580eiP.LIZIZ.LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                JSONObject jSONObject2 = new JSONObject();
                String strLIZLLL = c1103580eiP.LIZIZ.LIZLLL();
                if (strLIZLLL != null) {
                    str = strLIZLLL;
                }
                return new ActionTaskModel(strRelease, "watch_video", strLJI, strLIZJ, strLIZIZ, str, "", jSONObject2, jSONObject, null, null, null, null, 65024);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.com20.vid4.ut.vid98", "gfvita", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getFromVideoTask:");
            sb2.append(e.getMessage());
            ALog.e("VideoTaskLuckyDogHelper", StringBuilderCache.release(sb2));
            return null;
        }
    }
}
