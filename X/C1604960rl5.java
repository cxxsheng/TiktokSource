package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rl5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1604960rl5 extends C0PWU {
    public final IImageModel LIZ;
    public final IImageModel LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1604960rl5)) {
            return false;
        }
        C1604960rl5 c1604960rl5 = (C1604960rl5) obj;
        return Intrinsics.areEqual(this.LIZ, c1604960rl5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1604960rl5.LIZIZ);
    }

    public final int hashCode() {
        IImageModel iImageModel = this.LIZ;
        int iHashCode = (iImageModel == null ? 0 : iImageModel.hashCode()) * 31;
        IImageModel iImageModel2 = this.LIZIZ;
        return iHashCode + (iImageModel2 != null ? iImageModel2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AvatarBorderDress(border=");
        sb.append(this.LIZ);
        sb.append(", thumb=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1604960rl5(IImageModel iImageModel, IImageModel iImageModel2) {
        this.LIZ = iImageModel;
        this.LIZIZ = iImageModel2;
    }
}
