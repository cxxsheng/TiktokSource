package com.android.ttcjpaysdk.base.ktextension;

import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class KtSafeMethodExtensionKt {
    public static final long secondsToMilliseconds(long j) {
        return j * 1000;
    }

    public static final <R> R tf(boolean z, R r, R r2) {
        return !z ? r2 : r;
    }

    public static final JSONObject safeCreate(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        try {
            return new JSONObject(map);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final JSONObject safeInstance(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    public static final JSONObject safeCreate(String jsonStr) {
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        try {
            return new JSONObject(jsonStr);
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    public static final JSONArray safeCreateJsonArray(String jsonStr) {
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        try {
            return new JSONArray(jsonStr);
        } catch (Exception unused) {
            return new JSONArray();
        }
    }

    public static final JSONObject safeToJson(Map<?, ?> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        try {
            return new JSONObject(map);
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    public static final List<JSONObject> findJsonObjectList(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        ArrayList arrayList = new ArrayList();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(itKeys.next());
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(jSONObjectOptJSONObject);
                }
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public static final Map<String, String> merge(JSONObject... jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        List listListOf = CollectionsKt__CollectionsKt.listOf(Arrays.copyOf(jsonObject, jsonObject.length));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            linkedHashMap.putAll(toMap((JSONObject) it.next()));
        }
        return linkedHashMap;
    }

    public static final <T> JSONArray toJsonArray(List<? extends T> list) {
        if (list == null) {
            return new JSONArray();
        }
        JSONArray jSONArray = new JSONArray();
        try {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                jSONArray.put(list.get(i));
            }
            return jSONArray;
        } catch (Exception unused) {
            return new JSONArray();
        }
    }

    public static final Map<String, String> toMap(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                linkedHashMap.put(next, jSONObject.optString(next));
            }
        } catch (Exception unused) {
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.android.ttcjpaysdk.base.ktextension.CJJsonValidResult validJsonResult(java.lang.String r5) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L18
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L18
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L15
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L15
            goto L21
        L15:
            r0 = move-exception
            r1 = r4
            goto L19
        L18:
            r0 = move-exception
        L19:
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
            r4 = r1
        L21:
            java.lang.Throwable r3 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r3 == 0) goto L33
            com.android.ttcjpaysdk.base.ktextension.CJJsonValidResult r2 = new com.android.ttcjpaysdk.base.ktextension.CJJsonValidResult
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            r0 = 0
            r2.<init>(r0, r1, r3)
            return r2
        L33:
            com.android.ttcjpaysdk.base.ktextension.CJJsonValidResult r2 = new com.android.ttcjpaysdk.base.ktextension.CJJsonValidResult
            r1 = 0
            r0 = 1
            r2.<init>(r0, r4, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt.validJsonResult(java.lang.String):com.android.ttcjpaysdk.base.ktextension.CJJsonValidResult");
    }

    public static final boolean ifFalse(boolean z, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (!z) {
            block.invoke();
        }
        return z;
    }

    public static final String ifNullOrEmpty(String str, String fallbackString) {
        Intrinsics.checkNotNullParameter(fallbackString, "fallbackString");
        if (str == null || str.length() == 0) {
            return fallbackString;
        }
        return str;
    }

    public static final boolean ifTrue(boolean z, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (z) {
            block.invoke();
        }
        return z;
    }

    public static final String or(String str, String defaultStr) {
        Intrinsics.checkNotNullParameter(defaultStr, "defaultStr");
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return defaultStr;
        }
        return str;
    }

    public static final String ifNullOrBlank(String str, Function0<String> fallback) {
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return fallback.invoke();
        }
        return str;
    }

    public static final void forEach(JSONArray jSONArray, Function1<? super String, Unit> action) {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        try {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArray.optString(i);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                action.invoke(strOptString);
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static final void safePutAll(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (jSONObject2 != null) {
            try {
                Iterator<String> itKeys = jSONObject2.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObject2.opt(next));
                }
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static final <R> CJBoolResult<R> tf(R r, Function1<? super R, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        return new CJBoolResult<>(r, predicate.invoke(r).booleanValue());
    }

    public static final <T1, T2> void ifNotNull(T1 t1, T2 t2, Function2<? super T1, ? super T2, Unit> bothNotNull) {
        Intrinsics.checkNotNullParameter(bothNotNull, "bothNotNull");
        if (t1 != null && t2 != null) {
            bothNotNull.invoke(t1, t2);
        }
    }

    public static final void safePut(JSONObject jSONObject, String str, Object obj) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (str != null) {
            try {
                jSONObject.put(str, obj);
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static final <R> R tf(boolean z, Function0<? extends R> trueBlock, Function0<? extends R> falseBlock) {
        Intrinsics.checkNotNullParameter(trueBlock, "trueBlock");
        Intrinsics.checkNotNullParameter(falseBlock, "falseBlock");
        if (z) {
            return trueBlock.invoke();
        }
        return falseBlock.invoke();
    }

    public static final String safeOptNonEmptyString(JSONObject jSONObject, String key, String defaultValue) {
        String strOptString;
        boolean z;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        try {
            strOptString = jSONObject.optString(key);
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() <= 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                strOptString = null;
            }
        } catch (Exception unused) {
        }
        if (strOptString != null) {
            return strOptString;
        }
        return defaultValue;
    }
}
