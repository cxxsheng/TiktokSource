package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1F4T, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1F4T<Target, Type> implements C1F4S<Target, Type> {
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("The field ");
        sb.append(getName());
        sb.append(" (default value is ");
        sb.append(getDefaultValue());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
