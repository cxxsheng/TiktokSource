package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16vr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20975216vr {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final C0AKV LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20975216vr)) {
            return false;
        }
        C20975216vr c20975216vr = (C20975216vr) obj;
        return this.LIZ == c20975216vr.LIZ && this.LIZIZ == c20975216vr.LIZIZ && this.LIZJ == c20975216vr.LIZJ && this.LIZLLL == c20975216vr.LIZLLL && Intrinsics.areEqual(this.LJ, c20975216vr.LJ) && Intrinsics.areEqual(this.LJFF, c20975216vr.LJFF);
    }

    public final int hashCode() {
        int i = ((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str = this.LJ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalLayoutInfo(uiLayout=");
        sb.append(this.LIZ);
        sb.append(", range=");
        sb.append(this.LIZIZ);
        sb.append(", updateType=");
        sb.append(this.LIZJ);
        sb.append(", isOrientation=");
        sb.append(this.LIZLLL);
        sb.append(", bigAnchorId=");
        sb.append(this.LJ);
        sb.append(", layoutDetails=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20975216vr(int i, int i2, int i3, boolean z, String str, C0AKV layoutDetails) {
        Intrinsics.checkNotNullParameter(layoutDetails, "layoutDetails");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = z;
        this.LJ = str;
        this.LJFF = layoutDetails;
    }
}
