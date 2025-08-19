package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PMw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C647950PMw {
    public final ByteBuffer LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C647950PMw)) {
            return false;
        }
        C647950PMw c647950PMw = (C647950PMw) obj;
        return Intrinsics.areEqual(this.LIZ, c647950PMw.LIZ) && this.LIZIZ == c647950PMw.LIZIZ && this.LIZJ == c647950PMw.LIZJ && this.LIZLLL == c647950PMw.LIZLLL && this.LJ == c647950PMw.LJ;
    }

    public final int hashCode() {
        ByteBuffer byteBuffer = this.LIZ;
        int iHashCode = (((((((byteBuffer == null ? 0 : byteBuffer.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        long j = this.LJ;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFrame(buffer=");
        sb.append(this.LIZ);
        sb.append(", dataSize=");
        sb.append(this.LIZIZ);
        sb.append(", sampleRate=");
        sb.append(this.LIZJ);
        sb.append(", channelCount=");
        sb.append(this.LIZLLL);
        sb.append(", timestampUs=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C647950PMw(int i, int i2, int i3, long j, ByteBuffer byteBuffer) {
        this.LIZ = byteBuffer;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = j;
    }
}
