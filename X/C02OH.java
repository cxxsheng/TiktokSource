package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Type;
import java.util.Objects;

/* renamed from: X.02OH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02OH implements Type {
    public final Class<?> a;

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Set<");
        sb.append(this.a.toString());
        sb.append(">");
        return StringBuilderCache.release(sb);
    }

    public C02OH(Class<?> cls) {
        this.a = cls;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C02OH.class == obj.getClass()) {
            return this.a.equals(((C02OH) obj).a);
        }
        return false;
    }
}
