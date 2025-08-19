package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X9b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C848200X9b implements InterfaceC848240X9f {
    public final String LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C848200X9b)) {
            return false;
        }
        C848200X9b c848200X9b = (C848200X9b) obj;
        return Intrinsics.areEqual(this.LIZ, c848200X9b.LIZ) && this.LIZIZ == c848200X9b.LIZIZ;
    }

    @Override // X.InterfaceC848240X9f
    public final String getEnterMethod() {
        return "reply";
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DanmakuReplyExtra(parentDanmakuId=");
        sb.append(this.LIZ);
        sb.append(", isAd=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C848200X9b(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
