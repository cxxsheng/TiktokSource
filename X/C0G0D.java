package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0G0D, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G0D {
    public static final String LIZJ(String str) {
        return str == null ? "" : str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> List<T> LIZ(List<? extends T> list) {
        if (list == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    public static final <T> List<T> LIZIZ(List<T> list) {
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public static final boolean LIZLLL(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static final double LJ(Double d) {
        if (d == null) {
            return 0.0d;
        }
        return d.doubleValue();
    }

    public static final float LJFF(Float f) {
        if (f == null) {
            return 0.0f;
        }
        return f.floatValue();
    }

    public static final int LJI(Integer num) {
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static final long LJII(Long l) {
        if (l == null) {
            return 0L;
        }
        return l.longValue();
    }
}
