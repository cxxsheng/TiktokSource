package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Bag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2211791Bag {
    public volatile long LIZ;
    public volatile float LIZIZ;
    public volatile long LIZJ;
    public volatile long LIZLLL;
    public volatile boolean LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlaybackState{lastPositionUpdateTime=");
        sb.append(this.LIZ);
        sb.append(", playbackSpeed=");
        sb.append(this.LIZIZ);
        sb.append(", lastPosition=");
        sb.append(this.LIZJ);
        sb.append(", duration=");
        sb.append(this.LIZLLL);
        sb.append(", isPlaying=");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
