package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.entertainment.EntertainmentFeatureStorage$saveFeatureValue$1;
import java.util.Map;
import java.util.TimeZone;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONObject;

/* renamed from: X.0G8w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414990G8w {
    public static final Keva LIZ;
    public static final Map<String, C0G90> LIZIZ;

    static {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("entertainment_feature_storage", 0);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("playlet_insert_ad_click_block_count", new C0G90() { // from class: X.0G8y
            public final int LIZ = 1;

            @Override // X.C0G90
            public final int LIZIZ() {
                return this.LIZ;
            }

            @Override // X.C0G90
            public final Object LIZJ(String localString) {
                Intrinsics.checkNotNullParameter(localString, "localString");
                return StringsKt__StringNumberConversionsKt.toIntOrNull(localString);
            }

            @Override // X.C0G90
            public final String LIZ(Object featureValue) {
                Intrinsics.checkNotNullParameter(featureValue, "featureValue");
                if (featureValue instanceof Integer) {
                    return String.valueOf(((Number) featureValue).intValue());
                }
                return "";
            }
        }), TuplesKt.to("playlet_insert_ad_click_count", new C0G90() { // from class: X.0G8y
            public final int LIZ = 1;

            @Override // X.C0G90
            public final int LIZIZ() {
                return this.LIZ;
            }

            @Override // X.C0G90
            public final Object LIZJ(String localString) {
                Intrinsics.checkNotNullParameter(localString, "localString");
                return StringsKt__StringNumberConversionsKt.toIntOrNull(localString);
            }

            @Override // X.C0G90
            public final String LIZ(Object featureValue) {
                Intrinsics.checkNotNullParameter(featureValue, "featureValue");
                if (featureValue instanceof Integer) {
                    return String.valueOf(((Number) featureValue).intValue());
                }
                return "";
            }
        }), TuplesKt.to("playlet_insert_ad_skip_count", new C0G90() { // from class: X.0G8y
            public final int LIZ = 1;

            @Override // X.C0G90
            public final int LIZIZ() {
                return this.LIZ;
            }

            @Override // X.C0G90
            public final Object LIZJ(String localString) {
                Intrinsics.checkNotNullParameter(localString, "localString");
                return StringsKt__StringNumberConversionsKt.toIntOrNull(localString);
            }

            @Override // X.C0G90
            public final String LIZ(Object featureValue) {
                Intrinsics.checkNotNullParameter(featureValue, "featureValue");
                if (featureValue instanceof Integer) {
                    return String.valueOf(((Number) featureValue).intValue());
                }
                return "";
            }
        }), TuplesKt.to("playlet_insert_ad_watch_count", new C0G90() { // from class: X.0G8y
            public final int LIZ = 1;

            @Override // X.C0G90
            public final int LIZIZ() {
                return this.LIZ;
            }

            @Override // X.C0G90
            public final Object LIZJ(String localString) {
                Intrinsics.checkNotNullParameter(localString, "localString");
                return StringsKt__StringNumberConversionsKt.toIntOrNull(localString);
            }

            @Override // X.C0G90
            public final String LIZ(Object featureValue) {
                Intrinsics.checkNotNullParameter(featureValue, "featureValue");
                if (featureValue instanceof Integer) {
                    return String.valueOf(((Number) featureValue).intValue());
                }
                return "";
            }
        }), TuplesKt.to("entertainment_last_drag_progress_time", new C0G90() { // from class: X.0G8z
            public final int LIZ = 1;

            @Override // X.C0G90
            public final int LIZIZ() {
                return this.LIZ;
            }

            @Override // X.C0G90
            public final Object LIZJ(String localString) {
                Intrinsics.checkNotNullParameter(localString, "localString");
                return StringsKt__StringNumberConversionsKt.toLongOrNull(localString);
            }

            @Override // X.C0G90
            public final String LIZ(Object featureValue) {
                Intrinsics.checkNotNullParameter(featureValue, "featureValue");
                if (featureValue instanceof Long) {
                    return String.valueOf(((Number) featureValue).longValue());
                }
                return "";
            }
        }), TuplesKt.to("series_drag_progress_bar_count", new C0G90() { // from class: X.0G8x
            public final int LIZ = 1;

            @Override // X.C0G90
            public final int LIZIZ() {
                return this.LIZ;
            }

            @Override // X.C0G90
            public final String LIZ(Object featureValue) {
                Intrinsics.checkNotNullParameter(featureValue, "featureValue");
                if (featureValue instanceof JSONObject) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) featureValue);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                }
                return "";
            }

            @Override // X.C0G90
            public final Object LIZJ(String localString) {
                Intrinsics.checkNotNullParameter(localString, "localString");
                try {
                    return new JSONObject(localString);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.exp2.v2s.bu.ent3.EntertainmentJsonFeatureStorageConfig", "localStringToFeatureValue", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
        }), TuplesKt.to("series_stay_ms", new C0G90() { // from class: X.0G8x
            public final int LIZ = 1;

            @Override // X.C0G90
            public final int LIZIZ() {
                return this.LIZ;
            }

            @Override // X.C0G90
            public final String LIZ(Object featureValue) {
                Intrinsics.checkNotNullParameter(featureValue, "featureValue");
                if (featureValue instanceof JSONObject) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) featureValue);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                }
                return "";
            }

            @Override // X.C0G90
            public final Object LIZJ(String localString) {
                Intrinsics.checkNotNullParameter(localString, "localString");
                try {
                    return new JSONObject(localString);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.exp2.v2s.bu.ent3.EntertainmentJsonFeatureStorageConfig", "localStringToFeatureValue", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
        }), TuplesKt.to("series_like_count", new C0G90() { // from class: X.0G8x
            public final int LIZ = 1;

            @Override // X.C0G90
            public final int LIZIZ() {
                return this.LIZ;
            }

            @Override // X.C0G90
            public final String LIZ(Object featureValue) {
                Intrinsics.checkNotNullParameter(featureValue, "featureValue");
                if (featureValue instanceof JSONObject) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) featureValue);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                }
                return "";
            }

            @Override // X.C0G90
            public final Object LIZJ(String localString) {
                Intrinsics.checkNotNullParameter(localString, "localString");
                try {
                    return new JSONObject(localString);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.exp2.v2s.bu.ent3.EntertainmentJsonFeatureStorageConfig", "localStringToFeatureValue", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
        }), TuplesKt.to("series_share_count", new C0G90() { // from class: X.0G8x
            public final int LIZ = 1;

            @Override // X.C0G90
            public final int LIZIZ() {
                return this.LIZ;
            }

            @Override // X.C0G90
            public final String LIZ(Object featureValue) {
                Intrinsics.checkNotNullParameter(featureValue, "featureValue");
                if (featureValue instanceof JSONObject) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) featureValue);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                }
                return "";
            }

            @Override // X.C0G90
            public final Object LIZJ(String localString) {
                Intrinsics.checkNotNullParameter(localString, "localString");
                try {
                    return new JSONObject(localString);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.exp2.v2s.bu.ent3.EntertainmentJsonFeatureStorageConfig", "localStringToFeatureValue", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
        }));
    }

    public static Object LIZ(String featureKey) {
        Intrinsics.checkNotNullParameter(featureKey, "featureKey");
        C0G90 c0g90 = LIZIZ.get(featureKey);
        if (c0g90 == null) {
            return null;
        }
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playlet");
        sb.append('_');
        sb.append(featureKey);
        String string = keva.getString(StringBuilderCache.release(sb), "");
        if (string == null || string.length() == 0) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(string);
        String strOptString = jSONObject.optString("feature_value");
        long jOptLong = jSONObject.optLong("feature_update_at");
        if (strOptString != null && strOptString.length() != 0 && c0g90.LIZIZ() == 1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = 86400000;
            long rawOffset = (jCurrentTimeMillis - ((TimeZone.getDefault().getRawOffset() + jCurrentTimeMillis) % j)) + 14400000;
            long j2 = j + rawOffset;
            if (rawOffset <= jOptLong && jOptLong <= j2) {
                return c0g90.LIZJ(strOptString);
            }
        }
        return null;
    }

    public static void LIZIZ(Object featureValue, String prefix, String featureKey) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(featureKey, "featureKey");
        Intrinsics.checkNotNullParameter(featureValue, "featureValue");
        C0G90 c0g90 = LIZIZ.get(featureKey);
        if (c0g90 == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new EntertainmentFeatureStorage$saveFeatureValue$1(c0g90, featureValue, prefix, featureKey, null), 3, null);
    }
}
