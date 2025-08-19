package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0snK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1644790snK {
    public final String LIZ = "default";

    public String LIZ() {
        return this.LIZ;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginResponse ");
        sb.append(LIZ());
        return StringBuilderCache.release(sb);
    }
}
