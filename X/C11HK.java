package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.11HK, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11HK {
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxMonitorConfig{enableMonitor=");
        sb.append(true);
        sb.append(", enableBlank=");
        sb.append(true);
        sb.append(", enableFetch=");
        sb.append(true);
        sb.append(", enableJSB=");
        sb.append(true);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
