package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LYG, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LYG {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final String LJIIJJI;

    public C0LYG() {
        this(null, 0, 0, 0, 0, 0, 0, 0, 0, null, 4095);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ), this.LJIIJJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LYG) {
            return CheckNpe.checkEqual(((C0LYG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoMetaDataInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C0LYG(String path, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, String codecInfo, int i9) {
        path = (i9 & 1) != 0 ? "" : path;
        i = (i9 & 2) != 0 ? 0 : i;
        i2 = (i9 & 4) != 0 ? 0 : i2;
        i3 = (i9 & 8) != 0 ? 0 : i3;
        i4 = (i9 & 16) != 0 ? ReportExperiment.REPORT_RANDOM_MAX : i4;
        i5 = (i9 & 128) != 0 ? 0 : i5;
        i6 = (i9 & 256) != 0 ? 0 : i6;
        i7 = (i9 & 512) != 0 ? 0 : i7;
        i8 = (i9 & 1024) != 0 ? 0 : i8;
        codecInfo = (i9 & 2048) != 0 ? "unknown" : codecInfo;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(codecInfo, "codecInfo");
        this.LIZ = path;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = 0;
        this.LJI = 0;
        this.LJII = i5;
        this.LJIIIIZZ = i6;
        this.LJIIIZ = i7;
        this.LJIIJ = i8;
        this.LJIIJJI = codecInfo;
        HashMap map = new HashMap();
        map.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
        map.put("width", Integer.valueOf(i));
        map.put("height", Integer.valueOf(i2));
        map.put("rotation", Integer.valueOf(i3));
        map.put("duration", Integer.valueOf(i4));
        map.put("longitude", 0);
        map.put("latitude", 0);
        map.put("bitrate", Integer.valueOf(i5 * 1000));
        map.put("fps", Integer.valueOf(i6));
        map.put("codec", Integer.valueOf(i7));
        map.put("video_duration", Integer.valueOf(i8));
        map.put("codec_info", codecInfo);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('x');
        sb.append(i2);
        map.put("video_size", StringBuilderCache.release(sb));
    }
}
