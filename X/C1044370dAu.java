package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0dAu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044370dAu extends AbstractC1298010jm0 {
    public final Object LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Trigger(reason: ");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1044370dAu(Object obj) {
        this.LIZ = obj;
    }
}
