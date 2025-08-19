package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0CAF, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CAF {
    public String LIZ = "";

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livecoreSetting:");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }
}
