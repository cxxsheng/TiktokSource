package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.port.in.recommend.FeatureInfoResultConfig;
import com.ss.android.ugc.aweme.port.in.recommend.FeatureInfoResultData;
import com.ss.android.ugc.aweme.port.in.recommend.FeatureInfoResultWrapper;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.087h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21074087h {
    public static final C21074087h LIZ = new C21074087h();

    public static String LIZIZ(String str) {
        if (str == null) {
            return null;
        }
        return LIZJ(str, new FeatureInfoResultConfig(true, true, true, false, false, false, true, UserPublishActiveness.INVALID_VALUE));
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x009d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0060 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C21077087k LIZ(java.lang.String r6) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21074087h.LIZ(java.lang.String):X.087k");
    }

    public static String LIZLLL(String str, boolean z) {
        String json = GsonUtil.toJson(MapsKt__MapsKt.mapOf(TuplesKt.to("success", Boolean.valueOf(z)), TuplesKt.to("material_info", str)));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public static String LIZJ(String wrapperJson, FeatureInfoResultConfig config) {
        List<FeatureInfoResultData.Clip128Feature> clip_128_30m_features;
        List<FeatureInfoResultData.Clip128Feature> clip_128_features;
        List<List<FeatureInfoResultData.C3300Feature>> c3_300_features;
        Intrinsics.checkNotNullParameter(wrapperJson, "wrapperJson");
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            List<FeatureInfoResultData> list = (List) GsonUtil.getGson().fromJson(((FeatureInfoResultWrapper) GsonUtil.getGson().fromJson(wrapperJson, new TypeToken<FeatureInfoResultWrapper>() { // from class: X.087j
            }.getType())).getMaterial_info(), new TypeToken<List<? extends FeatureInfoResultData>>() { // from class: X.087g
            }.getType());
            if (list == null || list.isEmpty()) {
                return null;
            }
            for (FeatureInfoResultData featureInfoResultData : list) {
                if (!config.getC300()) {
                    featureInfoResultData.setC3_300_features(null);
                }
                if (!config.getClip128()) {
                    featureInfoResultData.setClip_128_features(null);
                }
                if (!config.getContentInfo()) {
                    featureInfoResultData.setContent_info(null);
                }
                if (!config.getMetaInfo()) {
                    featureInfoResultData.setMeta_info(null);
                }
                if (!config.getC3Features()) {
                    featureInfoResultData.setC3_features(null);
                }
                if (!config.getClip128_30m()) {
                    featureInfoResultData.setClip_128_30m_features(null);
                }
            }
            if (config.getMergeResult()) {
                FeatureInfoResultData featureInfoResultData2 = new FeatureInfoResultData(new ArrayList(), new ArrayList(), new ArrayList(), null, null, null, null);
                for (FeatureInfoResultData featureInfoResultData3 : list) {
                    List<List<FeatureInfoResultData.C3300Feature>> c3_300_features2 = featureInfoResultData3.getC3_300_features();
                    if (c3_300_features2 != null && (c3_300_features = featureInfoResultData2.getC3_300_features()) != null) {
                        c3_300_features.addAll(c3_300_features2);
                    }
                    List<FeatureInfoResultData.Clip128Feature> clip_128_features2 = featureInfoResultData3.getClip_128_features();
                    if (clip_128_features2 != null && (clip_128_features = featureInfoResultData2.getClip_128_features()) != null) {
                        clip_128_features.addAll(clip_128_features2);
                    }
                    List<FeatureInfoResultData.Clip128Feature> clip_128_30m_features2 = featureInfoResultData3.getClip_128_30m_features();
                    if (clip_128_30m_features2 != null && (clip_128_30m_features = featureInfoResultData2.getClip_128_30m_features()) != null) {
                        clip_128_30m_features.addAll(clip_128_30m_features2);
                    }
                }
                return GsonUtil.toJson(CollectionsKt__CollectionsJVMKt.listOf(featureInfoResultData2));
            }
            return GsonUtil.toJson(list);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.por1.in.rec2.fea14", "gfeaifj", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getFeatureInfoFromJson#params ==> 解析失败: ");
            sb.append(e.getMessage());
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
    }
}
