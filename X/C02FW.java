package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.02FW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02FW {
    public final Map<String, C02LK> LIZ;

    public C02FW() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Map<java.lang.String, X.02LK>] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
    public C02FW(JSONObject config) {
        ?? EmptyMap;
        Intrinsics.checkNotNullParameter(config, "config");
        JSONObject jSONObjectOptJSONObject = config.optJSONObject("pages");
        if (jSONObjectOptJSONObject != null) {
            EmptyMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "it.keys()");
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(key, "key");
                JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObjectOptJSONObject, key);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "it.getJSONObject(key)");
                EmptyMap.put(key, new C02LK(jSONObject));
            }
        } else {
            EmptyMap = MapsKt__MapsKt.emptyMap();
        }
        this.LIZ = EmptyMap;
    }

    public static boolean LIZ(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == JSONObject.NULL && obj2 == null) {
            return true;
        }
        if (obj instanceof String) {
            if (obj2 != null && TextUtils.equals((CharSequence) obj, obj2.toString())) {
                return true;
            }
            return false;
        }
        Double doubleOrNull = null;
        obj = null;
        Object obj3 = null;
        intOrNull = null;
        Object intOrNull = null;
        doubleOrNull = null;
        if (obj instanceof Boolean) {
            if (obj2 == null) {
                return false;
            }
            if (obj2 instanceof Boolean) {
                obj3 = obj2;
            } else if (obj2 instanceof String) {
                String str = (String) obj2;
                if (StringsKt__StringsJVMKt.equals("true", str, true)) {
                    obj3 = Boolean.TRUE;
                } else if (StringsKt__StringsJVMKt.equals("false", str, true)) {
                    obj3 = Boolean.FALSE;
                }
            }
            return Intrinsics.areEqual(obj, obj3);
        }
        if (obj instanceof Integer) {
            if (obj2 == null) {
                return false;
            }
            if (obj2 instanceof Integer) {
                intOrNull = obj2;
            } else if (obj2 instanceof Number) {
                intOrNull = Integer.valueOf(((Number) obj2).intValue());
            } else if (obj2 instanceof String) {
                try {
                    intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) obj2);
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.lat.pre3.in.PrefetchConfig", "tint3", "java/lang/NumberFormatException", ProfileManager.VERSION);
                }
            }
            return Intrinsics.areEqual(obj, intOrNull);
        }
        if (!(obj instanceof Double) || obj2 == null) {
            return false;
        }
        Double d = (Double) obj;
        if (obj2 instanceof Double) {
            doubleOrNull = (Double) obj2;
        } else if (obj2 instanceof Number) {
            doubleOrNull = Double.valueOf(((Number) obj2).doubleValue());
        } else if (obj2 instanceof String) {
            try {
                doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull((String) obj2);
            } catch (NumberFormatException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.lat.pre3.in.PrefetchConfig", "toDouble", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
        }
        return Intrinsics.areEqual(d, doubleOrNull);
    }
}
