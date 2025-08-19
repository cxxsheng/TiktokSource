package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zvo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919130zvo {
    public final Integer LIZ;
    public final boolean LIZIZ;

    public C1919130zvo() {
        this((Integer) null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919130zvo)) {
            return false;
        }
        C1919130zvo c1919130zvo = (C1919130zvo) obj;
        return Intrinsics.areEqual(this.LIZ, c1919130zvo.LIZ) && this.LIZIZ == c1919130zvo.LIZIZ;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        return ((num == null ? 0 : num.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComposerOptions(preCallbackOffset=");
        sb.append(this.LIZ);
        sb.append(", ignoreCache=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1919130zvo(Integer num, int i) {
        this((i & 1) != 0 ? null : num, false);
    }

    public C1919130zvo(Integer num, boolean z) {
        this.LIZ = num;
        this.LIZIZ = z;
    }
}
