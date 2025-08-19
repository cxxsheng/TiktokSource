package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.groot.model.QuestionCache;
import com.ss.android.ugc.aweme.groot.service.IGrootFeedService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.impl.questionnaire.SmartSquareFeedQuestionnaireConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.135b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199948135b extends AbstractC199952135f {
    public static final /* synthetic */ int y = 0;
    public final C19910112oS[] q;
    public boolean r;
    public SmartService s;

    /* renamed from: t, reason: collision with root package name */
    public C131T f4075t;
    public boolean u;
    public int v;
    public String w;
    public String x;

    @Override // X.AbstractC199952135f
    public final C19910112oS[] LJIJJLI() {
        return this.q;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIIZ() {
        SmartService smartService = this.s;
        if (smartService != null) {
            smartService.LJIIIZ();
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        SmartService smartService = this.s;
        if (smartService != null) {
            return smartService.LJII();
        }
        return null;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        LJJ();
        SmartService smartService = this.s;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    public C199948135b() {
        super("smart_square_feed_questionnaire");
        this.q = new C19910112oS[]{new C19910112oS("Watch", 1, "play_first_frame"), new C19910112oS("Skip", 2, "play_skip"), new C19910112oS("DisLike", 3, "play_dislike"), new C19910112oS("Like", 4, "play_like"), new C19910112oS("Collect", 5, "play_favourite"), new C19910112oS("PostComment", 11, "play_post_comment"), new C19910112oS("Follow", 12, "play_follow"), new C19910112oS("C2InnerIn", -21, "square_inner_in"), new C19910112oS("C2InnerExit", -22, "square_inner_back")};
    }

    public final void LJJ() {
        if (this.r) {
            return;
        }
        this.r = true;
        if (!C199969135w.LIZIZ) {
            C199969135w.LIZ = (SmartSquareFeedQuestionnaireConfig) ABManager.getInstance().getValueSafely(true, "smart_square_feed_questionnaire", 31744, SmartSquareFeedQuestionnaireConfig.class, null);
            C199969135w.LIZIZ = true;
        }
        SmartSquareFeedQuestionnaireConfig smartSquareFeedQuestionnaireConfig = C199969135w.LIZ;
        if (smartSquareFeedQuestionnaireConfig == null) {
            return;
        }
        this.h = smartSquareFeedQuestionnaireConfig.getTriggers();
        this.i = smartSquareFeedQuestionnaireConfig.getUseQuestionnaireInfo();
        String scene = smartSquareFeedQuestionnaireConfig.getScene();
        if (scene == null) {
            scene = "smart_square_feed_questionnaire";
        }
        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
        if (smartServiceLIZIZ == null) {
            return;
        }
        this.s = smartServiceLIZIZ;
        smartServiceLIZIZ.LJFF(smartSquareFeedQuestionnaireConfig.toSmartServiceConfig(scene));
        if (enable()) {
            this.j = smartSquareFeedQuestionnaireConfig.isDebugOpen();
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
                this.f4075t = c131tLIZ;
            }
        }
    }

    @Override // X.AbstractC199952135f, X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        String strLJIIIZ;
        String strLJIIIZ2;
        C19910112oS c19910112oSLJIILLIIL;
        String strLJJLIIIJLLLLLLLZ;
        Long lLJJLIIIJLJLI;
        String aid;
        String str;
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEvent type:");
        sb.append(type);
        sb.append(" enterType:");
        Object objLIZIZ = null;
        if (c19948512ue != null) {
            strLJIIIZ = c19948512ue.LJIIIZ("enterType");
        } else {
            strLJIIIZ = null;
        }
        sb.append(strLJIIIZ);
        sb.append(" extraParams:");
        sb.append(c19948512ue);
        StringBuilderCache.release(sb);
        if (Intrinsics.areEqual(type, "questionnaire_show")) {
            if (c19948512ue != null) {
                objLIZIZ = c19948512ue.LIZIZ("task_id");
            }
            if ((objLIZIZ instanceof String) && (str = (String) objLIZIZ) != null && str.length() > 0) {
                LJIL(str);
                return;
            }
            return;
        }
        if (c19948512ue != null) {
            strLJIIIZ2 = c19948512ue.LJIIIZ("enterType");
        } else {
            strLJIIIZ2 = null;
        }
        if (!Intrinsics.areEqual(strLJIIIZ2, "homepage_square")) {
            return;
        }
        if ((Intrinsics.areEqual(type, "play_dislike") && !Intrinsics.areEqual(c19948512ue.LIZIZ("enter_method"), "long_press")) || (c19910112oSLJIILLIIL = LJIILLIIL(type)) == null) {
            return;
        }
        final String str2 = c19910112oSLJIILLIIL.LIZ;
        try {
            if (this.g || this.a.isEmpty() || !enable()) {
                return;
            }
            IGrootFeedService.LIZ.getClass();
            QuestionCache questionCacheLJFF = C1671130tTo.LIZIZ.LJFF(12, null);
            String taskId = questionCacheLJFF.getTaskId();
            if (taskId != null && (strLJJLIIIJLLLLLLLZ = questionCacheLJFF.LJJLIIIJLLLLLLLZ()) != null && (lLJJLIIIJLJLI = questionCacheLJFF.LJJLIIIJLJLI()) != null) {
                long jLongValue = lLJJLIIIJLJLI.longValue();
                if (!TextUtils.isEmpty(taskId) && !TextUtils.isEmpty(strLJJLIIIJLLLLLLLZ)) {
                    if (jLongValue - (System.currentTimeMillis() / 1000) >= 0 && !LJIJJ(taskId)) {
                        if (Intrinsics.areEqual(str2, "C2InnerIn")) {
                            this.x = c19948512ue.LJIIIZ("awemeId");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(this.x);
                            sb2.append('#');
                            sb2.append(System.currentTimeMillis());
                            this.w = StringBuilderCache.release(sb2);
                        }
                        if (this.w == null) {
                            return;
                        }
                        SmartInputData smartInputData = new SmartInputData(0, 1, null);
                        Map<String, Object> mapImportantMap = smartInputData.importantMap();
                        String str3 = this.w;
                        if (str3 == null) {
                            str3 = "unknow";
                        }
                        mapImportantMap.put("check_session_id", str3);
                        mapImportantMap.put("trigger_type", str2);
                        String taskId2 = questionCacheLJFF.getTaskId();
                        String str4 = "";
                        if (taskId2 == null) {
                            taskId2 = "";
                        }
                        mapImportantMap.put("task_id", taskId2);
                        ConcurrentHashMap<String, Object> concurrentHashMapLJIJ = LJIJ(questionCacheLJFF);
                        if (concurrentHashMapLJIJ != null) {
                            mapImportantMap.putAll(concurrentHashMapLJIJ);
                        }
                        if (!Intrinsics.areEqual(str2, "C2InnerExit")) {
                            Aweme awemeLIZ = C19947612uV.LIZ(c19948512ue);
                            if (awemeLIZ != null && (aid = awemeLIZ.getAid()) != null) {
                                str4 = aid;
                            } else {
                                String strLJIIIZ3 = c19948512ue.LJIIIZ("awemeId");
                                if (strLJIIIZ3 != null) {
                                    str4 = strLJIIIZ3;
                                }
                            }
                            mapImportantMap.put("trigger_aweme_id", str4);
                            ConcurrentHashMap<String, Object> concurrentHashMapLJIIZILJ = LJIIZILJ(str4);
                            if (concurrentHashMapLJIIZILJ != null) {
                                mapImportantMap.putAll(concurrentHashMapLJIIZILJ);
                            }
                        }
                        runAsync(smartInputData, new SmartService.Callback() { // from class: X.135i
                            /* JADX WARN: Code restructure failed: missing block: B:21:0x007a, code lost:
                            
                                if (kotlin.jvm.internal.Intrinsics.areEqual(r1, java.lang.Boolean.TRUE) != false) goto L22;
                             */
                            @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void onSmartResult(com.ss.ugc.clientai.core.api.SmartOutputData r10) {
                                /*
                                    Method dump skipped, instructions count: 255
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C199955135i.onSmartResult(com.ss.ugc.clientai.core.api.SmartOutputData):void");
                            }
                        });
                        return;
                    }
                    LJIILJJIL();
                }
            }
            int i = this.v + 1;
            this.v = i;
            if (i <= 12) {
                return;
            }
            LJIILJJIL();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.im.que.sma74", "trich", "java/lang/Throwable", ProfileManager.VERSION);
            int i2 = this.f + 1;
            this.f = i2;
            if (i2 <= 12) {
                return;
            }
            LJIILJJIL();
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIJJI(long j, final SmartInputData smartInputData, final SmartService.Callback callback) {
        SmartService smartService = this.s;
        if (smartService != null) {
            smartService.LJIIJJI(j, smartInputData, new SmartService.Callback() { // from class: X.12yZ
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
