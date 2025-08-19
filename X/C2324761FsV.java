package X;

import android.text.SpannableStringBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FsV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324761FsV {
    public final SpannableStringBuilder LIZ;
    public final C1920110zxO LIZIZ;

    public C2324761FsV() {
        this(null, null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2324761FsV)) {
            return false;
        }
        C2324761FsV c2324761FsV = (C2324761FsV) obj;
        return Intrinsics.areEqual(this.LIZ, c2324761FsV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2324761FsV.LIZIZ);
    }

    public final int hashCode() {
        SpannableStringBuilder spannableStringBuilder = this.LIZ;
        int iHashCode = (spannableStringBuilder == null ? 0 : spannableStringBuilder.hashCode()) * 31;
        C1920110zxO c1920110zxO = this.LIZIZ;
        return iHashCode + (c1920110zxO != null ? c1920110zxO.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UIWelcomeInfo(text=");
        sb.append((Object) this.LIZ);
        sb.append(", image=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2324761FsV(SpannableStringBuilder spannableStringBuilder, C1920110zxO c1920110zxO, int i) {
        spannableStringBuilder = (i & 1) != 0 ? null : spannableStringBuilder;
        c1920110zxO = (i & 2) != 0 ? null : c1920110zxO;
        this.LIZ = spannableStringBuilder;
        this.LIZIZ = c1920110zxO;
    }
}
