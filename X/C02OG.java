package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Type;
import java.util.Objects;

/* renamed from: X.02OG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02OG implements Type {
    public final Class<?> a;

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("List<");
        sb.append(this.a.toString());
        sb.append(">");
        return StringBuilderCache.release(sb);
    }

    public C02OG(Class<?> cls) {
        this.a = cls;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C02OG.class == obj.getClass()) {
            return this.a.equals(((C02OG) obj).a);
        }
        return false;
    }
}
