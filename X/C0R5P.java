package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0R5P, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R5P {
    public final String LIZ;
    public C0R5J LIZIZ;
    public boolean LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GoNextUiEvent{reason='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C0R5P(String str) {
        this.LIZ = str;
    }
}
