package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Type;
import java.util.Objects;

/* renamed from: X.02ZU, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02ZU implements Type {
    public final Class<?> a;
    public final Class<?> b;

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Map<");
        sb.append(this.a.toString());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this.b.toString());
        sb.append(">");
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C02ZU.class != obj.getClass()) {
            return false;
        }
        C02ZU c02zu = (C02ZU) obj;
        if (this.a.equals(c02zu.a) && this.b.equals(c02zu.b)) {
            return true;
        }
        return false;
    }

    public C02ZU(Class<?> cls, Class<?> cls2) {
        this.a = cls;
        this.b = cls2;
    }
}
