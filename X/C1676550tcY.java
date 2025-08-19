package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tcY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1676550tcY implements InterfaceC534800KrT {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1676550tcY)) {
            return false;
        }
        C1676550tcY c1676550tcY = (C1676550tcY) obj;
        return Intrinsics.areEqual(this.LIZ, c1676550tcY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1676550tcY.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedDirectPlayInnerUpdateEvent(openSchema=");
        sb.append(this.LIZ);
        sb.append(", awemeId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1676550tcY(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
