package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nZU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1444010nZU {
    public ImageModel LIZ;
    public int LIZIZ = 0;
    public String LIZJ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1444010nZU)) {
            return false;
        }
        C1444010nZU c1444010nZU = (C1444010nZU) obj;
        return Intrinsics.areEqual(this.LIZ, c1444010nZU.LIZ) && this.LIZIZ == c1444010nZU.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1444010nZU.LIZJ);
    }

    public final int hashCode() {
        ImageModel imageModel = this.LIZ;
        int iHashCode = (((imageModel == null ? 0 : imageModel.hashCode()) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewIconData(iconImageModel=");
        sb.append(this.LIZ);
        sb.append(", iconRes=");
        sb.append(this.LIZIZ);
        sb.append(", iconUrl=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1444010nZU(ImageModel imageModel) {
        this.LIZ = imageModel;
    }
}
