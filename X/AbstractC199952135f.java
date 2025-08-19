package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.groot.model.QuestionCache;
import com.ss.android.ugc.aweme.groot.model.QuestionnaireInfo;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.EcoSystemSurveyInfo;
import com.ss.ugc.clientai.core.api.SmartService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.135f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC199952135f extends SmartService implements InterfaceC19936012sd {
    public int e;
    public int f;
    public boolean g;
    public List<String> h;
    public boolean i;
    public boolean j;
    public ArrayList<String> k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public ConcurrentHashMap<String, Object> f4078m;
    public String n;
    public Aweme o;
    public ConcurrentHashMap<String, Object> p;

    public abstract C19910112oS[] LJIJJLI();

    public abstract /* synthetic */ void onSmartCommonEvent(String str, C19948512ue c19948512ue);

    public final void LJIILJJIL() {
        if (!this.g) {
            this.g = true;
            C20010613Bd.LIZIZ(new Runnable() { // from class: X.12sW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC199952135f abstractC199952135f = this.a;
                    List<String> list = abstractC199952135f.h;
                    if (list != null) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            C19910112oS c19910112oSLJIILL = abstractC199952135f.LJIILL((String) it.next());
                            if (c19910112oSLJIILL != null) {
                                MLCommonService.Companion.getClass();
                                C03W1.LIZ.removeCommonEventListener(c19910112oSLJIILL.LIZJ, abstractC199952135f);
                            }
                        }
                    }
                }
            });
        }
    }

    public final ArrayList<String> LJIJI() {
        ArrayList<String> arrayList = this.k;
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList<String> arrayList2 = new ArrayList<>();
        String[] strArrLJII = C199926134f.LJII("questionnaire_shown_tasks");
        if (strArrLJII == null) {
            strArrLJII = new String[0];
        }
        for (String str : strArrLJII) {
            arrayList2.add(str);
            if (arrayList2.size() > 4) {
                break;
            }
        }
        this.k = arrayList2;
        return arrayList2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC199952135f(String name) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
    }

    public final C19910112oS LJIILL(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        for (C19910112oS c19910112oS : LJIJJLI()) {
            if (Intrinsics.areEqual(action, c19910112oS.LIZ)) {
                return c19910112oS;
            }
        }
        return null;
    }

    public final C19910112oS LJIILLIIL(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        for (C19910112oS c19910112oS : LJIJJLI()) {
            if (Intrinsics.areEqual(event, c19910112oS.LIZJ)) {
                return c19910112oS;
            }
        }
        return null;
    }

    public final boolean LJIJJ(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        if (this.j) {
            return false;
        }
        return LJIJI().contains(taskId);
    }

    public final void LJIL(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        if (this.j) {
            return;
        }
        ArrayList<String> arrayListLJIJI = LJIJI();
        if (!arrayListLJIJI.contains(taskId)) {
            arrayListLJIJI.add(0, taskId);
            C199926134f.LJIILJJIL("questionnaire_shown_tasks", (String[]) arrayListLJIJI.toArray(new String[0]));
        }
    }

    public final ConcurrentHashMap<String, Object> LJIJ(QuestionCache questionnaire) throws JSONException {
        String aid;
        Intrinsics.checkNotNullParameter(questionnaire, "questionnaire");
        if (!Intrinsics.areEqual(this.l, questionnaire.getTaskId())) {
            ConcurrentHashMap<String, Object> concurrentHashMap = new ConcurrentHashMap<>();
            String strLJJLIIIJLLLLLLLZ = questionnaire.LJJLIIIJLLLLLLLZ();
            if (strLJJLIIIJLLLLLLLZ != null && !TextUtils.isEmpty(strLJJLIIIJLLLLLLLZ) && !TextUtils.equals(strLJJLIIIJLLLLLLLZ, "null")) {
                concurrentHashMap.put("interact_rule", new JSONObject(strLJJLIIIJLLLLLLLZ));
            }
            QuestionnaireInfo questionnaireInfoLJJLJ = questionnaire.LJJLJ();
            if (questionnaireInfoLJJLJ != null) {
                JSONObject jSONObject = new JSONObject();
                if (this.i) {
                    jSONObject.putOpt("schema", questionnaireInfoLJJLJ.getSchema());
                    jSONObject.putOpt(MiPushMessage.KEY_EXTRA, questionnaireInfoLJJLJ.getExtra());
                    jSONObject.putOpt("fe_data", questionnaireInfoLJJLJ.getFeData());
                }
                concurrentHashMap.put("questionnaire", jSONObject);
            }
            Aweme awemeLJJLIIJ = questionnaire.LJJLIIJ();
            if (awemeLJJLIIJ != null) {
                aid = awemeLJJLIIJ.getAid();
            } else {
                aid = null;
            }
            concurrentHashMap.put("has_aweme", Boolean.valueOf(!TextUtils.isEmpty(aid)));
            this.l = questionnaire.getTaskId();
            this.f4078m = concurrentHashMap;
        }
        return this.f4078m;
    }

    public final ConcurrentHashMap<String, Object> LJIIZILJ(String awemeId) throws JSONException {
        String nickname;
        boolean z;
        boolean zIsHardAd;
        long jLongValue;
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        if (!Intrinsics.areEqual(this.n, awemeId)) {
            ConcurrentHashMap<String, Object> concurrentHashMap = new ConcurrentHashMap<>();
            Aweme awemeLIZ = C19948912ui.LIZ(awemeId);
            if (awemeLIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ml#");
                sb.append(this.c);
                StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getCacheAwemeInput in aweme:");
                sb2.append(awemeLIZ.getAid());
                sb2.append('-');
                User author = awemeLIZ.getAuthor();
                if (author != null) {
                    nickname = author.getNickname();
                } else {
                    nickname = null;
                }
                sb2.append(nickname);
                sb2.append(" ecoSystemSurveyInfo:");
                boolean enableSimilarAd = false;
                if (awemeLIZ.ecoSystemSurveyInfo != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb2.append(z);
                StringBuilderCache.release(sb2);
                EcoSystemSurveyInfo ecoSystemSurveyInfo = awemeLIZ.ecoSystemSurveyInfo;
                if (ecoSystemSurveyInfo != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("insert_tag_list", ecoSystemSurveyInfo.insertTagList);
                    jSONObject.putOpt("sati_score", ecoSystemSurveyInfo.satiScore);
                    jSONObject.putOpt(MiPushMessage.KEY_EXTRA, ecoSystemSurveyInfo.extra);
                    concurrentHashMap.put("eco_system_survey_info", jSONObject);
                }
                concurrentHashMap.put("awemeType", Integer.valueOf(awemeLIZ.getAwemeType()));
                concurrentHashMap.put("isAd", Boolean.valueOf(awemeLIZ.isAd()));
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZ);
                if (awemeRawAdLIZIZ != null) {
                    zIsHardAd = awemeRawAdLIZIZ.isHardAd();
                } else {
                    zIsHardAd = false;
                }
                concurrentHashMap.put("isHardAd", Boolean.valueOf(zIsHardAd));
                concurrentHashMap.put("isEcomAweme", Boolean.valueOf(awemeLIZ.isEcomAweme()));
                concurrentHashMap.put("isVr", Boolean.valueOf(awemeLIZ.isVr()));
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLIZ);
                if (awemeRawAdLIZIZ2 != null) {
                    enableSimilarAd = awemeRawAdLIZIZ2.getEnableSimilarAd();
                }
                concurrentHashMap.put("isSimilarAd", Boolean.valueOf(enableSimilarAd));
                AwemeStatistics statistics = awemeLIZ.getStatistics();
                if (statistics != null) {
                    concurrentHashMap.put("likeCount", Long.valueOf(statistics.getDiggCount()));
                    concurrentHashMap.put("commentCount", Long.valueOf(statistics.getCommentCount()));
                    concurrentHashMap.put("forwardCount", Long.valueOf(statistics.getForwardCount()));
                    concurrentHashMap.put("downloadCount", Long.valueOf(statistics.getDownloadCount()));
                    concurrentHashMap.put("playCount", Long.valueOf(statistics.getPlayCount()));
                    concurrentHashMap.put("shareCount", Long.valueOf(statistics.getShareCount()));
                    concurrentHashMap.put("collectCount", Long.valueOf(statistics.getCollectCount()));
                    concurrentHashMap.put("recommendCount", Long.valueOf(statistics.recommendCount));
                    Long l = statistics.admireCount;
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = -1;
                    }
                    concurrentHashMap.put("admireCount", Long.valueOf(jLongValue));
                }
                this.n = awemeId;
                this.o = awemeLIZ;
                this.p = concurrentHashMap;
            }
        }
        return this.p;
    }
}
