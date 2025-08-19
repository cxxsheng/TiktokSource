package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sdw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1638970sdw {
    public final String LIZ;
    public final IImageModel LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1638970sdw)) {
            return false;
        }
        C1638970sdw c1638970sdw = (C1638970sdw) obj;
        return Intrinsics.areEqual(this.LIZ, c1638970sdw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1638970sdw.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        IImageModel iImageModel = this.LIZIZ;
        return iHashCode + (iImageModel == null ? 0 : iImageModel.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageAssetInfo(placeHolderKey=");
        sb.append(this.LIZ);
        sb.append(", mixImage=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1638970sdw(IImageModel iImageModel, String placeHolderKey) {
        Intrinsics.checkNotNullParameter(placeHolderKey, "placeHolderKey");
        this.LIZ = placeHolderKey;
        this.LIZIZ = iImageModel;
    }
}
