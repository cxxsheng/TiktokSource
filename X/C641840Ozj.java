package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Ozj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C641840Ozj {
    public final C641810Ozg LIZ;
    public final C641880Ozn LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RTCPositionInfo{position =");
        sb.append(this.LIZ.toString());
        sb.append(", orientation=");
        sb.append(this.LIZIZ.toString());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C641840Ozj(C641810Ozg c641810Ozg, C641880Ozn c641880Ozn) {
        this.LIZ = c641810Ozg;
        this.LIZIZ = c641880Ozn;
    }
}
