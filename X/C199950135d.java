package X;

import Y.ACallableS133S0200000_40;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.groot.model.QuestionCache;
import com.ss.android.ugc.aweme.groot.service.IGrootFeedService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.impl.questionnaire.SmartFeedQuestionnaireConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.135d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199950135d extends AbstractC199952135f {
    public static final /* synthetic */ int C = 0;
    public String A;
    public Boolean B;
    public final C19910112oS[] q;
    public boolean r;
    public SmartFeedQuestionnaireConfig s;

    /* renamed from: t, reason: collision with root package name */
    public SmartService f4077t;
    public C131T u;
    public boolean v;
    public int w;
    public Aweme x;
    public QuestionCache y;
    public String z;

    @Override // X.AbstractC199952135f
    public final C19910112oS[] LJIJJLI() {
        return this.q;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIIZ() {
        SmartService smartService = this.f4077t;
        if (smartService != null) {
            smartService.LJIIIZ();
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        SmartService smartService = this.f4077t;
        if (smartService != null) {
            return smartService.LJII();
        }
        return null;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        LJJ();
        SmartService smartService = this.f4077t;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    public C199950135d() {
        super("smart_feed_questionnaire");
        this.q = new C19910112oS[]{new C19910112oS("Watch", 1, "play_first_frame"), new C19910112oS("Skip", 2, "play_skip"), new C19910112oS("DisLike", 3, "play_dislike"), new C19910112oS("Like", 4, "play_like"), new C19910112oS("Collect", 5, "play_favourite"), new C19910112oS("EcomAnchorClick", 6, "ecom_anchor_click"), new C19910112oS("PostComment", 11, "play_post_comment"), new C19910112oS("Follow", 12, "play_follow")};
    }

    public final void LJJ() {
        if (this.r) {
            return;
        }
        this.r = true;
        if (!C199967135u.LIZIZ) {
            C199967135u.LIZ = (SmartFeedQuestionnaireConfig) ABManager.getInstance().getValueSafely(true, "smart_feed_questionnaire", 31744, SmartFeedQuestionnaireConfig.class, null);
            C199967135u.LIZIZ = true;
        }
        SmartFeedQuestionnaireConfig smartFeedQuestionnaireConfig = C199967135u.LIZ;
        if (smartFeedQuestionnaireConfig == null) {
            return;
        }
        this.s = smartFeedQuestionnaireConfig;
        this.h = smartFeedQuestionnaireConfig.getTriggers();
        this.i = smartFeedQuestionnaireConfig.getUseQuestionnaireInfo();
        String scene = smartFeedQuestionnaireConfig.getScene();
        if (scene == null) {
            scene = "smart_feed_questionnaire";
        }
        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
        if (smartServiceLIZIZ == null) {
            return;
        }
        this.f4077t = smartServiceLIZIZ;
        smartServiceLIZIZ.LJFF(smartFeedQuestionnaireConfig.toSmartServiceConfig(scene));
        if (enable()) {
            this.j = smartFeedQuestionnaireConfig.isDebugOpen();
            MLCommonService.Companion.getClass();
            C03W1.LIZ.addCommonEventListener("questionnaire_show", this);
            List<String> list = this.h;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    C19910112oS c19910112oSLJIILL = LJIILL((String) it.next());
                    if (c19910112oSLJIILL != null) {
                        MLCommonService.Companion.getClass();
                        C03W1.LIZ.addCommonEventListener(c19910112oSLJIILL.LIZJ, this);
                    }
                }
            }
            C131T c131tLIZ = C19951012v3.LIZ(scene);
            if (c131tLIZ != null) {
                this.u = c131tLIZ;
            }
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final C19948512ue LIZLLL(String method, C19948512ue c19948512ue) {
        String strLJIIIZ;
        Intrinsics.checkNotNullParameter(method, "method");
        String nickname = null;
        if (!Intrinsics.areEqual(method, "shouldIgnoreShow")) {
            return null;
        }
        C19948512ue c19948512ue2 = new C19948512ue();
        Boolean bool = Boolean.FALSE;
        c19948512ue2.LJIIJJI(bool, "ignore");
        if (c19948512ue != null) {
            strLJIIIZ = c19948512ue.LJIIIZ("awemeId");
        } else {
            strLJIIIZ = null;
        }
        Aweme aweme = this.x;
        QuestionCache questionCache = this.y;
        String str = this.z;
        String str2 = this.A;
        if (strLJIIIZ != null && aweme != null && questionCache != null && str != null && str2 != null && Intrinsics.areEqual(strLJIIIZ, aweme.getAid())) {
            Boolean bool2 = this.B;
            if (bool2 != null) {
                c19948512ue2.LJIIJJI(bool2, "ignore");
            } else if (questionCache.LJJLJ() != null && Intrinsics.areEqual(str2, "3.1")) {
                int iHashCode = str.hashCode();
                if (iHashCode != -1680869110) {
                    if (iHashCode != 2368439) {
                        if (iHashCode == 2109876177 && str.equals("Follow")) {
                            User author = aweme.getAuthor();
                            if (author != null && !C19315810an.LIZIZ(author)) {
                                Boolean bool3 = Boolean.TRUE;
                                c19948512ue2.LJIIJJI(bool3, "ignore");
                                this.B = bool3;
                            } else {
                                this.B = bool;
                            }
                        }
                    } else if (str.equals("Like")) {
                        if (aweme.getDiggSelected() == 0) {
                            Boolean bool4 = Boolean.TRUE;
                            c19948512ue2.LJIIJJI(bool4, "ignore");
                            this.B = bool4;
                        } else {
                            this.B = bool;
                        }
                    }
                } else if (str.equals("Collect")) {
                    if (!aweme.isCollected()) {
                        Boolean bool5 = Boolean.TRUE;
                        c19948512ue2.LJIIJJI(bool5, "ignore");
                        this.B = bool5;
                    } else {
                        this.B = bool;
                    }
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shouldIgnoreShow action:");
            sb.append(str);
            sb.append(" version:");
            sb.append(str2);
            sb.append(" lastIgnore:");
            sb.append(bool2);
            sb.append(" lastShouldIgnoreShow:");
            sb.append(this.B);
            sb.append(' ');
            User author2 = aweme.getAuthor();
            if (author2 != null) {
                nickname = author2.getNickname();
            }
            sb.append(nickname);
            sb.append('-');
            sb.append(strLJIIIZ);
            sb.append(" isCollected:");
            sb.append(aweme.isCollected());
            sb.append(" diggSelected:");
            sb.append(aweme.getDiggSelected());
            sb.append(" result:");
            sb.append(c19948512ue2);
            StringBuilderCache.release(sb);
        }
        return c19948512ue2;
    }

    @Override // X.AbstractC199952135f, X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        String strLJIIIZ;
        SmartFeedQuestionnaireConfig smartFeedQuestionnaireConfig;
        final String strLJIIIZ2;
        String strLJJLIIIJLLLLLLLZ;
        Long lLJJLIIIJLJLI;
        int i;
        String str;
        Intrinsics.checkNotNullParameter(type, "type");
        if (c19948512ue != null) {
            strLJIIIZ = c19948512ue.LJIIIZ("enterType");
            if (strLJIIIZ == null) {
                strLJIIIZ = c19948512ue.LJIIIZ("enter_from");
            }
        } else {
            strLJIIIZ = null;
        }
        if (Intrinsics.areEqual(strLJIIIZ, "homepage_hot") && c19948512ue != null) {
            if (Intrinsics.areEqual(type, "play_dislike") && !Intrinsics.areEqual(c19948512ue.LIZIZ("enter_method"), "long_press")) {
                return;
            }
            if (Intrinsics.areEqual(type, "questionnaire_show")) {
                Object objLIZIZ = c19948512ue.LIZIZ("task_id");
                if ((objLIZIZ instanceof String) && (str = (String) objLIZIZ) != null && str.length() > 0) {
                    LJIL(str);
                    return;
                }
                return;
            }
            C19910112oS c19910112oSLJIILLIIL = LJIILLIIL(type);
            if (c19910112oSLJIILLIIL != null) {
                final String str2 = c19910112oSLJIILLIIL.LIZ;
                try {
                    if (!this.g && !this.a.isEmpty() && (smartFeedQuestionnaireConfig = this.s) != null) {
                        Aweme awemeLIZ = C19947612uV.LIZ(c19948512ue);
                        if (((awemeLIZ != null && (strLJIIIZ2 = awemeLIZ.getAid()) != null) || (strLJIIIZ2 = c19948512ue.LJIIIZ("awemeId")) != null) && enable()) {
                            int i2 = smartFeedQuestionnaireConfig.skipCount;
                            if (i2 > 0 && (i = this.e) < i2) {
                                this.e = i + 1;
                                return;
                            }
                            IGrootFeedService.LIZ.getClass();
                            final QuestionCache questionnaire = C1671130tTo.LIZIZ.LJFF(2, null);
                            Intrinsics.checkNotNullParameter(questionnaire, "questionnaire");
                            String taskId = questionnaire.getTaskId();
                            if (taskId != null && (strLJJLIIIJLLLLLLLZ = questionnaire.LJJLIIIJLLLLLLLZ()) != null && (lLJJLIIIJLJLI = questionnaire.LJJLIIIJLJLI()) != null) {
                                long jLongValue = lLJJLIIIJLJLI.longValue();
                                if (!TextUtils.isEmpty(taskId) && !TextUtils.isEmpty(strLJJLIIIJLLLLLLLZ)) {
                                    if (jLongValue - (System.currentTimeMillis() / 1000) >= 0 && !LJIJJ(taskId)) {
                                        SmartInputData smartInputData = new SmartInputData(0, 1, null);
                                        Map<String, Object> mapImportantMap = smartInputData.importantMap();
                                        mapImportantMap.put("trigger_aweme_id", strLJIIIZ2);
                                        mapImportantMap.put("trigger_type", str2);
                                        String taskId2 = questionnaire.getTaskId();
                                        String str3 = "";
                                        if (taskId2 == null) {
                                            taskId2 = "";
                                        }
                                        mapImportantMap.put("task_id", taskId2);
                                        String strLJIIIZ3 = c19948512ue.LJIIIZ("enterType");
                                        if (strLJIIIZ3 == null && (strLJIIIZ3 = c19948512ue.LJIIIZ("enter_from")) == null) {
                                            strLJIIIZ3 = "";
                                        }
                                        mapImportantMap.put("enter_from", strLJIIIZ3);
                                        ConcurrentHashMap<String, Object> concurrentHashMapLJIJ = LJIJ(questionnaire);
                                        if (concurrentHashMapLJIJ != null) {
                                            mapImportantMap.putAll(concurrentHashMapLJIJ);
                                        }
                                        ConcurrentHashMap<String, Object> concurrentHashMapLJIIZILJ = LJIIZILJ(strLJIIIZ2);
                                        if (concurrentHashMapLJIIZILJ != null) {
                                            mapImportantMap.putAll(concurrentHashMapLJIIZILJ);
                                        }
                                        if (Intrinsics.areEqual(str2, "EcomAnchorClick")) {
                                            String strLJIIIZ4 = c19948512ue.LJIIIZ("ecom_entrance_form");
                                            if (strLJIIIZ4 == null) {
                                                strLJIIIZ4 = "";
                                            }
                                            mapImportantMap.put("ecom_entrance_form", strLJIIIZ4);
                                            String strLJIIIZ5 = c19948512ue.LJIIIZ("commodity_type");
                                            if (strLJIIIZ5 != null) {
                                                str3 = strLJIIIZ5;
                                            }
                                            mapImportantMap.put("commodity_type", str3);
                                        }
                                        runAsync(smartInputData, new SmartService.Callback() { // from class: X.135j
                                            @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                                            public final void onSmartResult(SmartOutputData smartOutputData) {
                                                String nickname;
                                                ConcurrentHashMap<String, Object> concurrentHashMapLIZLLL;
                                                boolean zBooleanValue;
                                                Boolean bool;
                                                User author;
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("triggerCheck ");
                                                Aweme awemeLIZ2 = C19948912ui.LIZ(strLJIIIZ2);
                                                String str4 = null;
                                                if (awemeLIZ2 != null && (author = awemeLIZ2.getAuthor()) != null) {
                                                    nickname = author.getNickname();
                                                } else {
                                                    nickname = null;
                                                }
                                                sb.append(nickname);
                                                sb.append('-');
                                                sb.append(strLJIIIZ2);
                                                sb.append(" onSmartResult result:");
                                                sb.append(smartOutputData);
                                                StringBuilderCache.release(sb);
                                                C131T c131t = this.u;
                                                if (c131t != null) {
                                                    concurrentHashMapLIZLLL = c131t.LIZLLL();
                                                    if (concurrentHashMapLIZLLL != null) {
                                                        concurrentHashMapLIZLLL.put("action", str2);
                                                    }
                                                } else {
                                                    concurrentHashMapLIZLLL = null;
                                                }
                                                if (smartOutputData != null && smartOutputData.success()) {
                                                    Object extData = smartOutputData.getExtData("happen");
                                                    if ((extData instanceof Boolean) && (bool = (Boolean) extData) != null) {
                                                        zBooleanValue = bool.booleanValue();
                                                    } else {
                                                        zBooleanValue = false;
                                                    }
                                                    Object extData2 = smartOutputData.getExtData("task_id");
                                                    if (!(extData2 instanceof String)) {
                                                        extData2 = null;
                                                    }
                                                    smartOutputData.LIZ = String.valueOf(zBooleanValue);
                                                    if (zBooleanValue && extData2 != null) {
                                                        C199950135d c199950135d = this;
                                                        if (!c199950135d.v) {
                                                            c199950135d.v = true;
                                                            Object extData3 = smartOutputData.getExtData("version");
                                                            if (extData3 instanceof String) {
                                                                str4 = (String) extData3;
                                                            }
                                                            c199950135d.A = str4;
                                                            C199950135d c199950135d2 = this;
                                                            c199950135d2.x = c199950135d2.o;
                                                            c199950135d2.y = questionnaire;
                                                            c199950135d2.z = str2;
                                                            Task.callInBackground(new ACallableS133S0200000_40(smartOutputData, c199950135d2, 10));
                                                        }
                                                    }
                                                    if (concurrentHashMapLIZLLL != null) {
                                                        concurrentHashMapLIZLLL.put("happen", Boolean.valueOf(zBooleanValue));
                                                        if (extData2 == null) {
                                                            extData2 = "";
                                                        }
                                                        concurrentHashMapLIZLLL.put("task_id", extData2);
                                                    }
                                                }
                                            }
                                        });
                                        return;
                                    }
                                    LJIILJJIL();
                                }
                            }
                            int i3 = this.w + 1;
                            this.w = i3;
                            if (i3 > 8) {
                                LJIILJJIL();
                            }
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.im.que.sma49", "trich", "java/lang/Throwable", ProfileManager.VERSION);
                    int i4 = this.f + 1;
                    this.f = i4;
                    if (i4 > 8) {
                        LJIILJJIL();
                    }
                }
            }
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIJJI(long j, final SmartInputData smartInputData, final SmartService.Callback callback) {
        SmartService smartService = this.f4077t;
        if (smartService != null) {
            smartService.LJIIJJI(j, smartInputData, new SmartService.Callback() { // from class: X.12yY
                @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                public final void onSmartResult(SmartOutputData smartOutputData) {
                    String strLJIIJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("runAsyncDelay result:");
                    sb.append(smartOutputData);
                    sb.append(" extInputs:");
                    SmartInputData smartInputData2 = smartInputData;
                    if (smartInputData2 != null) {
                        strLJIIJ = C199875132g.LJIIJ(smartInputData2);
                    } else {
                        strLJIIJ = null;
                    }
                    sb.append(strLJIIJ);
                    StringBuilderCache.release(sb);
                    SmartService.Callback callback2 = callback;
                    if (callback2 != null) {
                        callback2.onSmartResult(smartOutputData);
                    }
                }
            });
        }
    }
}
