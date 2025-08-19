package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Gym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2354131Gym extends C2354161Gyp {
    public String LJFF;

    public C2354131Gym() {
        this(0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoProcessResult(isSuccess=");
        sb.append(this.LIZ);
        sb.append(", processStage=");
        sb.append(this.LIZIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZJ);
        sb.append(",errorMsg=");
        sb.append(this.LIZLLL);
        sb.append(" finalOutputPath=");
        sb.append(this.LJFF);
        sb.append(", saveToAlbumPath =");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2354131Gym(int i) {
        this.LJFF = null;
    }
}
