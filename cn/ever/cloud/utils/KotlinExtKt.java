package cn.ever.cloud.utils;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes2.dex */
public final class KotlinExtKt {
    public static final String getOrDefault(String str) {
        return str == null ? "" : str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> List<T> getOrDefault(List<? extends T> list) {
        if (list == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    public static final double toDoubleOrDefault(Long l) {
        if (l != null) {
            return l.longValue();
        }
        return 0.0d;
    }

    public static final float toFloatOrDefault(Double d) {
        if (d != null) {
            return (float) d.doubleValue();
        }
        return 0.0f;
    }

    public static final int toIntOrDefault(Double d) {
        if (d != null) {
            return (int) d.doubleValue();
        }
        return 0;
    }

    public static final float getOrDefault(Float f) {
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public static final int toIntOrDefault(Long l) {
        if (l != null) {
            return (int) l.longValue();
        }
        return 0;
    }

    public static final int getOrDefault(Integer num) {
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final boolean getOrDefault(Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final long getOrDefault(Long l) {
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public static final double getOrDefault(Double d) {
        if (d != null) {
            return d.doubleValue();
        }
        return 0.0d;
    }
}
