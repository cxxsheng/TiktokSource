package com.bytedance.android.ecom.arch.slice.action.utils;

import X.C0DZ4;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ExtensionsKt {
    public static final boolean asBoolean(Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE) || Intrinsics.areEqual(obj, "true") || Intrinsics.areEqual(obj, (Object) 1)) {
            return true;
        }
        return false;
    }

    public static final Map<String, String> getStringMap(Map<String, ? extends Object> map, String str) {
        Object obj = map.get(str);
        if (!(obj instanceof Map)) {
            obj = null;
        }
        return (Map) obj;
    }

    public static final int asInt(Object obj, int i) throws NumberFormatException {
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        if (!(obj instanceof String)) {
            return i;
        }
        try {
            i = Integer.parseInt((String) obj);
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.act1.ut.ExtensionsKt", "asint3", "java/lang/Exception", ProfileManager.VERSION);
            return i;
        }
    }

    public static final String getString(Map<String, ? extends Object> map, String str, String str2) {
        Object obj;
        String strLJIILL;
        if (map != null && (obj = map.get(str)) != null && (strLJIILL = C0DZ4.LJIILL(obj)) != null) {
            return strLJIILL;
        }
        return str2;
    }

    public static final boolean getBoolean(Map<String, ? extends Object> map, String str, boolean z) {
        if (map != null) {
            Object objValueOf = map.get(str);
            if (objValueOf == null) {
                objValueOf = Boolean.valueOf(z);
            }
            return asBoolean(objValueOf);
        }
        return z;
    }
}
