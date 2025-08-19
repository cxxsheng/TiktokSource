package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966020b8X {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final IImageModel LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966020b8X)) {
            return false;
        }
        C966020b8X c966020b8X = (C966020b8X) obj;
        return this.LIZ == c966020b8X.LIZ && Intrinsics.areEqual(this.LIZIZ, c966020b8X.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c966020b8X.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c966020b8X.LIZLLL) && Intrinsics.areEqual(this.LJ, c966020b8X.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        IImageModel iImageModel = this.LIZLLL;
        return ((iHashCode + (iImageModel == null ? 0 : iImageModel.hashCode())) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RevInteractEntranceCell(interactType=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", desc=");
        sb.append(this.LIZJ);
        sb.append(", icon=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C966020b8X(int i, String title, String desc, IImageModel iImageModel, String extra) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = i;
        this.LIZIZ = title;
        this.LIZJ = desc;
        this.LIZLLL = iImageModel;
        this.LJ = extra;
    }
}
