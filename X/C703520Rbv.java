package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rbv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703520Rbv {
    public final int LIZ;
    public final C1879630yu6 LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final C424860GeX LJI;
    public final Integer LJII;
    public final LivePhotoMode LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C703520Rbv)) {
            return false;
        }
        C703520Rbv c703520Rbv = (C703520Rbv) obj;
        return this.LIZ == c703520Rbv.LIZ && Intrinsics.areEqual(this.LIZIZ, c703520Rbv.LIZIZ) && this.LIZJ == c703520Rbv.LIZJ && this.LIZLLL == c703520Rbv.LIZLLL && this.LJ == c703520Rbv.LJ && this.LJFF == c703520Rbv.LJFF && Intrinsics.areEqual(this.LJI, c703520Rbv.LJI) && Intrinsics.areEqual(this.LJII, c703520Rbv.LJII) && this.LJIIIIZZ == c703520Rbv.LJIIIIZZ;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        C424860GeX c424860GeX = this.LJI;
        int iHashCode2 = (iHashCode + (c424860GeX == null ? 0 : c424860GeX.hashCode())) * 31;
        Integer num = this.LJII;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        LivePhotoMode livePhotoMode = this.LJIIIIZZ;
        return iHashCode3 + (livePhotoMode != null ? livePhotoMode.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClipBuildContext(index=");
        sb.append(this.LIZ);
        sb.append(", tarotModel=");
        sb.append(this.LIZIZ);
        sb.append(", supportSlides=");
        sb.append(this.LIZJ);
        sb.append(", tarotModelSize=");
        sb.append(this.LIZLLL);
        sb.append(", imageUseMultiPhotoDuration=");
        sb.append(this.LJ);
        sb.append(", isNotePath=");
        sb.append(this.LJFF);
        sb.append(", info=");
        sb.append(this.LJI);
        sb.append(", livePhotoVersion=");
        sb.append(this.LJII);
        sb.append(", livePhotoMode=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C703520Rbv(int i, C1879630yu6 tarotModel, boolean z, int i2, boolean z2, boolean z3, C424860GeX c424860GeX, Integer num, LivePhotoMode livePhotoMode) {
        Intrinsics.checkNotNullParameter(tarotModel, "tarotModel");
        this.LIZ = i;
        this.LIZIZ = tarotModel;
        this.LIZJ = z;
        this.LIZLLL = i2;
        this.LJ = z2;
        this.LJFF = z3;
        this.LJI = c424860GeX;
        this.LJII = num;
        this.LJIIIIZZ = livePhotoMode;
    }
}
