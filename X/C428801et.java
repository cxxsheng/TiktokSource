package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01et, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C428801et {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("publish_widget_keva", 1);

    public static String LIZ(String str, boolean z) {
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('_');
            sb.append(AccountProxyService.userService().getCurUserId());
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public static void LIZJ(Object value, String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof Boolean) {
            LIZ.storeBoolean(LIZ(key, z), ((Boolean) value).booleanValue());
            return;
        }
        if (value instanceof String) {
            LIZ.storeString(LIZ(key, z), (String) value);
            return;
        }
        if (value instanceof Integer) {
            LIZ.storeInt(LIZ(key, z), ((Number) value).intValue());
            return;
        }
        if (value instanceof Long) {
            LIZ.storeLong(LIZ(key, z), ((Number) value).longValue());
        } else if (value instanceof Float) {
            LIZ.storeFloat(LIZ(key, z), ((Number) value).floatValue());
        } else {
            if (!(value instanceof Double)) {
                return;
            }
            LIZ.storeDouble(LIZ(key, z), ((Number) value).doubleValue());
        }
    }

    public static Object LIZIZ(Object defaultValue, String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (defaultValue instanceof Boolean) {
            return Boolean.valueOf(LIZ.getBoolean(LIZ(key, z), ((Boolean) defaultValue).booleanValue()));
        }
        if (defaultValue instanceof String) {
            return LIZ.getString(LIZ(key, z), (String) defaultValue);
        }
        if (defaultValue instanceof Integer) {
            return Integer.valueOf(LIZ.getInt(LIZ(key, z), ((Number) defaultValue).intValue()));
        }
        if (defaultValue instanceof Long) {
            return Long.valueOf(LIZ.getLong(LIZ(key, z), ((Number) defaultValue).longValue()));
        }
        if (defaultValue instanceof Float) {
            return Float.valueOf(LIZ.getFloat(LIZ(key, z), ((Number) defaultValue).floatValue()));
        }
        if (defaultValue instanceof Double) {
            return Double.valueOf(LIZ.getDouble(LIZ(key, z), ((Number) defaultValue).doubleValue()));
        }
        return null;
    }
}
