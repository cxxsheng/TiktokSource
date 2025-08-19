package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LX7, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LX7 {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final String LJIIIZ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0LX7() {
        String str = null;
        int i = 0;
        this(str, i, i, i, i, i, i, str, 1023);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LX7) {
            return CheckNpe.checkEqual(((C0LX7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoMetaDataInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C0LX7(String str, int i, int i2, int i3, int i4, int i5, int i6, String str2, int i7) {
        this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? 0 : i, (i7 & 4) != 0 ? 0 : i2, (i7 & 8) != 0 ? 0 : i3, (i7 & 16) != 0 ? ReportExperiment.REPORT_RANDOM_MAX : i4, (i7 & 32) != 0 ? 0 : i5, (i7 & 64) != 0 ? 0 : i6, 0, 0, (i7 & 512) != 0 ? "unknown" : str2);
    }

    public C0LX7(String path, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, String codecInfo) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(codecInfo, "codecInfo");
        this.LIZ = path;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = i5;
        this.LJI = i6;
        this.LJII = i7;
        this.LJIIIIZZ = i8;
        this.LJIIIZ = codecInfo;
        HashMap map = new HashMap();
        map.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
        map.put("width", Integer.valueOf(i));
        map.put("height", Integer.valueOf(i2));
        map.put("rotation", Integer.valueOf(i3));
        map.put("duration", Integer.valueOf(i4));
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
