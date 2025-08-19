package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import org.json.JSONObject;

/* renamed from: X.12vc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19954512vc {
    public static Float LIZIZ(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        if (!TextUtils.isEmpty(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))) {
            try {
                String strOptString2 = jSONObject.optString("volume_info", "");
                if (!TextUtils.isEmpty(strOptString2)) {
                    JSONObject jSONObject2 = new JSONObject(strOptString2);
                    String strOptString3 = jSONObject2.optString("Loudness");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strOptString3);
                    JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("Metrics");
                    if (jSONObjectOptJSONObject2 != null) {
                        jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("Loudness");
                    } else {
                        jSONObjectOptJSONObject = null;
                    }
                    if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("Integrated")) != null) {
                        Float floatOrNull2 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strOptString);
                        if (floatOrNull2 != null) {
                            return floatOrNull2;
                        }
                    }
                    return floatOrNull;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.ut.mlv2", "gvoilou", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static ConcurrentHashMap LIZ(Aweme aweme) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        float fFloatValue;
        Float floatOrNull;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        JSONObject metaJson = aweme.getMetaJson();
        if (metaJson != null) {
            try {
                String strOptString4 = metaJson.optString("volume_info", "");
                if (TextUtils.isEmpty(strOptString4)) {
                    strOptString = "";
                    strOptString2 = "";
                    strOptString3 = "";
                } else {
                    JSONObject jSONObject = new JSONObject(strOptString4);
                    strOptString = jSONObject.optString("Loudness", "");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("Metrics");
                    JSONObject jSONObjectOptJSONObject4 = null;
                    if (jSONObjectOptJSONObject3 != null) {
                        jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("Loudness");
                    } else {
                        jSONObjectOptJSONObject = null;
                    }
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString5 = jSONObjectOptJSONObject.optString("Integrated", "");
                        if (!TextUtils.isEmpty(strOptString5)) {
                            Intrinsics.checkNotNull(strOptString5);
                            strOptString = strOptString5;
                        }
                    }
                    String strOptString6 = jSONObject.optString("LoudnessRange");
                    Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                    Float floatOrNull2 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strOptString6);
                    if (floatOrNull2 != null) {
                        concurrentHashMap.put("loudness_range", Float.valueOf(floatOrNull2.floatValue()));
                    }
                    String strOptString7 = jSONObject.optString("LoudnessRangeStart");
                    Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                    Float floatOrNull3 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strOptString7);
                    if (floatOrNull3 != null) {
                        concurrentHashMap.put("loudness_range_start", Float.valueOf(floatOrNull3.floatValue()));
                    }
                    String strOptString8 = jSONObject.optString("LoudnessRangeEnd");
                    Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
                    Float floatOrNull4 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strOptString8);
                    if (floatOrNull4 != null) {
                        concurrentHashMap.put("loudness_range_end", Float.valueOf(floatOrNull4.floatValue()));
                    }
                    String strOptString9 = jSONObject.optString("MaximumMomentaryLoudness");
                    Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
                    Float floatOrNull5 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strOptString9);
                    if (floatOrNull5 != null) {
                        concurrentHashMap.put("maximum_momentary_loudness", Float.valueOf(floatOrNull5.floatValue()));
                    }
                    String strOptString10 = jSONObject.optString("MaximumShortTermLoudness");
                    Intrinsics.checkNotNullExpressionValue(strOptString10, "optString(...)");
                    Float floatOrNull6 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strOptString10);
                    if (floatOrNull6 != null) {
                        concurrentHashMap.put("maximum_short_term_loudness", Float.valueOf(floatOrNull6.floatValue()));
                    }
                    strOptString3 = jSONObject.optString("Peak", "");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    strOptString2 = jSONObject.optString("Version", "");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    if (jSONObjectOptJSONObject3 != null) {
                        jSONObjectOptJSONObject2 = jSONObjectOptJSONObject3.optJSONObject("Phase");
                    } else {
                        jSONObjectOptJSONObject2 = null;
                    }
                    if (jSONObjectOptJSONObject2 != null) {
                        String strOptString11 = jSONObjectOptJSONObject2.optString("RMSDownmixDiff", "");
                        Intrinsics.checkNotNull(strOptString11);
                        Float floatOrNull7 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strOptString11);
                        if (floatOrNull7 != null) {
                            concurrentHashMap.put("phase_rms_downmix_diff", Float.valueOf(floatOrNull7.floatValue()));
                        }
                    }
                    if (jSONObjectOptJSONObject3 != null) {
                        jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("RMSStats");
                    }
                    if (jSONObjectOptJSONObject4 != null) {
                        String strOptString12 = jSONObjectOptJSONObject4.optString("LRDiff", "");
                        Intrinsics.checkNotNull(strOptString12);
                        Float floatOrNull8 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strOptString12);
                        if (floatOrNull8 != null) {
                            concurrentHashMap.put("rms_lr_diff", Float.valueOf(floatOrNull8.floatValue()));
                        }
                        String strOptString13 = jSONObjectOptJSONObject4.optString("LTotal", "");
                        Intrinsics.checkNotNull(strOptString13);
                        Float floatOrNull9 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strOptString13);
                        if (floatOrNull9 != null) {
                            concurrentHashMap.put("rms_l_total", Float.valueOf(floatOrNull9.floatValue()));
                        }
                        String strOptString14 = jSONObjectOptJSONObject4.optString("RTotal", "");
                        Intrinsics.checkNotNull(strOptString14);
                        Float floatOrNull10 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strOptString14);
                        if (floatOrNull10 != null) {
                            concurrentHashMap.put("rms_r_total", Float.valueOf(floatOrNull10.floatValue()));
                        }
                        String strOptString15 = jSONObjectOptJSONObject4.optString("Peak", "");
                        Intrinsics.checkNotNull(strOptString15);
                        Float floatOrNull11 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strOptString15);
                        if (floatOrNull11 != null) {
                            concurrentHashMap.put("rms_peak", Float.valueOf(floatOrNull11.floatValue()));
                        }
                    }
                }
                if (TextUtils.isEmpty(strOptString3)) {
                    strOptString3 = metaJson.optString("Peak", "");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                }
                Float floatOrNull12 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strOptString3);
                if (floatOrNull12 != null) {
                    concurrentHashMap.put("peak", Float.valueOf(floatOrNull12.floatValue()));
                }
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = metaJson.optString("Loudness", "");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                }
                Float floatOrNull13 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strOptString);
                if (floatOrNull13 != null) {
                    concurrentHashMap.put("loudness", Float.valueOf(floatOrNull13.floatValue()));
                }
                if (!TextUtils.isEmpty(strOptString2) && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strOptString2)) != null) {
                    fFloatValue = floatOrNull.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                concurrentHashMap.put("version", Float.valueOf(fFloatValue));
                return concurrentHashMap;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.ut.mlv2", "getAwemeVolumeInfo", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return concurrentHashMap;
    }
}
