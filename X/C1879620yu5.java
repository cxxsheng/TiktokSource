package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yu5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879620yu5 {
    public String LIZ;
    public C756160Ted LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public int LJ;
    public boolean LJFF;
    public boolean LJI;
    public volatile C703450Rbo LJII;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TarotVideoSegment(path=");
        sb.append(this.LIZ);
        sb.append(", width=");
        sb.append(this.LIZLLL);
        sb.append(", height=");
        sb.append(this.LJ);
        sb.append(", isImageType=");
        sb.append(this.LJFF);
        sb.append(", fastImport=");
        sb.append(this.LJI);
        sb.append("), isLivePhoto=");
        sb.append(this.LIZIZ.LJIJ);
        return StringBuilderCache.release(sb);
    }

    public C1879620yu5(String str, C756160Ted metaInfo) {
        boolean z;
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        this.LIZ = str;
        this.LIZIZ = metaInfo;
        this.LIZJ = metaInfo.LJFF;
        this.LIZLLL = metaInfo.LIZ;
        this.LJ = metaInfo.LIZIZ;
        this.LJFF = metaInfo.LJIIL;
        metaInfo.getClass();
        this.LIZIZ.getClass();
        this.LIZIZ.getClass();
        if (this.LIZIZ.LJIILL == 0) {
            z = true;
        } else {
            z = false;
        }
        this.LJI = z;
    }

    public final void LIZ(String path, C756160Ted metaInfo) {
        boolean z;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" update ");
        sb.append(path);
        sb.append(" , ");
        sb.append(metaInfo);
        C1879660yu9.LIZ("TarotVideoSegment", StringBuilderCache.release(sb));
        this.LIZ = path;
        this.LIZIZ = metaInfo;
        this.LIZJ = metaInfo.LJFF;
        this.LIZLLL = metaInfo.LIZ;
        this.LJ = metaInfo.LIZIZ;
        this.LJFF = metaInfo.LJIIL;
        if (metaInfo.LJIILL == 0) {
            z = true;
        } else {
            z = false;
        }
        this.LJI = z;
    }

    public final void LIZIZ(String imgPath, C756160Ted imgInfo, String videoPath, C756160Ted videoInfo, long j) {
        Intrinsics.checkNotNullParameter(imgPath, "imgPath");
        Intrinsics.checkNotNullParameter(imgInfo, "imgInfo");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(videoInfo, "videoInfo");
        C703450Rbo c703450Rbo = this.LJII;
        if (c703450Rbo == null) {
            this.LJII = new C703450Rbo(new C1879620yu5(imgPath, imgInfo), new C1879620yu5(videoPath, videoInfo), j);
        } else {
            c703450Rbo.LIZ.LIZ(imgPath, imgInfo);
            c703450Rbo.LIZIZ.LIZ(videoPath, videoInfo);
        }
    }
}
