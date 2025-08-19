package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hda, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366471Hda {
    public float LIZ;
    public float LIZIZ;

    public C2366471Hda() {
        this(1.0f, 1.0f);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("x");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C2366471Hda(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
