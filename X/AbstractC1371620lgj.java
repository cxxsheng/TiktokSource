package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0lgj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1371620lgj {
    public final String LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayerType(type='");
        sb.append(this.LIZ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public AbstractC1371620lgj(String str) {
        this.LIZ = str;
    }
}
