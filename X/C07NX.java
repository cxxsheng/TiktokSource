package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.07NX, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07NX {
    public boolean LIZ = false;
    public boolean LIZIZ = false;
    public boolean LIZJ = false;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckCondition(styleSetup=");
        sb.append(this.LIZ);
        sb.append(", firstFrame=");
        sb.append(this.LIZIZ);
        sb.append(", widgetLoaded=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
