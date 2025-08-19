package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02Fd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C599002Fd {
    public final ConcurrentHashMap<String, ConcurrentHashMap<String, Long>> LIZ = new ConcurrentHashMap<>();
    public final Object LIZIZ = new Object();

    public static double LIZ(double d) {
        try {
            String str = String.format("%.3f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(this, *args)");
            return Double.parseDouble(StringsKt__StringsJVMKt.replace$default(str, Constants.ACCEPT_TIME_SEPARATOR_SP, "", false, 4, (Object) null));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.hu.t.TimestampRecorder", "getFormatNum", "java/lang/Exception", ProfileManager.VERSION);
            return 0.0d;
        }
    }

    public final JSONObject LIZIZ(String scopeKey) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        long jOptLong;
        long jOptLong2;
        Intrinsics.checkNotNullParameter(scopeKey, "scopeKey");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("__not_matched", new JSONObject());
        jSONObject.put("__total_cost", "");
        ConcurrentHashMap<String, Long> concurrentHashMap = this.LIZ.get(scopeKey);
        if (concurrentHashMap == null) {
            return new JSONObject();
        }
        Set<String> setKeySet = concurrentHashMap.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "recordDetail.keys");
        double d = 0.0d;
        for (String it : setKeySet) {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            Long l = concurrentHashMap.get(it);
            if (l == null) {
                l = 0L;
            }
            Intrinsics.checkNotNullExpressionValue(l, "recordDetail[rawFlagKey] ?: 0L");
            long jLongValue = l.longValue();
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it, new String[]{"##"}, false, 0, 6, (Object) null);
            if (jLongValue == 0 || ((CharSequence) listSplit$default.get(0)).length() == 0 || (!Intrinsics.areEqual(listSplit$default.get(1), "start") && !Intrinsics.areEqual(listSplit$default.get(1), "end"))) {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("__not_matched");
                if (jSONObjectOptJSONObject2 != null) {
                    jSONObjectOptJSONObject2.putOpt(it, Long.valueOf(jLongValue));
                }
            } else if (jSONObject.optJSONObject((String) listSplit$default.get(0)) == null) {
                jSONObject.putOpt((String) listSplit$default.get(0), new JSONObject());
            }
            if (Intrinsics.areEqual(listSplit$default.get(1), "start")) {
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject((String) listSplit$default.get(0));
                if (jSONObjectOptJSONObject3 != null) {
                    jSONObjectOptJSONObject3.putOpt("start", Long.valueOf(jLongValue));
                }
            } else if (Intrinsics.areEqual(listSplit$default.get(1), "end") && (jSONObjectOptJSONObject = jSONObject.optJSONObject((String) listSplit$default.get(0))) != null) {
                jSONObjectOptJSONObject.putOpt("end", Long.valueOf(jLongValue));
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject((String) listSplit$default.get(0));
            if (jSONObjectOptJSONObject4 != null) {
                jOptLong = jSONObjectOptJSONObject4.optLong("start", 0L);
            } else {
                jOptLong = 0;
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject((String) listSplit$default.get(0));
            if (jSONObjectOptJSONObject5 != null) {
                jOptLong2 = jSONObjectOptJSONObject5.optLong("end", 0L);
            } else {
                jOptLong2 = 0;
            }
            if (jOptLong != 0 && jOptLong2 != 0) {
                d += (jOptLong2 - jOptLong) / 1000000.0d;
                JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject((String) listSplit$default.get(0));
                if (jSONObjectOptJSONObject6 != null) {
                    jSONObjectOptJSONObject6.putOpt("cost", Double.valueOf(LIZ(d)));
                }
            }
        }
        jSONObject.put("__total_cost", LIZ(d));
        return jSONObject;
    }

    public final void LIZLLL(String scopeKey, String flagKeyPrefix) {
        Intrinsics.checkNotNullParameter(scopeKey, "scopeKey");
        Intrinsics.checkNotNullParameter(flagKeyPrefix, "flagKeyPrefix");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(flagKeyPrefix);
        sb.append("##start");
        LIZJ(this, scopeKey, StringBuilderCache.release(sb));
    }

    public final void LJ(String scopeKey, String flagKeyPrefix) {
        Intrinsics.checkNotNullParameter(scopeKey, "scopeKey");
        Intrinsics.checkNotNullParameter(flagKeyPrefix, "flagKeyPrefix");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(flagKeyPrefix);
        sb.append("##end");
        LIZJ(this, scopeKey, StringBuilderCache.release(sb));
    }

    public static void LIZJ(C599002Fd c599002Fd, String scopeKey, String flagKey) {
        long jNanoTime = System.nanoTime();
        c599002Fd.getClass();
        Intrinsics.checkNotNullParameter(scopeKey, "scopeKey");
        Intrinsics.checkNotNullParameter(flagKey, "flagKey");
        synchronized (c599002Fd.LIZIZ) {
            if (c599002Fd.LIZ.get(scopeKey) == null) {
                c599002Fd.LIZ.put(scopeKey, new ConcurrentHashMap<>());
            }
            ConcurrentHashMap<String, Long> concurrentHashMap = c599002Fd.LIZ.get(scopeKey);
            if (concurrentHashMap != null) {
                concurrentHashMap.put(flagKey, Long.valueOf(jNanoTime));
            }
        }
    }
}
