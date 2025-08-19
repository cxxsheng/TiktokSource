package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0daz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1060540daz implements InterfaceC374110Ees {
    public final String LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1060540daz)) {
            return false;
        }
        C1060540daz c1060540daz = (C1060540daz) obj;
        return Intrinsics.areEqual(this.LIZ, c1060540daz.LIZ) && this.LIZIZ == c1060540daz.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InputWordCountState(text=");
        sb.append(this.LIZ);
        sb.append(", visibility=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1060540daz(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
