package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LWl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548520LWl {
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
    public final int LJIIL;

    /* JADX WARN: Illegal instructions before constructor call */
    public C548520LWl() {
        String str = null;
        int i = 0;
        this(str, i, i, i, i, i, i, str, 8191);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ), this.LJIIJJI, Integer.valueOf(this.LJIIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C548520LWl) {
            return CheckNpe.checkEqual(((C548520LWl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoMetaDataInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C548520LWl(String str, int i, int i2, int i3, int i4, int i5, int i6, String str2, int i7) {
        int i8;
        int i9 = i6;
        int i10 = i5;
        String str3 = str2;
        int i11 = i4;
        int i12 = i3;
        int i13 = i2;
        int i14 = i;
        String str4 = (i7 & 1) != 0 ? "" : str;
        i14 = (i7 & 2) != 0 ? 0 : i14;
        i13 = (i7 & 4) != 0 ? 0 : i13;
        i12 = (i7 & 8) != 0 ? 0 : i12;
        i11 = (i7 & 16) != 0 ? ReportExperiment.REPORT_RANDOM_MAX : i11;
        i10 = (i7 & 128) != 0 ? 0 : i10;
        i9 = (i7 & 256) != 0 ? 0 : i9;
        str3 = (i7 & 2048) != 0 ? "unknown" : str3;
        if ((i7 & 4096) != 0) {
            i8 = UserPublishActiveness.INVALID_VALUE;
        } else {
            i8 = 0;
        }
        this(str4, i14, i13, i12, i11, 0, 0, i10, i9, 0, 0, str3, i8);
    }

    public C548520LWl(String path, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, String codecInfo, int i11) {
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
        this.LJIIL = i11;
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
        map.put("key_frame_count", Integer.valueOf(i11));
    }
}
