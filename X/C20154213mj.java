package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.13mj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20154213mj {
    public float LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public int LIZ = -1;
    public String LJ = "";

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoInfo{aid=");
        sb.append(this.LJ);
        sb.append(", videoType=");
        sb.append(this.LIZ);
        sb.append(", rate=");
        sb.append(this.LIZIZ);
        sb.append(", danmuVideo=");
        sb.append(this.LIZJ);
        sb.append(", commentShow=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
