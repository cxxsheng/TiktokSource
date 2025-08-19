package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0I4w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464910I4w {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public C464910I4w() {
        this.LIZ = 100;
        this.LIZIZ = 100;
        this.LIZJ = 100;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EventConfig{workerSampleRate=");
        sb.append(this.LIZ);
        sb.append(", settingsSampleRate=");
        sb.append(this.LIZIZ);
        sb.append(", pseudoCodeSampleRate=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C464910I4w(C464930I4y c464930I4y) {
        this.LIZ = 100;
        this.LIZIZ = 100;
        this.LIZJ = 100;
        this.LIZ = c464930I4y.LIZ;
        this.LIZIZ = c464930I4y.LIZIZ;
        this.LIZJ = c464930I4y.LIZJ;
    }
}
