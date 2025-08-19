package com.bytedance.android.live.broadcast.perftools;

import X.C788550Upm;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Set;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class BroadcastKevaHelper {
    public static final Keva LIZ;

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

    static {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("live_broadcast_keva_sp", 0);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public static JSONObject LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String strLIZIZ = LIZIZ(key);
        if (strLIZIZ == null || TextUtils.isEmpty(strLIZIZ)) {
            return null;
        }
        try {
            return new JSONObject(strLIZIZ);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.per20.bro22", "gj", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public static String LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object all = null;
        switch (C788550Upm.LIZ[Type.STRING.ordinal()]) {
            case 1:
                all = LIZ.getString(key, null);
                break;
            case 6:
                all = LIZ.getStringSet(key, null);
                break;
            case 7:
                all = LIZ.getAll();
                break;
        }
        return (String) all;
    }

    public static void LIZLLL(String key, JSONObject value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(value);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        LIZJ(key, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    public static void LIZJ(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof String) {
            LIZ.storeString(key, (String) value);
            return;
        }
        if (value instanceof Integer) {
            LIZ.storeInt(key, ((Number) value).intValue());
            return;
        }
        if (value instanceof Boolean) {
            LIZ.storeBoolean(key, ((Boolean) value).booleanValue());
            return;
        }
        if (value instanceof Float) {
            LIZ.storeFloat(key, ((Number) value).floatValue());
            return;
        }
        if (value instanceof Long) {
            LIZ.storeLong(key, ((Number) value).longValue());
        } else if (value instanceof Set) {
            LIZ.storeStringSet(key, (Set) value);
        } else {
            LIZ.storeString(key, value.toString());
        }
    }
}
