package com.bytedance.android.live.impl.utils;

import X.C918480Ztr;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.IKevaOrSpHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.Set;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class KevaHelper extends IKevaOrSpHelper {
    public static final KevaHelper LIZ = new KevaHelper();
    public static final Keva LIZIZ;

    @Override // com.bytedance.android.live.core.utils.IKevaOrSpHelper
    public final void clear() {
        LIZIZ.clear();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type ALL;
        public static final Type BOOLEAN;
        public static final Type FLOAT;
        public static final Type INTEGER;
        public static final Type LONG;
        public static final Type STRING;
        public static final Type STRING_SET;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("STRING", 0);
            STRING = type;
            Type type2 = new Type("INTEGER", 1);
            INTEGER = type2;
            Type type3 = new Type("BOOLEAN", 2);
            BOOLEAN = type3;
            Type type4 = new Type("FLOAT", 3);
            FLOAT = type4;
            Type type5 = new Type("LONG", 4);
            LONG = type5;
            Type type6 = new Type("STRING_SET", 5);
            STRING_SET = type6;
            Type type7 = new Type("ALL", 6);
            ALL = type7;
            Type[] typeArr = {type, type2, type3, type4, type5, type6, type7};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    @Override // com.bytedance.android.live.core.utils.IKevaOrSpHelper
    public final Map<String, ?> getAll() {
        return (Map) LIZJ("", Type.ALL, null);
    }

    static {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("live_feature_manager", 0);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        LIZIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    @Override // com.bytedance.android.live.core.utils.IKevaOrSpHelper
    public final boolean contains(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZIZ.contains(key);
    }

    @Override // com.bytedance.android.live.core.utils.IKevaOrSpHelper
    public final void remove(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZIZ.erase(key);
    }

    @Override // com.bytedance.android.live.core.utils.IKevaOrSpHelper
    public final JSONObject LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String string = getString(key, null);
        if (string == null || TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            return new JSONObject(string);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.im.ut.kev17", "gj", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.android.live.core.utils.IKevaOrSpHelper
    public final String getString(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (String) LIZJ(key, Type.STRING, str);
    }

    @Override // com.bytedance.android.live.core.utils.IKevaOrSpHelper
    public final Set<String> getStringSet(String key, Set<String> set) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (Set) LIZJ(key, Type.STRING_SET, set);
    }

    @Override // com.bytedance.android.live.core.utils.IKevaOrSpHelper
    public final void LIZIZ(String key, JSONObject value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(value);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        put(key, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    @Override // com.bytedance.android.live.core.utils.IKevaOrSpHelper
    public final boolean getBoolean(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object objLIZJ = LIZJ(key, Type.BOOLEAN, Boolean.valueOf(z));
        Intrinsics.checkNotNull(objLIZJ);
        return ((Boolean) objLIZJ).booleanValue();
    }

    @Override // com.bytedance.android.live.core.utils.IKevaOrSpHelper
    public final float getFloat(String key, float f) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object objLIZJ = LIZJ(key, Type.FLOAT, Float.valueOf(f));
        Intrinsics.checkNotNull(objLIZJ);
        return ((Number) objLIZJ).floatValue();
    }

    @Override // com.bytedance.android.live.core.utils.IKevaOrSpHelper
    public final int getInt(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object objLIZJ = LIZJ(key, Type.INTEGER, Integer.valueOf(i));
        Intrinsics.checkNotNull(objLIZJ);
        return ((Number) objLIZJ).intValue();
    }

    @Override // com.bytedance.android.live.core.utils.IKevaOrSpHelper
    public final long getLong(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object objLIZJ = LIZJ(key, Type.LONG, Long.valueOf(j));
        Intrinsics.checkNotNull(objLIZJ);
        return ((Number) objLIZJ).longValue();
    }

    @Override // com.bytedance.android.live.core.utils.IKevaOrSpHelper
    public final void put(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof String) {
            LIZIZ.storeString(key, (String) value);
            return;
        }
        if (value instanceof Integer) {
            LIZIZ.storeInt(key, ((Number) value).intValue());
            return;
        }
        if (value instanceof Boolean) {
            LIZIZ.storeBoolean(key, ((Boolean) value).booleanValue());
            return;
        }
        if (value instanceof Float) {
            LIZIZ.storeFloat(key, ((Number) value).floatValue());
            return;
        }
        if (value instanceof Long) {
            LIZIZ.storeLong(key, ((Number) value).longValue());
        } else if (value instanceof Set) {
            LIZIZ.storeStringSet(key, (Set) value);
        } else {
            LIZIZ.storeString(key, value.toString());
        }
    }

    public static Object LIZJ(String str, Type type, Object obj) {
        switch (C918480Ztr.LIZ[type.ordinal()]) {
            case 1:
                return LIZIZ.getString(str, (String) obj);
            case 2:
                Integer num = (Integer) obj;
                if (num != null) {
                    return Integer.valueOf(LIZIZ.getInt(str, num.intValue()));
                }
                return null;
            case 3:
                Boolean bool = (Boolean) obj;
                if (bool != null) {
                    return Boolean.valueOf(LIZIZ.getBoolean(str, bool.booleanValue()));
                }
                return null;
            case 4:
                Float f = (Float) obj;
                if (f != null) {
                    return Float.valueOf(LIZIZ.getFloat(str, f.floatValue()));
                }
                return null;
            case 5:
                Long l = (Long) obj;
                if (l != null) {
                    return Long.valueOf(LIZIZ.getLong(str, l.longValue()));
                }
                return null;
            case 6:
                return LIZIZ.getStringSet(str, (Set) obj);
            case 7:
                return LIZIZ.getAll();
            default:
                return obj;
        }
    }
}
