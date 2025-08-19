package com.bytedance.android.live.ai.impl.services.previewShowScorePredict;

import X.C910960Zhj;
import X.InterfaceC910970Zhk;
import X.InterfaceC911610Zim;
import X.InterfaceC912590ZkM;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.impl.services.previewShowScorePredict.PreviewShowScorePredictManager;
import com.bytedance.android.live.commonui.LIVE_AI_PREVIEW_PREDICT_CONFIG;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS198S1100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class PreviewShowScorePredictManager implements InterfaceC911610Zim {
    public static final PreviewShowScorePredictManager a = new PreviewShowScorePredictManager();
    public static final boolean b;
    public static final Keva c;
    public static final List<Integer> d;
    public static final boolean e;
    public static WeakReference<InterfaceC910970Zhk> f;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class PredictType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PredictType[] $VALUES;
        public static final PredictType BEFORE_WEAK_NET_CHECK;
        public static final PredictType FEED_REFRESH_REPLACE;
        public static final PredictType LOADMORE;
        public static final PredictType ON_BIND;

        public static EnumEntries<PredictType> getEntries() {
            return $ENTRIES;
        }

        public static PredictType[] values() {
            return (PredictType[]) $VALUES.clone();
        }

        static {
            PredictType predictType = new PredictType("ON_BIND", 0);
            ON_BIND = predictType;
            PredictType predictType2 = new PredictType("LOADMORE", 1);
            LOADMORE = predictType2;
            PredictType predictType3 = new PredictType("BEFORE_WEAK_NET_CHECK", 2);
            BEFORE_WEAK_NET_CHECK = predictType3;
            PredictType predictType4 = new PredictType("FEED_REFRESH_REPLACE", 3);
            FEED_REFRESH_REPLACE = predictType4;
            PredictType[] predictTypeArr = {predictType, predictType2, predictType3, predictType4};
            $VALUES = predictTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(predictTypeArr);
        }

        public static PredictType valueOf(String str) {
            return (PredictType) Enum.valueOf(PredictType.class, str);
        }

        public PredictType(String str, int i) {
        }
    }

    static {
        LIVE_AI_PREVIEW_PREDICT_CONFIG live_ai_preview_predict_config = LIVE_AI_PREVIEW_PREDICT_CONFIG.INSTANCE;
        b = live_ai_preview_predict_config.getValue().getEnable();
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("live_ai_preview_predict_key", 0);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        c = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        d = live_ai_preview_predict_config.getValue().getCompareThresholds();
        e = live_ai_preview_predict_config.getValue().getSyncEnable();
    }

    public static boolean LIZJ(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.optInt("predict_type") == PredictType.FEED_REFRESH_REPLACE.ordinal()) {
            return true;
        }
        return false;
    }

    public static JSONObject LIZIZ(InferResponse inferResponse) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("error_code", Integer.valueOf(inferResponse.LIZJ));
            Result.m1866constructorimpl(jSONObject.putOpt("error_msg", inferResponse.getRawString()));
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.ai.im.ser.pre55.pre119", "buildFailureResult", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return jSONObject;
        }
    }

    public static void LJ(InferResponse inferResponse) {
        InterfaceC910970Zhk interfaceC910970Zhk;
        JSONObject jSONObject;
        C910960Zhj c910960Zhj;
        JSONObject jSONObject2;
        JSONArray jSONArrayOptJSONArray;
        C910960Zhj c910960Zhj2;
        WeakReference<InterfaceC910970Zhk> weakReference = f;
        if (weakReference != null && (interfaceC910970Zhk = weakReference.get()) != null) {
            boolean z = true;
            if (!inferResponse.LIZ || !(inferResponse instanceof C910960Zhj)) {
                z = false;
            }
            if (!z) {
                interfaceC910970Zhk.LIZ(LIZIZ(inferResponse));
                f = null;
                return;
            }
            if ((inferResponse instanceof C910960Zhj) && (c910960Zhj2 = (C910960Zhj) inferResponse) != null) {
                jSONObject = c910960Zhj2.LJFF;
            } else {
                jSONObject = null;
            }
            if (LIZJ(jSONObject)) {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    if (inferResponse instanceof C910960Zhj) {
                        c910960Zhj = (C910960Zhj) inferResponse;
                    } else {
                        c910960Zhj = null;
                    }
                    if (c910960Zhj == null || (jSONObject2 = c910960Zhj.LJFF) == null) {
                        jSONArrayOptJSONArray = null;
                    } else {
                        jSONArrayOptJSONArray = jSONObject2.optJSONArray("room_ids");
                    }
                    Result.m1866constructorimpl(jSONObject3.putOpt("room_ids", jSONArrayOptJSONArray));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.ai.im.ser.pre55.pre119", "handleFeedRefreshReplaceCallback", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                interfaceC910970Zhk.LIZ(jSONObject3);
                f = null;
            }
        }
    }

    @Override // X.InterfaceC911610Zim
    public final void LIZ(InferResponse inferResponse) {
        C910960Zhj c910960Zhj;
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        if (inferResponse.LIZ && (inferResponse instanceof C910960Zhj)) {
            InterfaceC912590ZkM featureManager = null;
            if ((inferResponse instanceof C910960Zhj) && (c910960Zhj = (C910960Zhj) inferResponse) != null && (jSONObject = c910960Zhj.LJFF) != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("strategy")) != null) {
                IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                if (iFeatureService != null) {
                    featureManager = iFeatureService.getFeatureManager();
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("features");
                if (jSONObjectOptJSONObject2 != null && featureManager != null) {
                    featureManager.LJIILJJIL("preview_show_score_predict", jSONObjectOptJSONObject2);
                }
                String strOptString = jSONObjectOptJSONObject.optString("cached_results");
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() > 0) {
                    c.storeString("preview_show_score_predict_cached_results", strOptString);
                }
            }
        }
        LJ(inferResponse);
    }

    public final boolean LJFF(JSONObject params, InterfaceC910970Zhk interfaceC910970Zhk) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!b) {
            return false;
        }
        final String strValueOf = String.valueOf(System.currentTimeMillis());
        if (interfaceC910970Zhk != null && LIZJ(params)) {
            f = new WeakReference<>(interfaceC910970Zhk);
            ScheduledExecutorService scheduledThreadPool = TTExecutors.getScheduledThreadPool();
            final long maxExecuteDuration = LIVE_AI_PREVIEW_PREDICT_CONFIG.INSTANCE.getValue().getMaxExecuteDuration();
            if (scheduledThreadPool == null || scheduledThreadPool.schedule(new Runnable(strValueOf, maxExecuteDuration) { // from class: X.0Zhi
                public CallbackRunnable _d_p;
                public final /* synthetic */ long a;

                {
                    this.a = maxExecuteDuration;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Prediction timed out after ");
                    sb.append(this.a);
                    sb.append(" ms");
                    InferResponse inferResponse = new InferResponse(-999, StringBuilderCache.release(sb), false, false);
                    PreviewShowScorePredictManager.a.getClass();
                    PreviewShowScorePredictManager.LJ(inferResponse);
                }
            }, maxExecuteDuration, TimeUnit.MILLISECONDS) == null) {
                interfaceC910970Zhk.LIZ(LIZIZ(new InferResponse(-999, "Scheduled executor not available", false, false)));
                f = null;
            }
        }
        final ALambdaS198S1100000_22 aLambdaS198S1100000_22 = new ALambdaS198S1100000_22(strValueOf, params, 0);
        if (e) {
            ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
            if (normalExecutor == null || normalExecutor.submit(new Runnable(aLambdaS198S1100000_22) { // from class: X.0UVu
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS198S1100000_22, "function");
                    this.a = aLambdaS198S1100000_22;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            }) == null) {
                if (interfaceC910970Zhk != null) {
                    interfaceC910970Zhk.LIZ(LIZIZ(new InferResponse(-999, "Executor not available", false, false)));
                }
                f = null;
                return false;
            }
            return true;
        }
        aLambdaS198S1100000_22.invoke();
        return true;
    }

    public static void LIZLLL(List list, Set set) {
        InterfaceC912590ZkM featureManager;
        int iIntValue;
        Integer intOrNull;
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            int size = set.size();
            Iterator it = set.iterator();
            float f2 = 0.0f;
            float f3 = 0.0f;
            while (it.hasNext()) {
                String str = (String) CollectionsKt___CollectionsKt.getOrNull(StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{"_"}, false, 0, 6, (Object) null), 1);
                if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
                    iIntValue = intOrNull.intValue();
                } else {
                    iIntValue = 0;
                }
                f3 += iIntValue;
                List<Integer> list2 = d;
                if (list2 != null) {
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        int iIntValue2 = ((Number) it2.next()).intValue();
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            String str2 = (String) it3.next();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("preview_show_score_predict_larger_than_");
                            sb.append(iIntValue2);
                            sb.append("_counts_");
                            sb.append(str2);
                            String strRelease = StringBuilderCache.release(sb);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("preview_show_score_predict_larger_than_");
                            sb2.append(iIntValue2);
                            sb2.append("_percent_");
                            sb2.append(str2);
                            String strRelease2 = StringBuilderCache.release(sb2);
                            if (iIntValue >= iIntValue2) {
                                int iIntValue3 = ((Number) featureManager.getFeature(strRelease, 0)).intValue() + 1;
                                featureManager.LJIILL(strRelease, Integer.valueOf(iIntValue3), FeatureType.DYNAMIC);
                                featureManager.LJIILL(strRelease2, Float.valueOf(iIntValue3 / size), FeatureType.DYNAMIC);
                            }
                        }
                    }
                }
            }
            if (size > 0) {
                f2 = f3 / size;
            }
            Iterator it4 = list.iterator();
            while (it4.hasNext()) {
                String str3 = (String) it4.next();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("preview_show_score_predict_counts_");
                sb3.append(str3);
                featureManager.LJIILL(StringBuilderCache.release(sb3), Integer.valueOf(size), FeatureType.DYNAMIC);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("preview_show_score_predict_avg_score_");
                sb4.append(str3);
                featureManager.LJIILL(StringBuilderCache.release(sb4), Float.valueOf(f2), FeatureType.DYNAMIC);
            }
        }
    }
}
