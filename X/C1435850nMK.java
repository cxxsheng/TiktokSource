package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nMK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1435850nMK {
    public final String LIZ;
    public Float LIZIZ;

    public final Float LIZ() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveComposerTagNode(tag='");
        sb.append(this.LIZ);
        sb.append("', value=");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C1435850nMK(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = tag;
    }
}
