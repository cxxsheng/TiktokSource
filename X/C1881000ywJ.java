package X;

import com.bytedance.android.digitalman.api.depend.SEIFromType;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ywJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1881000ywJ {
    public final SEIFromType LIZ;
    public final ByteBuffer LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1881000ywJ)) {
            return false;
        }
        C1881000ywJ c1881000ywJ = (C1881000ywJ) obj;
        return this.LIZ == c1881000ywJ.LIZ && Intrinsics.areEqual(this.LIZIZ, c1881000ywJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1881000ywJ.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        ByteBuffer byteBuffer = this.LIZIZ;
        int iHashCode2 = (iHashCode + (byteBuffer == null ? 0 : byteBuffer.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SEIData(from=");
        sb.append(this.LIZ);
        sb.append(", byteBuffer=");
        sb.append(this.LIZIZ);
        sb.append(", id=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1881000ywJ(SEIFromType from, ByteBuffer byteBuffer, String str) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = from;
        this.LIZIZ = byteBuffer;
        this.LIZJ = str;
    }
}
