package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0szQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1652290szQ {
    public final IGiftBuffInfo LIZ;
    public final IImageModel LIZIZ;
    public final IImageModel LIZJ;
    public final long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1652290szQ)) {
            return false;
        }
        C1652290szQ c1652290szQ = (C1652290szQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1652290szQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1652290szQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1652290szQ.LIZJ) && this.LIZLLL == c1652290szQ.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        IImageModel iImageModel = this.LIZJ;
        int iHashCode2 = iImageModel == null ? 0 : iImageModel.hashCode();
        long j = this.LIZLLL;
        return ((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VMBuffInfo(buffInfo=");
        sb.append(this.LIZ);
        sb.append(", showImg=");
        sb.append(this.LIZIZ);
        sb.append(", dynamicShowImg=");
        sb.append(this.LIZJ);
        sb.append(", originId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final IGiftBuffInfo LIZ() {
        return this.LIZ;
    }

    public final IImageModel LIZIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LIZLLL;
    }

    public final IImageModel LIZLLL() {
        return this.LIZIZ;
    }

    public C1652290szQ(IGiftBuffInfo buffInfo, IImageModel showImg, IImageModel iImageModel, long j) {
        Intrinsics.checkNotNullParameter(buffInfo, "buffInfo");
        Intrinsics.checkNotNullParameter(showImg, "showImg");
        this.LIZ = buffInfo;
        this.LIZIZ = showImg;
        this.LIZJ = iImageModel;
        this.LIZLLL = j;
    }
}
