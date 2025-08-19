package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.12vp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19955812vp extends C0ISC {
    public static final C19955812vp LIZJ = new C19955812vp();
    public long LIZIZ;

    public final long LJIIIZ() {
        return this.LIZIZ;
    }

    @Override // X.C0ISC
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveEcom(featureMap=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
