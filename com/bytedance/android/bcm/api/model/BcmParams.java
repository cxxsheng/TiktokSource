package com.bytedance.android.bcm.api.model;

import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.inner.JSON;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class BcmParams implements Serializable {
    public static final Companion Companion = new Companion();
    public final Map<String, Object> map = new LinkedHashMap();

    @JvmStatic
    public static final BcmParams fromJSON(String str) {
        return Companion.fromJSON(str);
    }

    @JvmStatic
    public static final BcmParams fromJSON(JSONObject jSONObject) {
        return Companion.fromJSON(jSONObject);
    }

    @JvmStatic
    public static final BcmParams fromMap(Map<String, ? extends Object> map) {
        return Companion.fromMap(map);
    }

    @JvmStatic
    public static final BcmParams fromMapNew(Map<String, ? extends Object> map) {
        Companion.getClass();
        return Companion.LIZ(map);
    }

    public final boolean optBoolean(String str) {
        return optBoolean$default(this, str, false, 2, null);
    }

    public final double optDouble(String str) {
        return optDouble$default(this, str, 0.0d, 2, null);
    }

    public final int optInt(String str) {
        return optInt$default(this, str, 0, 2, null);
    }

    public final long optLong(String str) {
        return optLong$default(this, str, 0L, 2, null);
    }

    public final String optString(String str) {
        return optString$default(this, str, null, 2, null);
    }

    public final Map<String, Object> toMap() {
        return this.map;
    }

    public final JSONObject toJSONObject() {
        return BtmExtKt.toJSONObject(this.map);
    }

    public String toString() {
        return toJSON();
    }

    public final BcmParams copy() {
        BcmParams bcmParams = new BcmParams();
        bcmParams.map.putAll(this.map);
        return bcmParams;
    }

    public final String toJSON() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(toJSONObject());
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toJSONObject().toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final BcmParams merge(BcmParams bcmParams) {
        if (bcmParams != null) {
            merge(bcmParams.map);
        }
        return this;
    }

    public final Object opt(String str) {
        return this.map.get(str);
    }

    public final BcmParams remove(String str) {
        this.map.remove(str);
        return this;
    }

    /* loaded from: classes7.dex */
    public static final class Companion {
        @JvmStatic
        public final BcmParams fromJSON(JSONObject jSONObject) {
            BcmParams bcmParams = new BcmParams();
            bcmParams.merge(jSONObject);
            return bcmParams;
        }

        @JvmStatic
        public final BcmParams fromMap(Map<String, ? extends Object> map) {
            BcmParams bcmParams = new BcmParams();
            bcmParams.merge(map);
            return bcmParams;
        }

        @JvmStatic
        public final BcmParams fromJSON(String str) {
            BcmParams bcmParams = new BcmParams();
            bcmParams.merge(str);
            return bcmParams;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        public static BcmParams LIZ(Map map) {
            BcmParams bcmParams = new BcmParams();
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    Object value = entry.getValue();
                    if (value != null) {
                        bcmParams.map.put(entry.getKey(), value);
                    }
                }
            }
            return bcmParams;
        }
    }

    public final BcmParams merge(Pair<String, ? extends Object>... pairArr) {
        for (Pair<String, ? extends Object> pair : pairArr) {
            put(pair.getFirst(), pair.getSecond());
        }
        return this;
    }

    public final BcmParams reset(BcmParams bcmParams) {
        this.map.clear();
        if (bcmParams != null) {
            this.map.putAll(bcmParams.toMap());
        }
        return this;
    }

    public final BcmParams merge(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (jSONObject.length() > 0) {
                    Iterator<String> itKeys = jSONObject.keys();
                    Intrinsics.checkExpressionValueIsNotNull(itKeys, "trackParamsJSON.keys()");
                    while (itKeys.hasNext()) {
                        String key = itKeys.next();
                        Intrinsics.checkExpressionValueIsNotNull(key, "key");
                        put(key, jSONObject.get(key));
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.bc.api.mo.BcmParams", "mer", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return this;
    }

    public final BcmParams merge(Map<String, ? extends Object> map) {
        if (map == null) {
            return this;
        }
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
        return this;
    }

    public final BcmParams merge(String str) {
        if (str != null && str.length() > 0) {
            try {
                merge(new JSONObject(str));
                return this;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.bc.api.mo.BcmParams", "mer", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return this;
    }

    public final BcmParams put(Pair<String, ? extends Object>... pairArr) {
        for (Pair<String, ? extends Object> pair : pairArr) {
            put(pair.getFirst(), pair.getSecond());
        }
        return this;
    }

    public final BcmParams put(String str, String str2) {
        if (str2 != null) {
            this.map.put(str, str2);
        }
        return this;
    }

    public final String optString(String str, String str2) {
        String string = JSON.INSTANCE.toString(this.map.get(str));
        if (string != null) {
            return string;
        }
        return str2;
    }

    public final BcmParams put(String str, long j) {
        this.map.put(str, Long.valueOf(j));
        return this;
    }

    public final BcmParams putIfNull(String str, Object obj) {
        if (this.map.get(str) == null) {
            put(str, obj);
        }
        return this;
    }

    public final BcmParams putOrRemove(String str, Object obj) {
        if (obj == null) {
            remove(str);
            return this;
        }
        put(str, obj);
        return this;
    }

    public final BcmParams put(String str, double d) {
        this.map.put(str, Double.valueOf(d));
        return this;
    }

    public final boolean optBoolean(String str, boolean z) {
        Boolean bool;
        JSON json = JSON.INSTANCE;
        Object obj = this.map.get(str);
        json.getClass();
        if (obj instanceof Boolean) {
            bool = (Boolean) obj;
        } else {
            if (!(obj instanceof String)) {
                return z;
            }
            String str2 = (String) obj;
            if (StringsKt__StringsJVMKt.equals("true", str2, true)) {
                bool = Boolean.TRUE;
            } else {
                if (!StringsKt__StringsJVMKt.equals("false", str2, true)) {
                    return z;
                }
                bool = Boolean.FALSE;
            }
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return z;
    }

    public final double optDouble(String str, double d) throws NumberFormatException {
        Double dValueOf;
        JSON json = JSON.INSTANCE;
        Object obj = this.map.get(str);
        json.getClass();
        if (obj instanceof Double) {
            dValueOf = (Double) obj;
        } else if (obj instanceof Number) {
            dValueOf = Double.valueOf(((Number) obj).doubleValue());
        } else {
            if (!(obj instanceof String)) {
                return d;
            }
            try {
                dValueOf = Double.valueOf((String) obj);
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.bc.api.inn1.JSON", "toDouble", "java/lang/NumberFormatException", ProfileManager.VERSION);
                return d;
            }
        }
        if (dValueOf != null) {
            return dValueOf.doubleValue();
        }
        return d;
    }

    public final int optInt(String str, int i) {
        Integer numValueOf;
        JSON json = JSON.INSTANCE;
        Object obj = this.map.get(str);
        json.getClass();
        if (obj instanceof Integer) {
            numValueOf = (Integer) obj;
        } else if (obj instanceof Number) {
            numValueOf = Integer.valueOf(((Number) obj).intValue());
        } else {
            if (!(obj instanceof String)) {
                return i;
            }
            try {
                numValueOf = 0;
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.bc.api.inn1.JSON", "tint20", "java/lang/NumberFormatException", ProfileManager.VERSION);
                return i;
            }
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return i;
    }

    public final long optLong(String str, long j) {
        Long lValueOf;
        JSON json = JSON.INSTANCE;
        Object obj = this.map.get(str);
        json.getClass();
        if (obj instanceof Long) {
            lValueOf = (Long) obj;
        } else if (obj instanceof Number) {
            lValueOf = Long.valueOf(((Number) obj).longValue());
        } else {
            if (!(obj instanceof String)) {
                return j;
            }
            try {
                lValueOf = 0L;
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.bc.api.inn1.JSON", "tlon", "java/lang/NumberFormatException", ProfileManager.VERSION);
                return j;
            }
        }
        if (lValueOf != null) {
            return lValueOf.longValue();
        }
        return j;
    }

    public final BcmParams put(String str, int i) {
        this.map.put(str, Integer.valueOf(i));
        return this;
    }

    public final BcmParams put(String str, float f) {
        this.map.put(str, Float.valueOf(f));
        return this;
    }

    @Deprecated(message = "only basic types are supported")
    public final BcmParams put(String str, Object obj) {
        if (obj != null) {
            if (!(obj instanceof String) && !(obj instanceof Number) && !(obj instanceof Boolean)) {
                if (obj instanceof JSONObject) {
                    this.map.put(str, obj);
                } else {
                    if (obj instanceof JSONArray) {
                        this.map.put(str, obj);
                        return this;
                    }
                    Map<String, Object> map = this.map;
                    Object objWrap = JSONObject.wrap(obj);
                    Intrinsics.checkExpressionValueIsNotNull(objWrap, "if (Build.VERSION.SDK_IN…    else value.toString()");
                    map.put(str, objWrap);
                    return this;
                }
            } else {
                if (BtmSDK.INSTANCE.fixBcmValueNotConvert()) {
                    this.map.put(str, obj);
                    return this;
                }
                this.map.put(str, obj.toString());
                return this;
            }
        }
        return this;
    }

    public static /* synthetic */ BcmParams reset$default(BcmParams bcmParams, BcmParams bcmParams2, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                bcmParams2 = null;
            }
            bcmParams.reset(bcmParams2);
            return bcmParams;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reset");
    }

    public static /* synthetic */ boolean optBoolean$default(BcmParams bcmParams, String str, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            return bcmParams.optBoolean(str, z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: optBoolean");
    }

    public static /* synthetic */ double optDouble$default(BcmParams bcmParams, String str, double d, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                d = Double.NaN;
            }
            return bcmParams.optDouble(str, d);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: optDouble");
    }

    public static /* synthetic */ int optInt$default(BcmParams bcmParams, String str, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = 0;
            }
            return bcmParams.optInt(str, i);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: optInt");
    }

    public static /* synthetic */ long optLong$default(BcmParams bcmParams, String str, long j, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                j = 0;
            }
            return bcmParams.optLong(str, j);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: optLong");
    }

    public static /* synthetic */ String optString$default(BcmParams bcmParams, String str, String str2, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                str2 = null;
            }
            return bcmParams.optString(str, str2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: optString");
    }
}
