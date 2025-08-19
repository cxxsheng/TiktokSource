package com.bytedance.android.live.impl.utils;

import X.C928330a9k;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.IKevaOrSpHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class SharedPrefHelper extends IKevaOrSpHelper {
    public static final SharedPrefHelper LIZ = new SharedPrefHelper();
    public static final String LIZIZ = "liveai_feature_manager_sp";
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(370));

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

    public static SharedPreferences LIZLLL() {
        return (SharedPreferences) LIZJ.getValue();
    }

    @Override // com.bytedance.android.live.core.utils.IKevaOrSpHelper
    public final Map<String, ?> getAll() {
        return (Map) LIZJ("", Type.ALL, null);
    }

    @Override // com.bytedance.android.live.core.utils.IKevaOrSpHelper
    public final void clear() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorClear;
        SharedPreferences sharedPreferencesLIZLLL = LIZLLL();
        if (sharedPreferencesLIZLLL != null && (editorEdit = sharedPreferencesLIZLLL.edit()) != null && (editorClear = editorEdit.clear()) != null) {
            editorClear.apply();
        }
    }

    @Override // com.bytedance.android.live.core.utils.IKevaOrSpHelper
    public final boolean contains(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences sharedPreferencesLIZLLL = LIZLLL();
        if (sharedPreferencesLIZLLL != null) {
            return sharedPreferencesLIZLLL.contains(key);
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.utils.IKevaOrSpHelper
    public final void remove(String key) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorRemove;
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences sharedPreferencesLIZLLL = LIZLLL();
        if (sharedPreferencesLIZLLL != null && (editorEdit = sharedPreferencesLIZLLL.edit()) != null && (editorRemove = editorEdit.remove(key)) != null) {
            editorRemove.apply();
        }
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.im.ut.sha130", "gj", "org/json/JSONException", ProfileManager.VERSION);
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
        SharedPreferences.Editor editorEdit;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        SharedPreferences sharedPreferencesLIZLLL = LIZLLL();
        if (sharedPreferencesLIZLLL != null && (editorEdit = sharedPreferencesLIZLLL.edit()) != null) {
            if (value instanceof String) {
                editorEdit.putString(key, (String) value);
            } else if (value instanceof Integer) {
                editorEdit.putInt(key, ((Number) value).intValue());
            } else if (value instanceof Boolean) {
                editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
            } else if (value instanceof Float) {
                editorEdit.putFloat(key, ((Number) value).floatValue());
            } else if (value instanceof Long) {
                editorEdit.putLong(key, ((Number) value).longValue());
            } else if (value instanceof Set) {
                editorEdit.putStringSet(key, (Set) value);
            } else {
                editorEdit.putString(key, value.toString());
            }
            editorEdit.apply();
        }
    }

    public static Object LIZJ(String str, Type type, Object obj) {
        switch (C928330a9k.LIZ[type.ordinal()]) {
            case 1:
                SharedPreferences sharedPreferencesLIZLLL = LIZLLL();
                if (sharedPreferencesLIZLLL != null) {
                    return sharedPreferencesLIZLLL.getString(str, (String) obj);
                }
                return null;
            case 2:
                Integer num = (Integer) obj;
                if (num != null) {
                    int iIntValue = num.intValue();
                    LIZ.getClass();
                    SharedPreferences sharedPreferencesLIZLLL2 = LIZLLL();
                    if (sharedPreferencesLIZLLL2 != null) {
                        return Integer.valueOf(sharedPreferencesLIZLLL2.getInt(str, iIntValue));
                    }
                    return null;
                }
                return null;
            case 3:
                Boolean bool = (Boolean) obj;
                if (bool != null) {
                    boolean zBooleanValue = bool.booleanValue();
                    LIZ.getClass();
                    SharedPreferences sharedPreferencesLIZLLL3 = LIZLLL();
                    if (sharedPreferencesLIZLLL3 != null) {
                        return Boolean.valueOf(sharedPreferencesLIZLLL3.getBoolean(str, zBooleanValue));
                    }
                    return null;
                }
                return null;
            case 4:
                Float f = (Float) obj;
                if (f != null) {
                    float fFloatValue = f.floatValue();
                    LIZ.getClass();
                    SharedPreferences sharedPreferencesLIZLLL4 = LIZLLL();
                    if (sharedPreferencesLIZLLL4 != null) {
                        return Float.valueOf(sharedPreferencesLIZLLL4.getFloat(str, fFloatValue));
                    }
                    return null;
                }
                return null;
            case 5:
                Long l = (Long) obj;
                if (l != null) {
                    long jLongValue = l.longValue();
                    LIZ.getClass();
                    SharedPreferences sharedPreferencesLIZLLL5 = LIZLLL();
                    if (sharedPreferencesLIZLLL5 != null) {
                        return Long.valueOf(sharedPreferencesLIZLLL5.getLong(str, jLongValue));
                    }
                    return null;
                }
                return null;
            case 6:
                SharedPreferences sharedPreferencesLIZLLL6 = LIZLLL();
                if (sharedPreferencesLIZLLL6 != null) {
                    return sharedPreferencesLIZLLL6.getStringSet(str, (Set) obj);
                }
                return null;
            case 7:
                SharedPreferences sharedPreferencesLIZLLL7 = LIZLLL();
                if (sharedPreferencesLIZLLL7 != null) {
                    return sharedPreferencesLIZLLL7.getAll();
                }
                return null;
            default:
                return obj;
        }
    }
}
