package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.infra.FeatureCtrTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12vJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19952612vJ extends C19948612uf {
    public static final C19952612vJ b = new C19952612vJ();
    public static boolean c = true;
    public static final Set<String> d = new LinkedHashSet();
    public static final Map<String, Pair<Float, Float>> e;

    static {
        Float fValueOf = Float.valueOf(26.0f);
        Float fValueOf2 = Float.valueOf(234.0f);
        Float fValueOf3 = Float.valueOf(3.0f);
        Float fValueOf4 = Float.valueOf(257.0f);
        Float fValueOf5 = Float.valueOf(0.0f);
        e = MapsKt__MapsKt.mapOf(TuplesKt.to("click_comment_button", new Pair(fValueOf, fValueOf2)), TuplesKt.to("enter_personal_detail", new Pair(Float.valueOf(5.4f), Float.valueOf(255.0f))), TuplesKt.to("enter_music_detail", new Pair(Float.valueOf(2.0f), Float.valueOf(258.0f))), TuplesKt.to("click_more_button", new Pair(fValueOf3, fValueOf4)), TuplesKt.to("enter_tag_detail", new Pair(fValueOf5, fValueOf5)), TuplesKt.to("poi_click", new Pair(fValueOf5, fValueOf5)), TuplesKt.to("share", new Pair(fValueOf5, fValueOf5)), TuplesKt.to("like", new Pair(fValueOf, fValueOf2)), TuplesKt.to("follow", new Pair(fValueOf3, fValueOf4)), TuplesKt.to("favourite_video", new Pair(fValueOf3, fValueOf4)), TuplesKt.to("livesdk_live_play", new Pair(fValueOf5, fValueOf5)));
    }

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureCtrTypeConfig fTypeCtr;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeCtr = features.getFTypeCtr()) != null && fTypeCtr.getEnable() && c) {
            c = false;
            C595102Dq.LIZ().LJIIJ(C19952912vM.a);
            for (String str : C19952912vM.c) {
                if (C19952912vM.a.LIZJ(str) && !Intrinsics.areEqual(str, "video_play")) {
                    d.add(str);
                }
            }
        }
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        InputFeaturesConfig features;
        FeatureCtrTypeConfig fTypeCtr;
        Map<String, Float> map;
        float f;
        float f2;
        float f3;
        float f4;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI == null || (features = smartSceneConfigLJIIJJI.getFeatures()) == null || (fTypeCtr = features.getFTypeCtr()) == null || !fTypeCtr.getEnable()) {
            return;
        }
        Map<String, Object> mapLIZLLL = inputData.LIZLLL();
        C19952712vK c19952712vK = C19952712vK.LIZIZ;
        Set<String> events = d;
        Map<String, Pair<Float, Float>> smoothingParams = e;
        c19952712vK.getClass();
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(smoothingParams, "smoothingParams");
        if (C19952712vK.LJII) {
            map = C19952712vK.LJI;
        } else {
            for (String event : events) {
                int iLIZIZ = C199926134f.LIZIZ("ctr_daily_video_play", 0);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ctr_daily_");
                sb.append(event);
                String key = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(key, "key");
                int iLIZIZ2 = C199926134f.LIZIZ(key, 0);
                if (iLIZIZ == 0) {
                    f = 0.0f;
                } else {
                    f = iLIZIZ2 / iLIZIZ;
                }
                Float fValueOf = Float.valueOf(f);
                Map<String, Float> map2 = C19952712vK.LJI;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ctr_");
                sb2.append(event);
                sb2.append('_');
                sb2.append("daily");
                map2.put(StringBuilderCache.release(sb2), fValueOf);
                Pair<Float, Float> pair = smoothingParams.get(event);
                if (pair == null) {
                    pair = new Pair<>(Float.valueOf(0.0f), Float.valueOf(0.0f));
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("sms_clt_ctr_");
                sb3.append(event);
                sb3.append('_');
                sb3.append("daily");
                String strRelease = StringBuilderCache.release(sb3);
                C19952812vL c19952812vL = C19952712vK.LJIIIIZZ;
                c19952812vL.getClass();
                Intrinsics.checkNotNullParameter(event, "event");
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("smoothed_client_");
                sb4.append('_');
                sb4.append("beta");
                sb4.append('_');
                sb4.append(event);
                float fLIZ = C199926134f.LIZ(StringBuilderCache.release(sb4), 0.0f);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("smoothed_client_");
                sb5.append('_');
                sb5.append("alpha");
                sb5.append('_');
                sb5.append(event);
                float f5 = iLIZIZ2;
                float f6 = fLIZ + f5;
                float f7 = iLIZIZ;
                float fLIZ2 = (C199926134f.LIZ(StringBuilderCache.release(sb5), 0.0f) + f7) - f5;
                c19952812vL.LIZ = f6;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("smoothed_client_");
                sb6.append('_');
                sb6.append("beta");
                sb6.append('_');
                sb6.append(event);
                C199926134f.LJIIJ(StringBuilderCache.release(sb6), c19952812vL.LIZ);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("smoothed_client_");
                sb7.append('_');
                sb7.append("alpha");
                sb7.append('_');
                sb7.append(event);
                C199926134f.LJIIJ(StringBuilderCache.release(sb7), c19952812vL.LIZ);
                float f8 = fLIZ2 + f6;
                if (f8 == 0.0f) {
                    f2 = 0.0f;
                } else {
                    f2 = f6 / f8;
                }
                map2.put(strRelease, Float.valueOf(f2));
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("sms_cld_ctr_");
                sb8.append(event);
                sb8.append('_');
                sb8.append("daily");
                String strRelease2 = StringBuilderCache.release(sb8);
                float fFloatValue = pair.getFirst().floatValue() + f5;
                float fFloatValue2 = ((pair.getSecond().floatValue() + f7) - f5) + fFloatValue;
                if (fFloatValue2 == 0.0f) {
                    f3 = 0.0f;
                } else {
                    f3 = fFloatValue / fFloatValue2;
                }
                map2.put(strRelease2, Float.valueOf(f3));
                int iSumOfInt = CollectionsKt___CollectionsKt.sumOfInt(new C0ISY("video_play").LIZ());
                float fSumOfInt = CollectionsKt___CollectionsKt.sumOfInt(new C0ISY(event).LIZ());
                if (iSumOfInt == 0) {
                    f4 = 0.0f;
                } else {
                    f4 = fSumOfInt / iSumOfInt;
                }
                Float fValueOf2 = Float.valueOf(f4);
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("ctr_");
                sb9.append(event);
                sb9.append('_');
                sb9.append("weekly");
                map2.put(StringBuilderCache.release(sb9), fValueOf2);
                C19952712vK.LJII = true;
            }
            map = C19952712vK.LJI;
        }
        for (Map.Entry<String, Float> entry : map.entrySet()) {
            mapLIZLLL.put(entry.getKey(), Float.valueOf(entry.getValue().floatValue()));
        }
    }
}
