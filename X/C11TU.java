package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11TU, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11TU {
    public final C19603711g8 LIZ;
    public final C11TW LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11TU)) {
            return false;
        }
        C11TU c11tu = (C11TU) obj;
        return Intrinsics.areEqual(this.LIZ, c11tu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c11tu.LIZIZ);
    }

    public final int hashCode() {
        C19603711g8 c19603711g8 = this.LIZ;
        int iHashCode = (c19603711g8 == null ? 0 : c19603711g8.hashCode()) * 31;
        C11TW c11tw = this.LIZIZ;
        return iHashCode + (c11tw != null ? c11tw.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadAnimTipInfo(text=");
        sb.append(this.LIZ);
        sb.append(", icon=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C11TU() {
        this(null, null);
    }

    public C11TU(C19603711g8 c19603711g8, C11TW c11tw) {
        this.LIZ = c19603711g8;
        this.LIZIZ = c11tw;
    }
}
