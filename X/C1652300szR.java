package X;

import android.graphics.Bitmap;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.ImageType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0szR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1652300szR {
    public final ImageType LIZ;
    public final IImageModel LIZIZ;
    public final IImageModel LIZJ;
    public final Bitmap LIZLLL;

    public C1652300szR() {
        this(null, null, null, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1652300szR)) {
            return false;
        }
        C1652300szR c1652300szR = (C1652300szR) obj;
        return this.LIZ == c1652300szR.LIZ && Intrinsics.areEqual(this.LIZIZ, c1652300szR.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1652300szR.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1652300szR.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        IImageModel iImageModel = this.LIZIZ;
        int iHashCode2 = (iHashCode + (iImageModel == null ? 0 : iImageModel.hashCode())) * 31;
        IImageModel iImageModel2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (iImageModel2 == null ? 0 : iImageModel2.hashCode())) * 31;
        Bitmap bitmap = this.LIZLLL;
        return iHashCode3 + (bitmap != null ? bitmap.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowImageInfo(type=");
        sb.append(this.LIZ);
        sb.append(", model=");
        sb.append(this.LIZIZ);
        sb.append(", dynamicImageModel=");
        sb.append(this.LIZJ);
        sb.append(", bitMap=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1652300szR(ImageType type, IImageModel iImageModel, IImageModel iImageModel2, Bitmap bitmap, int i) {
        type = (i & 1) != 0 ? ImageType.ImageModel : type;
        iImageModel = (i & 2) != 0 ? null : iImageModel;
        iImageModel2 = (i & 4) != 0 ? null : iImageModel2;
        bitmap = (i & 8) != 0 ? null : bitmap;
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = iImageModel;
        this.LIZJ = iImageModel2;
        this.LIZLLL = bitmap;
    }
}
