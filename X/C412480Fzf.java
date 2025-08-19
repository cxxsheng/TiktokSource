package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fzf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412480Fzf {
    public final int LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412480Fzf)) {
            return false;
        }
        C412480Fzf c412480Fzf = (C412480Fzf) obj;
        return this.LIZ == c412480Fzf.LIZ && Intrinsics.areEqual(this.LIZIZ, c412480Fzf.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestDrawParams(preSendCount=");
        sb.append(this.LIZ);
        sb.append(", contextTrace=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C412480Fzf(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
