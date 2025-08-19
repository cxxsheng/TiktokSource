package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02JU, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02JU {
    public final String LIZ;
    public final String LIZIZ;

    public C02JU() {
        this(null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02JU)) {
            return false;
        }
        C02JU c02ju = (C02JU) obj;
        return Intrinsics.areEqual(this.LIZ, c02ju.LIZ) && Intrinsics.areEqual(this.LIZIZ, c02ju.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfoStickerRequestEventData(panelName=");
        sb.append(this.LIZ);
        sb.append(", errMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C02JU(String str, int i) {
        this.LIZ = (i & 1) != 0 ? null : str;
        this.LIZIZ = null;
    }
}
