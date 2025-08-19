package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feature.api.MLDataCenterService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.FeedUnreadIndexHolder;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.impl.content_evaluate.SmartCloudScoreBiasEvaluateConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.132w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199891132w extends C19968312xq {
    public static final /* synthetic */ int F = 0;
    public float A;
    public int B;
    public SmartOutputData C;
    public SmartOutputData D;
    public final C199893132y E;
    public SmartCloudScoreBiasEvaluateConfig l;

    /* renamed from: m, reason: collision with root package name */
    public long f4049m;
    public int n;
    public int o;
    public int p;
    public List<String> q;
    public List<Integer> r;
    public List<Integer> s;

    /* renamed from: t, reason: collision with root package name */
    public String f4050t;
    public int u;
    public int v;
    public List<String> w;
    public List<String> x;
    public int y;
    public int z;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.132y] */
    public C199891132w() {
        super("smart_cloud_score_bias_evaluate");
        this.o = -1;
        this.f4050t = "";
        this.u = -1;
        this.A = 0.5f;
        this.E = new InterfaceC19936012sd() { // from class: X.132y
            @Override // X.InterfaceC19936012sd
            public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
                String enterType;
                int size;
                Object objLIZIZ;
                List<String> list;
                Intrinsics.checkNotNullParameter(event, "event");
                Integer numValueOf = null;
                List<? extends Aweme> listLJIIJJI = null;
                Integer numValueOf2 = null;
                if (c19948512ue != null && (enterType = c19948512ue.LJIIIZ("enterType")) != null && enterType.length() != 0) {
                    List<String> list2 = this.a.q;
                    if (list2 != null && !list2.contains("all") && (list = this.a.q) != null && !list.contains(enterType)) {
                        return;
                    }
                    int iHashCode = event.hashCode();
                    if (iHashCode != -1704536429) {
                        if (iHashCode != -1388383742) {
                            if (iHashCode != -807598056 || !event.equals("load_more_result_back")) {
                                return;
                            }
                            List<Integer> list3 = this.a.s;
                            if (list3 != null && list3.contains(0)) {
                                if (this.a.y == 0 && enterType != null) {
                                    listLJIIJJI = C19948912ui.LJIIJJI(enterType, false);
                                } else {
                                    if (c19948512ue != null) {
                                        objLIZIZ = c19948512ue.LIZIZ("aweme_list");
                                    } else {
                                        objLIZIZ = null;
                                    }
                                    if (objLIZIZ instanceof List) {
                                        listLJIIJJI = (List) objLIZIZ;
                                    }
                                }
                                if (listLJIIJJI != null) {
                                    listLJIIJJI.size();
                                }
                                this.a.LJJ(listLJIIJJI, enterType, c19948512ue);
                            }
                            List<Integer> list4 = this.a.r;
                            if (list4 == null || !list4.contains(0)) {
                                return;
                            }
                            this.a.LJJI(enterType);
                            return;
                        }
                        if (!event.equals("request_session_end")) {
                            return;
                        }
                        List<Integer> list5 = this.a.s;
                        if (list5 != null && list5.contains(2)) {
                            List<? extends Aweme> listLJIIJJI2 = C19948912ui.LJIIJJI(enterType, false);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onRequestSessionEnd predictFeedList_size:");
                            if (listLJIIJJI2 != null) {
                                numValueOf2 = Integer.valueOf(listLJIIJJI2.size());
                            }
                            sb.append(numValueOf2);
                            sb.append(" unreadIndex:");
                            Intrinsics.checkNotNullParameter(enterType, "enterType");
                            FeedUnreadIndexHolder.LIZ.getClass();
                            sb.append(FeedUnreadIndexHolder.LIZLLL(enterType));
                            StringBuilderCache.release(sb);
                            this.a.LJJ(listLJIIJJI2, enterType, c19948512ue);
                        }
                        List<Integer> list6 = this.a.r;
                        if (list6 == null || !list6.contains(2)) {
                            return;
                        }
                        this.a.LJJI(enterType);
                        return;
                    }
                    if (!event.equals("play_first_frame")) {
                        return;
                    }
                    C199891132w c199891132w = this.a;
                    int i = c199891132w.p + 1;
                    c199891132w.p = i;
                    if (i >= c199891132w.o && enterType != null) {
                        c199891132w.p = 0;
                        List<? extends Aweme> listLJIIJJI3 = C19948912ui.LJIIJJI(enterType, false);
                        C199891132w c199891132w2 = this.a;
                        if (listLJIIJJI3 != null) {
                            size = listLJIIJJI3.size();
                        } else {
                            size = 0;
                        }
                        c199891132w2.o = Math.min(size, this.a.n);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onPlayFirstFrame predictFeedList_size:");
                        if (listLJIIJJI3 != null) {
                            numValueOf = Integer.valueOf(listLJIIJJI3.size());
                        }
                        sb2.append(numValueOf);
                        sb2.append(" unreadIndex:");
                        FeedUnreadIndexHolder.LIZ.getClass();
                        sb2.append(FeedUnreadIndexHolder.LIZLLL(enterType));
                        StringBuilderCache.release(sb2);
                        List<Integer> list7 = this.a.s;
                        if (list7 != null && list7.contains(1)) {
                            this.a.LJJ(listLJIIJJI3, enterType, c19948512ue);
                        }
                    }
                    List<Integer> list8 = this.a.r;
                    if (list8 == null || !list8.contains(1)) {
                        return;
                    }
                    this.a.LJJI(enterType);
                }
            }
        };
    }

    public final SmartInputData LJIJJ() {
        SmartServiceConfig batchCommonFeaturesServiceConfig;
        SmartCloudScoreBiasEvaluateConfig smartCloudScoreBiasEvaluateConfig = this.l;
        if (smartCloudScoreBiasEvaluateConfig == null || (batchCommonFeaturesServiceConfig = smartCloudScoreBiasEvaluateConfig.getBatchCommonFeaturesServiceConfig()) == null) {
            return null;
        }
        SmartInputData smartInputData = new SmartInputData(0, 1, null);
        MLDataCenterService.Companion.getClass();
        C19940212tJ.LIZ.fillFeatures(batchCommonFeaturesServiceConfig, smartInputData);
        return smartInputData;
    }

    @Override // X.C19968312xq, com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        if (this.i) {
            return null;
        }
        SmartOutputData smartOutputData = new SmartOutputData((Object) null);
        SmartOutputData smartOutputData2 = this.C;
        if (smartOutputData2 != null) {
            smartOutputData.LIZJ().putAll(smartOutputData2.LIZJ());
            smartOutputData.LJ = 0;
        }
        SmartOutputData smartOutputData3 = this.D;
        if (smartOutputData3 != null) {
            smartOutputData.LIZJ().putAll(smartOutputData3.LIZJ());
            smartOutputData.LJ = 0;
        }
        return smartOutputData;
    }

    @Override // X.C19968312xq
    public final SmartSceneConfig LJIJI() {
        if (!AnonymousClass1338.LIZIZ) {
            AnonymousClass1338.LIZ = (SmartCloudScoreBiasEvaluateConfig) ABManager.getInstance().getValueSafely(true, "smart_cloud_score_bias_evaluate", 31744, SmartCloudScoreBiasEvaluateConfig.class, null);
            AnonymousClass1338.LIZIZ = true;
        }
        SmartCloudScoreBiasEvaluateConfig smartCloudScoreBiasEvaluateConfig = AnonymousClass1338.LIZ;
        if (smartCloudScoreBiasEvaluateConfig == null) {
            return null;
        }
        this.l = smartCloudScoreBiasEvaluateConfig;
        this.f4049m = smartCloudScoreBiasEvaluateConfig.runDelay;
        this.n = smartCloudScoreBiasEvaluateConfig.getRunCountVVGap();
        this.q = smartCloudScoreBiasEvaluateConfig.getTriggerEventType();
        this.r = smartCloudScoreBiasEvaluateConfig.getRuleBasedTriggerType();
        this.s = smartCloudScoreBiasEvaluateConfig.getModelBasedTriggerType();
        this.f4050t = smartCloudScoreBiasEvaluateConfig.getParamsName();
        this.u = smartCloudScoreBiasEvaluateConfig.getMaxFeedEvaluateGap();
        this.v = smartCloudScoreBiasEvaluateConfig.getResultNum();
        this.w = smartCloudScoreBiasEvaluateConfig.getTaskNameList();
        this.x = smartCloudScoreBiasEvaluateConfig.getRuleTaskNameConfigList();
        this.A = smartCloudScoreBiasEvaluateConfig.getRuleBasedThreshold();
        this.y = smartCloudScoreBiasEvaluateConfig.getPredictTargetType();
        this.z = smartCloudScoreBiasEvaluateConfig.getRuleBasedFeedCount();
        this.B = smartCloudScoreBiasEvaluateConfig.getRunSync();
        return smartCloudScoreBiasEvaluateConfig;
    }

    @Override // X.C19968312xq, com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData runSync(SmartInputData smartInputData) {
        long jCurrentTimeMillis;
        Object obj;
        List list;
        int size;
        List<AnonymousClass1331> listLJIILIIL;
        SmartCloudScoreBiasEvaluateConfig smartCloudScoreBiasEvaluateConfig;
        C131T c131t;
        if (smartInputData != null && !LJIJ(smartInputData)) {
            if (C20011013Bh.LIZ) {
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis = 0;
            }
            if (this.v != 0 && !TextUtils.equals(this.f4050t, "")) {
                Map<String, Object> map = smartInputData.LJ;
                if (map != null) {
                    obj = ((HashMap) map).get(this.f4050t);
                } else {
                    obj = null;
                }
                if (obj instanceof List) {
                    list = (List) obj;
                } else {
                    list = null;
                }
                if (list != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                List<String> list2 = this.w;
                if (size != 0 && list != null) {
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (!(it.next() instanceof Aweme)) {
                                return null;
                            }
                        }
                    }
                    if (list2 != null && !list2.isEmpty()) {
                        List<? extends SmartInputData> listLJIJJLI = LJIJJLI(size, this.v, list);
                        SmartInputData smartInputDataLJIJJ = LJIJJ();
                        SmartService smartService = this.g;
                        if (smartService != null && (listLJIILIIL = smartService.LJIILIIL(listLJIJJLI, smartInputDataLJIJJ)) != null) {
                            final SmartOutputData smartOutputDataLJIL = LJIL(this.v, listLJIILIIL, list2);
                            this.C = smartOutputDataLJIL;
                            if (this.h != null && (smartCloudScoreBiasEvaluateConfig = this.l) != null && smartCloudScoreBiasEvaluateConfig.getRealConfig() != null && (c131t = this.h) != null) {
                                c131t.LJ(CameraPositionSearchWaitTime.DEFAULT, null);
                            }
                            if (C20011013Bh.LIZ) {
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("runSync end cost:");
                                sb.append(jCurrentTimeMillis2);
                                sb.append(" result:");
                                sb.append(smartOutputDataLJIL);
                                sb.append(" extInputs:");
                                sb.append(C199875132g.LJIIJ(smartInputData));
                                StringBuilderCache.release(sb);
                            }
                            C20011913Bq.LIZ(new Runnable() { // from class: X.1333
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.a.LJIIIIZZ(smartOutputDataLJIL);
                                }
                            });
                            return smartOutputDataLJIL;
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJI(String str) {
        int i;
        List list;
        int i2;
        List<String> list2;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        float fFloatValue4;
        float fFloatValue5;
        float fFloatValue6;
        Object objCreateFailure;
        if (str != null && (i = this.z) > 0) {
            FeedUnreadIndexHolder.LIZ.getClass();
            int iLIZLLL = FeedUnreadIndexHolder.LIZLLL(str);
            List listLIZIZ = FeedUnreadIndexHolder.LIZIZ(str);
            int i3 = 0;
            if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
                try {
                    objCreateFailure = listLIZIZ.subList(Math.max(iLIZLLL - i, 0), iLIZLLL);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.ut.mlf", "getHistoryAwemeList", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                list = (List) objCreateFailure;
            } else {
                list = null;
            }
            List<String> list3 = this.x;
            if (list3 != null && !list3.isEmpty()) {
                HashMap map = new HashMap();
                float f = 0.0f;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        AbstractC19939512tC abstractC19939512tCLJ = C19939612tD.LJ(((Aweme) it.next()).getAid());
                        if (abstractC19939512tCLJ != null && (list2 = this.x) != null) {
                            Iterator<T> it2 = list2.iterator();
                            while (it2.hasNext()) {
                                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it2.next(), new String[]{"#"}, (boolean) i3, i3, 6, (Object) null);
                                String str2 = (String) listSplit$default.get(i3);
                                String str3 = (String) listSplit$default.get(1);
                                if (Intrinsics.areEqual(str2, "playtime")) {
                                    float fMax = Math.max(C19948712ug.LIZJ(abstractC19939512tCLJ, str2, 0.0f), 0.0f);
                                    Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(String.valueOf(abstractC19939512tCLJ.LJIJJLI(str3, "default")));
                                    if (floatOrNull != null) {
                                        float fFloatValue7 = floatOrNull.floatValue();
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(str2);
                                        sb.append("_gap_sum");
                                        String strRelease = StringBuilderCache.release(sb);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(str2);
                                        sb2.append("_gap_sum");
                                        Float f2 = (Float) map.get(StringBuilderCache.release(sb2));
                                        if (f2 != null) {
                                            fFloatValue5 = f2.floatValue();
                                        } else {
                                            fFloatValue5 = 0.0f;
                                        }
                                        map.put(strRelease, Float.valueOf(fFloatValue5 + Math.abs((fFloatValue7 * 10) - (fMax / 1000.0f))));
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append(str2);
                                        sb3.append("_feed_count");
                                        String strRelease2 = StringBuilderCache.release(sb3);
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append(str2);
                                        sb4.append("_feed_count");
                                        Float f3 = (Float) map.get(StringBuilderCache.release(sb4));
                                        if (f3 != null) {
                                            fFloatValue6 = f3.floatValue();
                                        } else {
                                            fFloatValue6 = 0.0f;
                                        }
                                        map.put(strRelease2, Float.valueOf(fFloatValue6 + 1));
                                    }
                                } else if (Intrinsics.areEqual(str2, "play_complete")) {
                                    float fLIZJ = C19948712ug.LIZJ(abstractC19939512tCLJ, "duration", 0.0f);
                                    if (fLIZJ > 0.0f) {
                                        float fMax2 = Math.max(C19948712ug.LIZJ(abstractC19939512tCLJ, "playtime", 0.0f), 0.0f) / fLIZJ;
                                        Float floatOrNull2 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(String.valueOf(abstractC19939512tCLJ.LJIJJLI(str3, "default")));
                                        if (floatOrNull2 != null) {
                                            float fFloatValue8 = floatOrNull2.floatValue();
                                            StringBuilder sb5 = StringBuilderCache.get();
                                            sb5.append(str2);
                                            sb5.append("_gap_sum");
                                            String strRelease3 = StringBuilderCache.release(sb5);
                                            StringBuilder sb6 = StringBuilderCache.get();
                                            sb6.append(str2);
                                            sb6.append("_gap_sum");
                                            Float f4 = (Float) map.get(StringBuilderCache.release(sb6));
                                            if (f4 != null) {
                                                fFloatValue3 = f4.floatValue();
                                            } else {
                                                fFloatValue3 = 0.0f;
                                            }
                                            map.put(strRelease3, Float.valueOf(fFloatValue3 + Math.abs(fFloatValue8 - fMax2)));
                                            StringBuilder sb7 = StringBuilderCache.get();
                                            sb7.append(str2);
                                            sb7.append("_feed_count");
                                            String strRelease4 = StringBuilderCache.release(sb7);
                                            StringBuilder sb8 = StringBuilderCache.get();
                                            sb8.append(str2);
                                            sb8.append("_feed_count");
                                            Float f5 = (Float) map.get(StringBuilderCache.release(sb8));
                                            if (f5 != null) {
                                                fFloatValue4 = f5.floatValue();
                                            } else {
                                                fFloatValue4 = 0.0f;
                                            }
                                            map.put(strRelease4, Float.valueOf(fFloatValue4 + 1));
                                        }
                                    }
                                } else {
                                    float fMax3 = Math.max(Math.min(C19948712ug.LIZJ(abstractC19939512tCLJ, str2, 0.0f), 1.0f), 0.0f);
                                    Float floatOrNull3 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(String.valueOf(abstractC19939512tCLJ.LJIJJLI(str3, "default")));
                                    if (floatOrNull3 != null) {
                                        float fFloatValue9 = floatOrNull3.floatValue();
                                        StringBuilder sb9 = StringBuilderCache.get();
                                        sb9.append(str2);
                                        sb9.append("_gap_sum");
                                        String strRelease5 = StringBuilderCache.release(sb9);
                                        StringBuilder sb10 = StringBuilderCache.get();
                                        sb10.append(str2);
                                        sb10.append("_gap_sum");
                                        Float f6 = (Float) map.get(StringBuilderCache.release(sb10));
                                        if (f6 != null) {
                                            fFloatValue = f6.floatValue();
                                        } else {
                                            fFloatValue = 0.0f;
                                        }
                                        map.put(strRelease5, Float.valueOf(fFloatValue + Math.abs(fFloatValue9 - fMax3)));
                                        StringBuilder sb11 = StringBuilderCache.get();
                                        sb11.append(str2);
                                        sb11.append("_feed_count");
                                        String strRelease6 = StringBuilderCache.release(sb11);
                                        StringBuilder sb12 = StringBuilderCache.get();
                                        sb12.append(str2);
                                        sb12.append("_feed_count");
                                        Float f7 = (Float) map.get(StringBuilderCache.release(sb12));
                                        if (f7 != null) {
                                            fFloatValue2 = f7.floatValue();
                                        } else {
                                            fFloatValue2 = 0.0f;
                                        }
                                        map.put(strRelease6, Float.valueOf(fFloatValue2 + 1));
                                    }
                                }
                                i3 = 0;
                            }
                        }
                    }
                }
                SmartOutputData smartOutputData = new SmartOutputData((Object) null);
                List<String> list4 = this.x;
                if (list4 != null) {
                    Iterator<T> it3 = list4.iterator();
                    while (it3.hasNext()) {
                        List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) it3.next(), new String[]{"#"}, false, 0, 6, (Object) null);
                        String str4 = (String) listSplit$default2.get(0);
                        listSplit$default2.get(1);
                        Float floatOrNull4 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull((String) listSplit$default2.get(2));
                        if (floatOrNull4 != null) {
                            float fFloatValue10 = floatOrNull4.floatValue();
                            StringBuilder sb13 = StringBuilderCache.get();
                            sb13.append(str4);
                            sb13.append("_feed_count");
                            Float f8 = (Float) map.get(StringBuilderCache.release(sb13));
                            if (f8 != null) {
                                float fFloatValue11 = f8.floatValue();
                                StringBuilder sb14 = StringBuilderCache.get();
                                sb14.append(str4);
                                sb14.append("_gap_sum");
                                Float f9 = (Float) map.get(StringBuilderCache.release(sb14));
                                if (f9 != null) {
                                    float fFloatValue12 = f9.floatValue() / (fFloatValue11 + 0.001f);
                                    f += fFloatValue10 * fFloatValue12;
                                    Float fValueOf = Float.valueOf(fFloatValue12);
                                    Map<String, Object> mapLIZJ = smartOutputData.LIZJ();
                                    StringBuilder sb15 = StringBuilderCache.get();
                                    sb15.append("rule_based_");
                                    sb15.append(str4);
                                    mapLIZJ.put(StringBuilderCache.release(sb15), fValueOf);
                                    smartOutputData.LJ = 0;
                                }
                            }
                        }
                    }
                }
                smartOutputData.LIZJ().put("rule_based_total_result_value", Float.valueOf(f));
                Map<String, Object> mapLIZJ2 = smartOutputData.LIZJ();
                if (f >= this.A) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                mapLIZJ2.put("rule_based_total_result_label", Integer.valueOf(i2));
                this.D = smartOutputData;
            }
        }
    }

    @Override // X.C19968312xq, X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) throws JSONException {
        String aid;
        JSONObject jSONObjectLJIIL;
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        monitorData.getClass();
        Aweme awemeLJ = C19948912ui.LJ();
        JSONObject jSONObjectLJIIL2 = null;
        if (awemeLJ != null) {
            aid = awemeLJ.getAid();
        } else {
            aid = null;
        }
        if (monitorData.LIZ.getRealConfig() == null) {
            return true;
        }
        SmartInputData smartInputDataLJFF = C199875132g.LJFF(C19948912ui.LIZ(String.valueOf(aid)), null);
        try {
            JSONObject jSONObject = monitorData.LJFF;
            SmartOutputData smartOutputData = this.C;
            if (smartOutputData != null) {
                jSONObjectLJIIL = C199875132g.LJIIL(smartOutputData, null, null);
            } else {
                jSONObjectLJIIL = null;
            }
            jSONObject.putOpt("last_result", jSONObjectLJIIL);
            JSONObject jSONObject2 = monitorData.LJFF;
            SmartOutputData smartOutputData2 = this.D;
            if (smartOutputData2 != null) {
                jSONObjectLJIIL2 = C199875132g.LJIIL(smartOutputData2, null, null);
            }
            jSONObject2.putOpt("last_rule_based_result", jSONObjectLJIIL2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.im.con70.SmartCloudScoreBiasEvaluateServiceImpl", "obttruorig", "org/json/JSONException", ProfileManager.VERSION);
        }
        C19956312vu.LIZIZ(monitorData, realExtData, smartInputDataLJFF);
        return false;
    }

    @Override // X.C19968312xq
    public final void LJIIZILJ(SmartSceneConfig sceneConfig, String serviceName) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(sceneConfig, "sceneConfig");
        SmartCloudScoreBiasEvaluateConfig smartCloudScoreBiasEvaluateConfig = this.l;
        if (smartCloudScoreBiasEvaluateConfig != null && smartCloudScoreBiasEvaluateConfig.getTriggerByFirstFrame() == 1) {
            C199893132y c199893132y = this.E;
            c199893132y.getClass();
            MLCommonService.Companion.getClass();
            C03W1.LIZ.addCommonEventListener("play_first_frame", c199893132y);
        }
        SmartCloudScoreBiasEvaluateConfig smartCloudScoreBiasEvaluateConfig2 = this.l;
        if (smartCloudScoreBiasEvaluateConfig2 != null && smartCloudScoreBiasEvaluateConfig2.getTriggerByLoadMoreBack() == 1) {
            C199893132y c199893132y2 = this.E;
            c199893132y2.getClass();
            MLCommonService.Companion.getClass();
            C03W1.LIZ.addCommonEventListener("load_more_result_back", c199893132y2);
        }
        SmartCloudScoreBiasEvaluateConfig smartCloudScoreBiasEvaluateConfig3 = this.l;
        if (smartCloudScoreBiasEvaluateConfig3 != null && smartCloudScoreBiasEvaluateConfig3.getTriggerByRequestSessionEnd() == 1) {
            C199893132y c199893132y3 = this.E;
            c199893132y3.getClass();
            MLCommonService.Companion.getClass();
            C03W1.LIZ.addCommonEventListener("request_session_end", c199893132y3);
        }
        C131T c131tLIZ = C19951012v3.LIZ(serviceName);
        if (c131tLIZ != null) {
            this.h = c131tLIZ;
            c131tLIZ.LJIIIIZZ(sceneConfig, this);
        }
    }

    public final List LJIJJLI(int i, int i2, List list) {
        int i3;
        if (i % i2 == 0) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        int i4 = (i / i2) + i3;
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = i5 * i2;
            List listSubList = list.subList(i6, Math.min(i6 + i2, i));
            SmartInputData smartInputData = new SmartInputData(0, 1, null);
            smartInputData.LJII = listSubList;
            arrayList.add(smartInputData);
        }
        return arrayList;
    }

    public final SmartOutputData LJIL(int i, List list, List list2) {
        ArrayList<SmartOutputData> arrayListLJ;
        SmartOutputData smartOutputData = new SmartOutputData((Object) null);
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Iterator it2 = list.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                int i3 = i2 + 1;
                SmartOutputData smartOutputData2 = ((AnonymousClass1331) it2.next()).LIZIZ;
                if (smartOutputData2 != null && (arrayListLJ = smartOutputData2.LJ(str)) != null) {
                    smartOutputData.LJ = 0;
                    int i4 = i2 * i;
                    Iterator<SmartOutputData> it3 = arrayListLJ.iterator();
                    Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                    while (it3.hasNext()) {
                        SmartOutputData next = it3.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        Map<String, Object> mapLIZJ = smartOutputData.LIZJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append('_');
                        sb.append(i4);
                        mapLIZJ.put(StringBuilderCache.release(sb), next);
                        i4++;
                    }
                }
                i2 = i3;
            }
        }
        return smartOutputData;
    }

    public final void LJJ(List<? extends Aweme> list, String str, C19948512ue c19948512ue) {
        Aweme awemeLIZ;
        if (c19948512ue != null) {
            awemeLIZ = C19947612uV.LIZ(c19948512ue);
        } else {
            awemeLIZ = null;
        }
        SmartInputData smartInputDataLJFF = C199875132g.LJFF(awemeLIZ, str);
        if (list != null && !list.isEmpty()) {
            int i = this.u;
            if (i > 0) {
                list = list.subList(0, RangesKt___RangesKt.coerceAtMost(i, list.size()));
            }
            smartInputDataLJFF.importantMap().put(this.f4050t, list);
            if (this.B == 1) {
                SmartOutputData smartOutputDataRunSync = runSync(smartInputDataLJFF);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("runSync result:");
                sb.append(smartOutputDataRunSync);
                StringBuilderCache.release(sb);
                return;
            }
            LJIIJJI(0L, smartInputDataLJFF, new SmartService.Callback() { // from class: X.133B
                @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                public final void onSmartResult(SmartOutputData smartOutputData) {
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    @Override // X.C19968312xq, com.ss.ugc.clientai.core.api.SmartService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(long r14, final com.ss.ugc.clientai.core.api.SmartInputData r16, final com.ss.ugc.clientai.core.api.SmartService.Callback r17) {
        /*
            r13 = this;
            r4 = 0
            r7 = r17
            r12 = r16
            if (r12 == 0) goto L9e
            r8 = r13
            boolean r0 = r8.LJIJ(r12)
            if (r0 != 0) goto L9e
            boolean r0 = X.C20011013Bh.LIZ
            r5 = 0
            if (r0 == 0) goto L95
            long r10 = java.lang.System.currentTimeMillis()
        L18:
            int r0 = r8.v
            if (r0 == 0) goto L98
            java.lang.String r1 = r8.f4050t
            java.lang.String r0 = ""
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L98
            java.util.Map<java.lang.String, java.lang.Object> r1 = r12.LJ
            if (r1 == 0) goto L93
            java.lang.String r0 = r8.f4050t
            java.util.HashMap r1 = (java.util.HashMap) r1
            java.lang.Object r3 = r1.get(r0)
        L32:
            boolean r0 = r3 instanceof java.util.List
            if (r0 == 0) goto L91
            java.util.List r3 = (java.util.List) r3
        L38:
            if (r3 == 0) goto L8f
            int r2 = r3.size()
        L3e:
            java.util.List<java.lang.String> r9 = r8.w
            if (r2 == 0) goto L89
            if (r3 == 0) goto L89
            boolean r0 = r3 instanceof java.util.Collection
            if (r0 == 0) goto L77
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L77
        L51:
            if (r9 == 0) goto L89
            boolean r0 = r9.isEmpty()
            if (r0 != 0) goto L89
            int r0 = r8.v
            java.util.List r4 = r8.LJIJJLI(r2, r0, r3)
            long r2 = r8.f4049m
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 > 0) goto L66
            r2 = r14
        L66:
            com.ss.ugc.clientai.core.api.SmartInputData r5 = r8.LJIJJ()
            com.ss.ugc.clientai.core.api.SmartService r1 = r8.g
            if (r1 == 0) goto L76
            X.132x r6 = new X.132x
            r6.<init>()
            r1.LJIIL(r2, r4, r5, r6)
        L76:
            return
        L77:
            java.util.Iterator r1 = r3.iterator()
        L7b:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L51
            java.lang.Object r0 = r1.next()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.feed.model.Aweme
            if (r0 != 0) goto L7b
        L89:
            if (r7 == 0) goto L8e
            r7.onSmartResult(r4)
        L8e:
            return
        L8f:
            r2 = 0
            goto L3e
        L91:
            r3 = r4
            goto L38
        L93:
            r3 = r4
            goto L32
        L95:
            r10 = 0
            goto L18
        L98:
            if (r7 == 0) goto L9d
            r7.onSmartResult(r4)
        L9d:
            return
        L9e:
            if (r7 == 0) goto La3
            r7.onSmartResult(r4)
        La3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C199891132w.LJIIJJI(long, com.ss.ugc.clientai.core.api.SmartInputData, com.ss.ugc.clientai.core.api.SmartService$Callback):void");
    }
}
