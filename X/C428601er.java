package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01er, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C428601er {
    public static final Keva LIZ = Keva.getRepo("im_message_store");

    public static String LIZIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            sb.append(String.valueOf(obj));
            if (i < list.size() - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            i = i2;
        }
        return sb.toString();
    }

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

    public static void LIZLLL(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof Boolean) {
            LIZ.storeBoolean(LIZ(key, true), ((Boolean) value).booleanValue());
            return;
        }
        if (value instanceof String) {
            LIZ.storeString(LIZ(key, true), (String) value);
            return;
        }
        if (value instanceof Integer) {
            LIZ.storeInt(LIZ(key, true), ((Number) value).intValue());
            return;
        }
        if (value instanceof Long) {
            LIZ.storeLong(LIZ(key, true), ((Number) value).longValue());
        } else if (value instanceof Float) {
            LIZ.storeFloat(LIZ(key, true), ((Number) value).floatValue());
        } else {
            if (!(value instanceof Double)) {
                return;
            }
            LIZ.storeDouble(LIZ(key, true), ((Number) value).doubleValue());
        }
    }

    public static Object LIZJ(String key, Object defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (defaultValue instanceof Boolean) {
            return Boolean.valueOf(LIZ.getBoolean(LIZ(key, true), ((Boolean) defaultValue).booleanValue()));
        }
        if (defaultValue instanceof String) {
            return LIZ.getString(LIZ(key, true), (String) defaultValue);
        }
        if (defaultValue instanceof Integer) {
            return Integer.valueOf(LIZ.getInt(LIZ(key, true), ((Number) defaultValue).intValue()));
        }
        if (defaultValue instanceof Long) {
            return Long.valueOf(LIZ.getLong(LIZ(key, true), ((Number) defaultValue).longValue()));
        }
        if (defaultValue instanceof Float) {
            return Float.valueOf(LIZ.getFloat(LIZ(key, true), ((Number) defaultValue).floatValue()));
        }
        if (defaultValue instanceof Double) {
            return Double.valueOf(LIZ.getDouble(LIZ(key, true), ((Number) defaultValue).doubleValue()));
        }
        return null;
    }
}
