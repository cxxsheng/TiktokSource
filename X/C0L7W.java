package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L7W, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L7W {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0L7W)) {
            return false;
        }
        C0L7W c0l7w = (C0L7W) obj;
        return Intrinsics.areEqual(this.LIZ, c0l7w.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0l7w.LIZIZ) && this.LIZJ == c0l7w.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0l7w.LIZLLL) && Intrinsics.areEqual(this.LJ, c0l7w.LJ) && Intrinsics.areEqual(this.LJFF, c0l7w.LJFF) && Intrinsics.areEqual(this.LJI, c0l7w.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewUserVideoComposerData(originAvatarUri=");
        sb.append(this.LIZ);
        sb.append(", originAvatarPath=");
        sb.append(this.LIZIZ);
        sb.append(", useCover=");
        sb.append(this.LIZJ);
        sb.append(", imageWithBorderPath=");
        sb.append(this.LIZLLL);
        sb.append(", backgroundPath=");
        sb.append(this.LJ);
        sb.append(", leftEffectId=");
        sb.append(this.LJFF);
        sb.append(", rightEffectId=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0L7W(String str, String originAvatarPath, boolean z, String imageWithBorderPath, String backgroundPath, String leftEffectId, String rightEffectId) {
        Intrinsics.checkNotNullParameter(originAvatarPath, "originAvatarPath");
        Intrinsics.checkNotNullParameter(imageWithBorderPath, "imageWithBorderPath");
        Intrinsics.checkNotNullParameter(backgroundPath, "backgroundPath");
        Intrinsics.checkNotNullParameter(leftEffectId, "leftEffectId");
        Intrinsics.checkNotNullParameter(rightEffectId, "rightEffectId");
        this.LIZ = str;
        this.LIZIZ = originAvatarPath;
        this.LIZJ = z;
        this.LIZLLL = imageWithBorderPath;
        this.LJ = backgroundPath;
        this.LJFF = leftEffectId;
        this.LJI = rightEffectId;
    }
}
