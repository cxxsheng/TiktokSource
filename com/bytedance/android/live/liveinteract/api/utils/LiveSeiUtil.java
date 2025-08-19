package com.bytedance.android.live.liveinteract.api.utils;

import X.C283970Axs;
import android.text.TextUtils;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class LiveSeiUtil {
    public static final LiveSeiUtil INSTANCE = new LiveSeiUtil();
    public static final List<String> LIZ = (List) new SettingKey<List<? extends String>>() { // from class: X.0Arc
        {
            CollectionsKt__CollectionsKt.mutableListOf("ktv_sei", "ktv_midi_sei", "ktv_hot_sei", "ktv_score_sei", "ktv_midi_feedback_sei", "ktv_order_song_sei", "ktv_chorus_midi");
            CollectionsKt__CollectionsKt.mutableListOf("ktv_sei", "ktv_midi_sei", "ktv_hot_sei", "ktv_score_sei", "ktv_midi_feedback_sei", "ktv_order_song_sei", "ktv_chorus_midi");
        }
    }.getValue();
    public static final List<String> LIZIZ = (List) new SettingKey<List<? extends String>>() { // from class: X.0Ard
        {
            CollectionsKt__CollectionsKt.mutableListOf("TTLiveSDK_Android", "TTLiveSDK_IOS", "TTLiveSDK_Windows", "app_data", "ktv_sei", "ktv_midi_sei", "ktv_hot_sei", "ktv_score_sei", "interact_video_sei", "ktv_midi_feedback_sei", "ktv_order_song_sei", "audio_mv_sei", "hamlet_avatar_sei", "music_beat_result", "ktv_chorus_midi");
            CollectionsKt__CollectionsKt.mutableListOf("TTLiveSDK_Android", "TTLiveSDK_IOS", "TTLiveSDK_Windows", "app_data", "ktv_sei", "ktv_midi_sei", "ktv_hot_sei", "ktv_score_sei", "interact_video_sei", "ktv_midi_feedback_sei", "ktv_order_song_sei", "interact_full_video_sei", "audio_mv_sei", "hamlet_avatar_sei", "music_beat_result", "ktv_chorus_midi");
        }
    }.getValue();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(34));
    public static final FifoMap<Integer, JSONObject> LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final FIFOConcurrentMap<Integer, JSONObject> LJI;

    static {
        C283970Axs c283970Axs = new SettingKey<Integer>() { // from class: X.0Axs
        };
        Integer value = c283970Axs.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZLLL = new FifoMap<>(value.intValue());
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(119));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(31));
        LJFF = lazy;
        Integer value2 = c283970Axs.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        int iIntValue = value2.intValue();
        Boolean bool = (Boolean) lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(bool, "<get-seiRemoveOptimize>(...)");
        LJI = new FIFOConcurrentMap<>(iIntValue, bool.booleanValue());
    }

    public final boolean checkSeiValid(String seiString) {
        List<String> list;
        Intrinsics.checkNotNullParameter(seiString, "seiString");
        if (TextUtils.isEmpty(seiString) || !isJSONType(seiString) || (list = LIZIZ) == null) {
            return false;
        }
        for (String str : list) {
            if (!TextUtils.isEmpty(str) && StringsKt__StringsKt.contains$default((CharSequence) seiString, (CharSequence) str, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public final JSONObject readSeiCache(String str) {
        if (str != null) {
            INSTANCE.getClass();
            if (((Boolean) LJ.getValue()).booleanValue()) {
                return LJI.get(Integer.valueOf(str.hashCode()));
            }
            return LIZLLL.get(Integer.valueOf(str.hashCode()));
        }
        return null;
    }

    public final JSONObject getRawSeiJsonObject(String rawJson) {
        Intrinsics.checkNotNullParameter(rawJson, "rawJson");
        if (TextUtils.isEmpty(rawJson)) {
            return new JSONObject();
        }
        try {
            if (((Boolean) LIZJ.getValue()).booleanValue()) {
                if (((Boolean) LJ.getValue()).booleanValue()) {
                    JSONObject jSONObject = LJI.get(Integer.valueOf(rawJson.hashCode()));
                    if (jSONObject == null) {
                        return new JSONObject(rawJson);
                    }
                    return jSONObject;
                }
                JSONObject jSONObject2 = LIZLLL.get(Integer.valueOf(rawJson.hashCode()));
                if (jSONObject2 == null) {
                    return new JSONObject(rawJson);
                }
                return jSONObject2;
            }
            return new JSONObject(rawJson);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.api.ut.liv287", "graseijob", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public final boolean isJSONType(String str) {
        int i;
        boolean z;
        if (str == null || !(!StringsKt__StringsKt.isBlank(str))) {
            return false;
        }
        int length = str.length() - 1;
        int i2 = 0;
        boolean z2 = false;
        while (i2 <= length) {
            if (!z2) {
                i = i2;
            } else {
                i = length;
            }
            if (Intrinsics.compare((int) str.charAt(i), 32) <= 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z2) {
                if (!z) {
                    z2 = true;
                } else {
                    i2++;
                }
            } else {
                if (!z) {
                    break;
                }
                length--;
            }
        }
        String string = str.subSequence(i2, length + 1).toString();
        if ((!StringsKt__StringsJVMKt.startsWith$default(string, "{", false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(string, "}", false, 2, null)) && (!StringsKt__StringsJVMKt.startsWith$default(string, "[", false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(string, "]", false, 2, null))) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(String str, boolean z) {
        if (z) {
            return true;
        }
        if (str != null) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "TTLiveSDK_Android", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "TTLiveSDK_IOS", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "TTLiveSDK_Windows", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "app_data", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "multi_view_data", false, 2, (Object) null)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void writeSeiCache(String seiJsonString, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(seiJsonString, "seiJsonString");
        if (((Boolean) LJ.getValue()).booleanValue()) {
            if (jSONObject != null) {
                LJI.put(Integer.valueOf(seiJsonString.hashCode()), jSONObject);
                return;
            }
            return;
        }
        LIZLLL.put(Integer.valueOf(seiJsonString.hashCode()), jSONObject);
    }

    public final Pair<String, JSONObject> appDataSei(String str, JSONObject jSONObject) {
        boolean z = false;
        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "app_data", false, 2, (Object) null)) {
            z = true;
        }
        if (z) {
            if (jSONObject == null) {
                try {
                    jSONObject = INSTANCE.getRawSeiJsonObject(str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.api.ut.liv287", "appdsei", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                        return TuplesKt.to("", null);
                    }
                }
            }
            if (jSONObject.has("info") && jSONObject.has("source") && TextUtils.equals(jSONObject.optString("source"), "zego")) {
                Object obj = jSONObject.get("info");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                jSONObject = (JSONObject) obj;
            }
            String strOptString = jSONObject.optString("app_data");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String strReplace = new Regex("\\\\").replace(strOptString, "");
            return TuplesKt.to(strReplace, new JSONObject(strReplace));
        }
        return TuplesKt.to("", null);
    }
}
