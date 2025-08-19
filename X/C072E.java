package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.072E, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C072E {
    public final String LIZ;
    public final VideoModel LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final Resolution LJ;
    public final int LJFF;
    public final Long LJI;
    public final Context LJII;
    public final Bundle LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C072E)) {
            return false;
        }
        C072E c072e = (C072E) obj;
        return Intrinsics.areEqual(this.LIZ, c072e.LIZ) && Intrinsics.areEqual(this.LIZIZ, c072e.LIZIZ) && this.LIZJ == c072e.LIZJ && this.LIZLLL == c072e.LIZLLL && this.LJ == c072e.LJ && this.LJFF == c072e.LJFF && Intrinsics.areEqual(this.LJI, c072e.LJI) && Intrinsics.areEqual(this.LJII, c072e.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c072e.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        VideoModel videoModel = this.LIZIZ;
        int iHashCode2 = videoModel == null ? 0 : videoModel.hashCode();
        long j = this.LIZJ;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        int iHashCode3 = (((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31;
        Long l = this.LJI;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Context context = this.LJII;
        int iHashCode5 = (iHashCode4 + (context == null ? 0 : context.hashCode())) * 31;
        Bundle bundle = this.LJIIIIZZ;
        return iHashCode5 + (bundle != null ? bundle.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplayPreloadItem(vid=");
        sb.append(this.LIZ);
        sb.append(", videoModel=");
        sb.append(this.LIZIZ);
        sb.append(", preloadSize=");
        sb.append(this.LIZJ);
        sb.append(", PreloadMillisecond=");
        sb.append(this.LIZLLL);
        sb.append(", resolution=");
        sb.append(this.LJ);
        sb.append(", scene=");
        sb.append(this.LJFF);
        sb.append(", episodeId=");
        sb.append(this.LJI);
        sb.append(", context=");
        sb.append(this.LJII);
        sb.append(", bundle=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C072E(String str, VideoModel videoModel, long j, long j2, Resolution resolution, int i, Long l, Bundle bundle) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        this.LIZ = str;
        this.LIZIZ = videoModel;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = resolution;
        this.LJFF = i;
        this.LJI = l;
        this.LJII = null;
        this.LJIIIIZZ = bundle;
    }
}
