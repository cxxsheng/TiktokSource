package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05js, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1478905js {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1478905js)) {
            return false;
        }
        C1478905js c1478905js = (C1478905js) obj;
        return Intrinsics.areEqual(this.LIZ, c1478905js.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1478905js.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendIconUIData(sendIconDefault=");
        sb.append(this.LIZ);
        sb.append(", sendIconEnable=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1478905js() {
        this(null, null);
    }

    public C1478905js(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
