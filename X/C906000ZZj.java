package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZZj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C906000ZZj {
    public final boolean LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioStereoParams(enable=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(", params='");
        sb.append(this.LIZJ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public C906000ZZj(boolean z, int i, String params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = params;
    }
}
