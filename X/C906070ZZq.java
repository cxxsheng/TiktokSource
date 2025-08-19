package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0ZZq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C906070ZZq {
    public boolean LIZ;
    public int LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VolumeGainParams(enable=");
        sb.append(this.LIZ);
        sb.append(", softGain=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
