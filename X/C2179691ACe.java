package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ACe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2179691ACe {
    public final int LIZ;
    public final int LIZIZ;
    public final ByteBuffer LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public float LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dataBuffer:");
        sb.append(this.LIZJ);
        sb.append(" dataSize:");
        sb.append(this.LIZLLL);
        sb.append(" db:");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C2179691ACe(int i, int i2, ByteBuffer dataBuffer, int i3) {
        Intrinsics.checkNotNullParameter(dataBuffer, "dataBuffer");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = dataBuffer;
        this.LIZLLL = i3;
        this.LJ = 16;
        this.LJFF = 0.0f;
    }
}
