package X;

import com.bytedance.sdk.xbridge.cn.auth.ILocalStorage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0pbV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522140pbV {
    public static volatile boolean LIZ;

    @JvmStatic
    public static final boolean LIZ(Object obj) {
        if (obj == null) {
            return true;
        }
        if (obj instanceof String) {
            return StringsKt__StringsKt.isBlank((CharSequence) obj);
        }
        if (!(obj instanceof JSONObject) || ((JSONObject) obj).length() == 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final JSONObject LIZIZ(Object config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (config instanceof JSONObject) {
            return (JSONObject) config;
        }
        if (config instanceof String) {
            return new JSONObject((String) config);
        }
        return new JSONObject();
    }

    @JvmStatic
    public static final Object LIZJ(ILocalStorage localStorage) {
        JSONObject object;
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        if (LIZ && (object = localStorage.readObject("com.bytedance.sdk.xbridge.cn.protocol.permission.permission_config_response")) != null) {
            return object;
        }
        return localStorage.read("com.bytedance.sdk.xbridge.cn.protocol.permission.permission_config_response");
    }
}
