package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pjY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1527130pjY {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final byte[] LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeckoInfo(channel=");
        sb.append(this.LIZ);
        sb.append(", bundle=");
        sb.append(this.LIZIZ);
        sb.append(", version=");
        sb.append(this.LIZJ);
        sb.append(", byteArray=");
        sb.append(Arrays.toString(this.LIZLLL));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1527130pjY)) {
            return false;
        }
        C1527130pjY c1527130pjY = (C1527130pjY) obj;
        if (!Intrinsics.areEqual(this.LIZ, c1527130pjY.LIZ) || !Intrinsics.areEqual(this.LIZIZ, c1527130pjY.LIZIZ) || this.LIZJ != c1527130pjY.LIZJ) {
            return false;
        }
        return true;
    }

    public C1527130pjY(long j, String channel, String bundle, byte[] byteArray) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(byteArray, "byteArray");
        this.LIZ = channel;
        this.LIZIZ = bundle;
        this.LIZJ = j;
        this.LIZLLL = byteArray;
    }
}
