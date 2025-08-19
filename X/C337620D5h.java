package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0D5h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337620D5h {
    public static String LJIIIZ(String str) {
        if (str == null) {
            return "";
        }
        return str;
    }

    public static final int LJIILIIL(Boolean bool) {
        return Intrinsics.areEqual(bool, Boolean.TRUE) ? 1 : 0;
    }

    public static final boolean LIZJ(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public static final float LJ(Float f) {
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public static final int LJI(Integer num) {
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final long LJII(Long l) {
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public static final boolean LJIIIIZZ(Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final String LJIJJ(Object obj) {
        if (obj == null) {
            return null;
        }
        return GsonUtil.toJson(obj);
    }

    public static final JSONArray LJIILL(List<String> list) {
        JSONArray jSONArray = new JSONArray();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
        }
        return jSONArray;
    }

    public static final JSONArray LJIILLIIL(String str) {
        try {
            if (LIZJ(str)) {
                return new JSONArray(str);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ext5.StringExtensionsKt", "toJSONArrayOrNull", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e, "json_format_error");
            return null;
        }
    }

    public static final JSONObject LJIJI(String str) {
        try {
            if (LIZJ(str)) {
                return new JSONObject(str);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ext5.StringExtensionsKt", "tjsonobornu", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e, "json_format_error");
            return null;
        }
    }

    public static final <K, V> Map<K, V> LIZIZ(Map<K, ? extends V> map) {
        Pair pair;
        Intrinsics.checkNotNullParameter(map, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<K, ? extends V> entry : map.entrySet()) {
            K key = entry.getKey();
            V value = entry.getValue();
            if (value != null && (pair = TuplesKt.to(key, value)) != null) {
                arrayList.add(pair);
            }
        }
        return MapsKt__MapsKt.toMap(arrayList);
    }

    public static final JSONObject LJIIZILJ(String str) {
        try {
            if (LIZJ(str)) {
                return new JSONObject(str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ext5.StringExtensionsKt", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e, "json_format_error");
        }
        return new JSONObject();
    }

    public static JSONObject LJIJ(Object obj) {
        if (obj != null) {
            try {
                JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(obj);
                Intrinsics.checkNotNull(jSONObjectAnyToJSONObject);
                return jSONObjectAnyToJSONObject;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ext5.StringExtensionsKt", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e, "json_format_error");
            }
        }
        return new JSONObject();
    }

    public static final Map<String, Object> LJIL(String str) {
        try {
            return (Map) GsonHelper.get().fromJson(str, new TypeToken<Map<String, Object>>() { // from class: X.01lB
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ext5.StringExtensionsKt", "tmafjstr", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final HashMap<String, String> LJJ(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        HashMap<String, String> map = new HashMap<>();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObject.get(next).toString());
        }
        return map;
    }

    public static final float LIZLLL(float f, Float f2) {
        if (f2 != null) {
            return f2.floatValue();
        }
        return f;
    }

    public static final int LJFF(int i, Integer num) {
        if (num != null) {
            return num.intValue();
        }
        return i;
    }

    public static final String LJIIJ(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "default");
        if (LIZJ(str) && str != null) {
            return str;
        }
        return str2;
    }

    public static final float LJIIL(float f, String str) {
        Float floatOrNull;
        if (str != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str)) != null) {
            return floatOrNull.floatValue();
        }
        return f;
    }

    public static final int LJIILJJIL(String str, int i) {
        Integer intOrNull;
        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            return intOrNull.intValue();
        }
        return i;
    }

    public static final long LJIJJLI(long j, String str) {
        Long longOrNull;
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            return longOrNull.longValue();
        }
        return j;
    }

    public static final String LIZ(String str, Function1<? super JSONObject, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(str);
        if (jSONObjectOrNull != null) {
            block.invoke(jSONObjectOrNull);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOrNull);
        }
        return null;
    }

    public static final boolean LJIIJJI(String str, boolean z) {
        if (str == null) {
            return z;
        }
        if (!Intrinsics.areEqual(str, ProfileManager.VERSION) && !Intrinsics.areEqual(str, "true")) {
            return false;
        }
        return true;
    }
}
