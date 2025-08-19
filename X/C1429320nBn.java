package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0nBn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1429320nBn {
    public static final C1428070n9m LIZ = new C1428070n9m();

    public static Type[] LIZLLL(Object obj) {
        Type genericSuperclass = obj.getClass().getGenericSuperclass();
        if (genericSuperclass != null) {
            Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
            Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "type as ParameterizedType).actualTypeArguments");
            return actualTypeArguments;
        }
        throw new IllegalStateException("Method is not parameterized?!");
    }

    public static void LIZ(String str) {
        if (StringsKt__StringsJVMKt.startsWith$default(str, "{", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(str, "}", false, 2, null)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Param is not allowed to be List or JSONArray, rawString:\n ");
        sb.append(str);
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(illegalArgumentException);
        throw illegalArgumentException;
    }

    public static JSONObject LIZJ(Object obj) throws JSONException {
        String string;
        String strRelease;
        if (obj == null) {
            string = "{}";
        } else {
            if (!(obj instanceof JSONObject) && !(obj instanceof JSONArray)) {
                string = LIZ.toRawData(obj);
                Intrinsics.checkNotNullExpressionValue(string, "{\n            converter.toRawData(value)\n        }");
            } else {
                string = obj.toString();
            }
            LIZ(string);
        }
        if (TextUtils.isEmpty(string)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            return jSONObject;
        }
        String strSubstring = string.substring(1, string.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"code\":1,\"__data\":");
        sb.append(string);
        String strRelease2 = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease2);
        if (strSubstring.length() == 0) {
            strRelease = "}";
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(',');
            sb3.append(strSubstring);
            sb3.append('}');
            strRelease = StringBuilderCache.release(sb3);
        }
        sb2.append(strRelease);
        return new JSONObject(StringBuilderCache.release(sb2));
    }

    public static Object LIZIZ(Type type, JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(type, "type");
        if (IConditionCallKt.enableAnnieConvertJsonOpt() && (Intrinsics.areEqual(type, JSONObject.class) || ((type instanceof Class) && JSONObject.class.isAssignableFrom((Class) type)))) {
            return params;
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "params.toString()");
        LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        if (Intrinsics.areEqual(type, JSONObject.class) || ((type instanceof Class) && JSONObject.class.isAssignableFrom((Class) type))) {
            return new JSONObject(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        return LIZ.fromRawData(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, type);
    }
}
