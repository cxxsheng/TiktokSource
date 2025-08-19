package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.12mj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19899412mj implements InterfaceC19899312mi {
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownProgressEvent{key='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", totalBytes=");
        sb.append(this.LIZIZ);
        sb.append(", downloadedBytes=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C19899412mj(String str, long j, long j2) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
