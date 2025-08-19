package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0rZV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1597780rZV {
    public long LIZ;
    public long LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComboStatistics(maxSequenceId=");
        sb.append(this.LIZ);
        sb.append(", curMaxCombo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
