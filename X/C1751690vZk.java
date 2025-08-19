package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vZk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1751690vZk {
    public final int LIZ;
    public final ByteBuffer LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1751690vZk)) {
            return false;
        }
        C1751690vZk c1751690vZk = (C1751690vZk) obj;
        return this.LIZ == c1751690vZk.LIZ && Intrinsics.areEqual(this.LIZIZ, c1751690vZk.LIZIZ) && this.LIZJ == c1751690vZk.LIZJ && this.LIZLLL == c1751690vZk.LIZLLL && Intrinsics.areEqual(this.LJ, c1751690vZk.LJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        ByteBuffer byteBuffer = this.LIZIZ;
        return ((((((i + (byteBuffer == null ? 0 : byteBuffer.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StreamAudioData(index=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", sampleRate=");
        sb.append(this.LIZJ);
        sb.append(", channelCount=");
        sb.append(this.LIZLLL);
        sb.append(", streamId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1751690vZk() {
        this("", 0, 0, null, 0);
    }

    public C1751690vZk(String streamId, int i, int i2, ByteBuffer byteBuffer, int i3) {
        Intrinsics.checkNotNullParameter(streamId, "streamId");
        this.LIZ = i;
        this.LIZIZ = byteBuffer;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = streamId;
    }
}
