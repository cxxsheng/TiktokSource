package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eY8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1097210eY8 {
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

    /* JADX WARN: Illegal instructions before constructor call */
    public C1097210eY8() {
        String str = null;
        int i = 0;
        this(str, i, i, i, i, i, i, i, i, str, 4095);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ), this.LJIIJJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1097210eY8) {
            return CheckNpe.checkEqual(((C1097210eY8) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoMetaDataInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public static C1097210eY8 LIZ(C1097210eY8 c1097210eY8, int i, int i2) {
        String path = c1097210eY8.LIZ;
        int i3 = c1097210eY8.LJ;
        int i4 = c1097210eY8.LJFF;
        int i5 = c1097210eY8.LJI;
        int i6 = c1097210eY8.LJII;
        int i7 = c1097210eY8.LJIIIIZZ;
        int i8 = c1097210eY8.LJIIIZ;
        int i9 = c1097210eY8.LJIIJ;
        String codecInfo = c1097210eY8.LJIIJJI;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(codecInfo, "codecInfo");
        return new C1097210eY8(path, i, i2, 0, i3, i4, i5, i6, i7, i8, i9, codecInfo);
    }

    public /* synthetic */ C1097210eY8(String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, String str2, int i9) {
        this((i9 & 1) != 0 ? "" : str, (i9 & 2) != 0 ? 0 : i, (i9 & 4) != 0 ? 0 : i2, (i9 & 8) != 0 ? 0 : i3, (i9 & 16) != 0 ? ReportExperiment.REPORT_RANDOM_MAX : i4, 0, 0, (i9 & 128) != 0 ? 0 : i5, (i9 & 256) != 0 ? 0 : i6, (i9 & 512) != 0 ? 0 : i7, (i9 & 1024) != 0 ? 0 : i8, (i9 & 2048) != 0 ? "unknown" : str2);
    }

    public C1097210eY8(String path, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, String codecInfo) {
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
        this.LJIIIZ = i9;
        this.LJIIJ = i10;
        this.LJIIJJI = codecInfo;
        HashMap map = new HashMap();
        map.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
        map.put("width", Integer.valueOf(i));
        map.put("height", Integer.valueOf(i2));
        map.put("rotation", Integer.valueOf(i3));
        map.put("duration", Integer.valueOf(i4));
        map.put("longitude", Integer.valueOf(i5));
        map.put("latitude", Integer.valueOf(i6));
        map.put("bitrate", Integer.valueOf(i7 * 1000));
        map.put("fps", Integer.valueOf(i8));
        map.put("codec", Integer.valueOf(i9));
        map.put("video_duration", Integer.valueOf(i10));
        map.put("codec_info", codecInfo);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('x');
        sb.append(i2);
        map.put("video_size", StringBuilderCache.release(sb));
    }
}
