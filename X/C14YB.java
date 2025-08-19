package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14YB, reason: invalid class name */
/* loaded from: classes37.dex */
public class C14YB {
    public String LIZ;
    public long LIZIZ;
    public long LIZJ;

    public C14YB() {
        this.LIZ = "";
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveInitCostInfo(start=");
        sb.append(this.LIZIZ);
        sb.append(", duration=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C14YB(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.init.LiveInitCostInfo");
        if (Intrinsics.areEqual(this.LIZ, ((C14YB) obj).LIZ)) {
            return true;
        }
        return false;
    }
}
