package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vo5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1760580vo5 {
    public final Object LIZ;

    public final String LIZIZ() {
        Object obj = this.LIZ;
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final int hashCode() {
        Object obj = this.LIZ;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final boolean LIZJ() {
        Object obj = this.LIZ;
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof String) && !(obj instanceof Number) && !(obj instanceof Boolean)) {
            return false;
        }
        return true;
    }

    public final String toString() {
        String simpleName;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{value:");
        sb.append(this.LIZ);
        sb.append(", type:");
        Object obj = this.LIZ;
        if (obj != null) {
            simpleName = obj.getClass().getSimpleName();
        } else {
            simpleName = null;
        }
        sb.append(simpleName);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1760580vo5(Object obj) {
        this.LIZ = obj;
    }

    public final int LIZ(int i) {
        Object obj = this.LIZ;
        if (obj != null) {
            if (obj instanceof Number) {
                return ((Number) obj).intValue();
            }
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue() ? 1 : 0;
            }
            if (obj instanceof String) {
                String str = (String) obj;
                if (C1760160vnP.LIZ(str)) {
                    try {
                        i = (int) Double.parseDouble(str);
                        return i;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.por.api.ParseUtils", "parse2Int", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
        return i;
    }

    public final boolean equals(Object obj) {
        C1760580vo5 c1760580vo5;
        Object obj2;
        if (obj instanceof C1760580vo5) {
            c1760580vo5 = (C1760580vo5) obj;
        } else {
            c1760580vo5 = new C1760580vo5(obj);
        }
        Object obj3 = c1760580vo5.LIZ;
        if (obj3 != null && (obj2 = this.LIZ) != null) {
            if (Intrinsics.areEqual(obj2, obj3)) {
                return true;
            }
            if (LIZJ() && c1760580vo5.LIZJ() && Intrinsics.areEqual(LIZIZ(), c1760580vo5.LIZIZ())) {
                return true;
            }
        }
        return false;
    }
}
