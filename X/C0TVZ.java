package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;

/* renamed from: X.0TVZ, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TVZ {
    public final String LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public final ExtractFramesModel LJ;
    public final long LJFF;
    public final String LJI;
    public int LJII;

    public C0TVZ() {
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoFramesUploadModel{awemeId='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", videoId='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", zipUri='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", zipPath='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", extractFramesModel=");
        sb.append(this.LJ);
        sb.append(", updateTime=");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C0TVZ(String str, String str2, String str3, String str4, ExtractFramesModel extractFramesModel, long j, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = extractFramesModel;
        this.LJFF = j;
        this.LJI = str5;
    }
}
