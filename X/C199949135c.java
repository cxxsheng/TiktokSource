package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.groot.model.QuestionCache;
import com.ss.android.ugc.aweme.groot.service.IGrootFeedService;
import com.ss.android.ugc.aweme.ml.api.IMLCommonService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.impl.questionnaire.SmartLongVideoFeedQuestionnaireConfig;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.135c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199949135c extends AbstractC199952135f {
    public static final /* synthetic */ int D = 0;
    public String A;
    public boolean B;
    public boolean C;
    public final C19910112oS[] q;
    public boolean r;
    public SmartService s;

    /* renamed from: t, reason: collision with root package name */
    public C131T f4076t;
    public boolean u;
    public int v;
    public String w;
    public String x;
    public String y;
    public String z;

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

    public final void LJJI() {
        this.w = null;
        this.x = null;
        this.y = null;
        this.z = null;
        this.A = null;
        this.B = false;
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

    public C199949135c() {
        super("smart_long_video_feed_questionnaire");
        this.q = new C19910112oS[]{new C19910112oS("Watch", 1, "play_first_frame"), new C19910112oS("Skip", 2, "play_skip"), new C19910112oS("DisLike", 3, "play_dislike"), new C19910112oS("Like", 4, "play_like"), new C19910112oS("Collect", 5, "play_favourite"), new C19910112oS("PostComment", 11, "play_post_comment"), new C19910112oS("Follow", 12, "play_follow"), new C19910112oS("LongVideoInnerIn", -31, "long_video_inner_in"), new C19910112oS("LongVideoInnerExit", -32, "long_video_inner_back")};
    }

    public final void LJJ() {
        if (this.r) {
            return;
        }
        this.r = true;
        if (!C199968135v.LIZIZ) {
            C199968135v.LIZ = (SmartLongVideoFeedQuestionnaireConfig) ABManager.getInstance().getValueSafely(true, "smart_long_video_feed_questionnaire", 31744, SmartLongVideoFeedQuestionnaireConfig.class, null);
            C199968135v.LIZIZ = true;
        }
        SmartLongVideoFeedQuestionnaireConfig smartLongVideoFeedQuestionnaireConfig = C199968135v.LIZ;
        if (smartLongVideoFeedQuestionnaireConfig == null) {
            return;
        }
        this.h = smartLongVideoFeedQuestionnaireConfig.getTriggers();
        this.i = smartLongVideoFeedQuestionnaireConfig.getUseQuestionnaireInfo();
        String scene = smartLongVideoFeedQuestionnaireConfig.getScene();
        if (scene == null) {
            scene = "smart_long_video_feed_questionnaire";
        }
        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
        if (smartServiceLIZIZ == null) {
            return;
        }
        this.s = smartServiceLIZIZ;
        smartServiceLIZIZ.LJFF(smartLongVideoFeedQuestionnaireConfig.toSmartServiceConfig(scene));
        if (enable()) {
            this.j = smartLongVideoFeedQuestionnaireConfig.isDebugOpen();
            MLCommonService.Companion.getClass();
            IMLCommonService iMLCommonService = C03W1.LIZ;
            iMLCommonService.addCommonEventListener("questionnaire_show", this);
            iMLCommonService.addCommonEventListener("long_video_inner_created", this);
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
                this.f4076t = c131tLIZ;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [T, java.lang.Integer] */
    public final Pair<QuestionCache, Integer> LJJIFFI() {
        Pair<QuestionCache, Integer> pair;
        String taskId;
        QuestionCache first;
        Long lLJJLIIIJLJLI;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = 13;
        }
        int iIntValue = ((Number) callScope.getCallResult().value).intValue();
        C1671130tTo c1671130tTo = IGrootFeedService.LIZ;
        c1671130tTo.getClass();
        IGrootFeedService iGrootFeedService = C1671130tTo.LIZIZ;
        QuestionCache questionCacheLJFF = iGrootFeedService.LJFF(iIntValue, 1);
        c1671130tTo.getClass();
        QuestionCache questionCacheLJFF2 = iGrootFeedService.LJFF(iIntValue, 2);
        if (!TextUtils.isEmpty(questionCacheLJFF.getTaskId()) && !TextUtils.isEmpty(questionCacheLJFF.LJJLIIIJLLLLLLLZ()) && questionCacheLJFF.LJJLIIIJLJLI() != null) {
            pair = new Pair<>(questionCacheLJFF, 1);
        } else {
            if (!TextUtils.isEmpty(questionCacheLJFF2.getTaskId()) && !TextUtils.isEmpty(questionCacheLJFF2.LJJLIIIJLLLLLLLZ()) && questionCacheLJFF2.LJJLIIIJLJLI() != null) {
                pair = new Pair<>(questionCacheLJFF2, 2);
            }
            return null;
        }
        QuestionCache first2 = pair.getFirst();
        if (first2 != null && (taskId = first2.getTaskId()) != null && (first = pair.getFirst()) != null && (lLJJLIIIJLJLI = first.LJJLIIIJLJLI()) != null) {
            if (lLJJLIIIJLJLI.longValue() - (System.currentTimeMillis() / 1000) >= 0 && !LJIJJ(taskId)) {
                return pair;
            }
            LJIILJJIL();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x01a0: IGET (r0 I:int) = (r11 I:X.135f) (LINE:34013600) X.135f.f int, block:B:85:0x0195 */
    /* JADX WARN: Type inference failed for: r11v0, types: [X.135f] */
    public final void LJJII(final String str, C19948512ue c19948512ue) {
        ?? r11;
        boolean zBooleanValue;
        T t2;
        String aid;
        Boolean bool;
        Boolean bool2;
        try {
            if (this.g || this.a.isEmpty() || !enable()) {
                return;
            }
            if (Intrinsics.areEqual(str, "LongVideoInnerIn")) {
                this.x = c19948512ue.LJIIIZ("awemeId");
                this.y = c19948512ue.LJIIIZ("data_type");
                this.z = c19948512ue.LJIIIZ("card_type");
                this.A = c19948512ue.LJIIIZ("enterType");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.x);
                sb.append('#');
                sb.append(System.currentTimeMillis());
                this.w = StringBuilderCache.release(sb);
            }
            if (this.w == null) {
                return;
            }
            Object objLJIIIZ = c19948512ue.LJIIIZ("enterType");
            final String strLJIIIZ = c19948512ue.LJIIIZ("card_type");
            final Pair<QuestionCache, Integer> pairLJJIFFI = LJJIFFI();
            if (pairLJJIFFI == null) {
                int i = this.v + 1;
                this.v = i;
                if (i > 12) {
                    LJIILJJIL();
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(str, "LongVideoInnerIn") && pairLJJIFFI.getSecond().intValue() == 1 && Intrinsics.areEqual(strLJIIIZ, "large")) {
                LJJI();
                return;
            }
            if (pairLJJIFFI.getSecond().intValue() == 2 && Intrinsics.areEqual(objLJIIIZ, "related_video_page")) {
                LJJI();
                return;
            }
            if (Intrinsics.areEqual(str, "Watch") && !Intrinsics.areEqual(objLJIIIZ, "compilation_play")) {
                this.C = true;
            }
            QuestionCache first = pairLJJIFFI.getFirst();
            SmartInputData smartInputData = new SmartInputData(0, 1, null);
            Map<String, Object> mapImportantMap = smartInputData.importantMap();
            Object obj = this.w;
            if (obj == null) {
                obj = "unknow";
            }
            mapImportantMap.put("check_session_id", obj);
            mapImportantMap.put("trigger_type", str);
            mapImportantMap.put("enter_type", objLJIIIZ);
            mapImportantMap.put("in_enter_type", this.A);
            mapImportantMap.put("in_card_type", this.z);
            mapImportantMap.put("in_data_type", this.y);
            IGrootFeedService.LIZ.getClass();
            IGrootFeedService iGrootFeedService = C1671130tTo.LIZIZ;
            Object status = iGrootFeedService.getStatus();
            if ((status instanceof Boolean) && (bool2 = (Boolean) status) != null) {
                zBooleanValue = bool2.booleanValue();
            } else {
                zBooleanValue = false;
            }
            mapImportantMap.put("is_in_compilation_album", Boolean.valueOf(zBooleanValue));
            Object taskId = first.getTaskId();
            String str2 = "";
            if (taskId == null) {
                taskId = "";
            }
            mapImportantMap.put("task_id", taskId);
            Map<? extends String, ? extends Object> mapLJIJ = LJIJ(first);
            if (mapLJIJ != null) {
                mapImportantMap.putAll(mapLJIJ);
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (Intrinsics.areEqual(str, "LongVideoInnerExit")) {
                Object status2 = iGrootFeedService.getStatus();
                if ((status2 instanceof Boolean) && (bool = (Boolean) status2) != null && bool.booleanValue() && this.C) {
                    return;
                }
            } else {
                Aweme awemeLIZ = C19947612uV.LIZ(c19948512ue);
                if (awemeLIZ != null && (aid = awemeLIZ.getAid()) != null) {
                    t2 = aid;
                } else {
                    String strLJIIIZ2 = c19948512ue.LJIIIZ("awemeId");
                    t2 = str2;
                    if (strLJIIIZ2 != null) {
                        t2 = strLJIIIZ2;
                    }
                }
                objectRef.element = t2;
                mapImportantMap.put("trigger_aweme_id", t2);
                Map<? extends String, ? extends Object> mapLJIIZILJ = LJIIZILJ((String) objectRef.element);
                if (mapLJIIZILJ != null) {
                    mapImportantMap.putAll(mapLJIIZILJ);
                }
            }
            runAsync(smartInputData, new SmartService.Callback() { // from class: X.135h
                /* JADX WARN: Code restructure failed: missing block: B:21:0x007a, code lost:
                
                    if (kotlin.jvm.internal.Intrinsics.areEqual(r1, java.lang.Boolean.TRUE) != false) goto L22;
                 */
                /* JADX WARN: Removed duplicated region for block: B:84:0x015f  */
                @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onSmartResult(final com.ss.ugc.clientai.core.api.SmartOutputData r15) {
                    /*
                        Method dump skipped, instructions count: 395
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C199954135h.onSmartResult(com.ss.ugc.clientai.core.api.SmartOutputData):void");
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.im.que.sma51", "trich", "java/lang/Throwable", ProfileManager.VERSION);
            int i2 = r11.f + 1;
            r11.f = i2;
            if (i2 > 12) {
                r11.LJIILJJIL();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e7  */
    @Override // X.AbstractC199952135f, X.InterfaceC19936012sd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSmartCommonEvent(java.lang.String r5, final X.C19948512ue r6) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C199949135c.onSmartCommonEvent(java.lang.String, X.12ue):void");
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIJJI(long j, final SmartInputData smartInputData, final SmartService.Callback callback) {
        SmartService smartService = this.s;
        if (smartService != null) {
            smartService.LJIIJJI(j, smartInputData, new SmartService.Callback() { // from class: X.12yX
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
