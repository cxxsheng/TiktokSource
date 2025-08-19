package X;

import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14M8, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14M8 {
    public final String LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final Integer LJI;
    public final FeedScene LJII;
    public final Long LJIIIIZZ;
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14M8)) {
            return false;
        }
        C14M8 c14m8 = (C14M8) obj;
        return Intrinsics.areEqual(this.LIZ, c14m8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c14m8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c14m8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c14m8.LIZLLL) && Intrinsics.areEqual(this.LJ, c14m8.LJ) && Intrinsics.areEqual(this.LJFF, c14m8.LJFF) && Intrinsics.areEqual(this.LJI, c14m8.LJI) && Intrinsics.areEqual(this.LJII, c14m8.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c14m8.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c14m8.LJIIIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.LJI;
        int iHashCode7 = (((iHashCode6 + (num6 == null ? 0 : num6.hashCode())) * 31) + this.LJII.hashCode()) * 31;
        Long l = this.LJIIIIZZ;
        return ((iHashCode7 + (l != null ? l.hashCode() : 0)) * 31) + this.LJIIIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverLoadInfoWrapper(uri=");
        sb.append(this.LIZ);
        sb.append(", viewWidth=");
        sb.append(this.LIZIZ);
        sb.append(", viewHeight=");
        sb.append(this.LIZJ);
        sb.append(", width=");
        sb.append(this.LIZLLL);
        sb.append(", height=");
        sb.append(this.LJ);
        sb.append(", imageOrigin=");
        sb.append(this.LJFF);
        sb.append(", status=");
        sb.append(this.LJI);
        sb.append(", scene=");
        sb.append(this.LJII);
        sb.append(", endTime=");
        sb.append(this.LJIIIIZZ);
        sb.append(", errorDesc=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C14M8(String str, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, FeedScene feedScene, Long l) {
        this(str, num, num2, num3, num4, num5, num6, feedScene, l, "");
    }

    public C14M8(String str, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, FeedScene scene, Long l, String errorDesc) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(errorDesc, "errorDesc");
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = num4;
        this.LJFF = num5;
        this.LJI = num6;
        this.LJII = scene;
        this.LJIIIIZZ = l;
        this.LJIIIZ = errorDesc;
    }
}
