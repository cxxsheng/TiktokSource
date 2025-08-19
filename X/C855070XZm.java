package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XZm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C855070XZm {
    public final C2226908hE LIZ;
    public final File LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public C855070XZm() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C855070XZm)) {
            return false;
        }
        C855070XZm c855070XZm = (C855070XZm) obj;
        return Intrinsics.areEqual(this.LIZ, c855070XZm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c855070XZm.LIZIZ) && this.LIZJ == c855070XZm.LIZJ && this.LIZLLL == c855070XZm.LIZLLL;
    }

    public final int hashCode() {
        C2226908hE c2226908hE = this.LIZ;
        int iHashCode = (c2226908hE == null ? 0 : c2226908hE.hashCode()) * 31;
        File file = this.LIZIZ;
        return ((((iHashCode + (file != null ? file.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThreeColumnPreviewItem(cover=");
        sb.append(this.LIZ);
        sb.append(", file=");
        sb.append(this.LIZIZ);
        sb.append(", isTop=");
        sb.append(this.LIZJ);
        sb.append(", showShadow=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C855070XZm(int i) {
        this(null, null, false, true);
    }

    public C855070XZm(C2226908hE c2226908hE, File file, boolean z, boolean z2) {
        this.LIZ = c2226908hE;
        this.LIZIZ = file;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
