package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0ZZi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905990ZZi {
    public boolean LIZ;
    public int LIZIZ;
    public int LIZJ = 1;
    public float LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioChannelExpandParams(enableAudioExpand=");
        sb.append(this.LIZ);
        sb.append(", audioPosition=");
        sb.append(this.LIZIZ);
        sb.append(",  isLeftRmsBigger=");
        sb.append(this.LIZJ);
        sb.append(", mixRatio=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
