package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ITA, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0ITA {
    public final String LIZ;
    public final boolean LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MixedAudioInfo: ");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C0ITA(String id, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
        this.LIZIZ = z;
    }
}
