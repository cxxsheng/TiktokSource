package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08NJ, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08NJ {
    public final boolean LIZ;
    public final ImageRequest[] LIZIZ;
    public final String[] LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C08NJ)) {
            return false;
        }
        C08NJ c08nj = (C08NJ) obj;
        return this.LIZ == c08nj.LIZ && Intrinsics.areEqual(this.LIZIZ, c08nj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c08nj.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        ImageRequest[] imageRequestArr = this.LIZIZ;
        int iHashCode = (i + (imageRequestArr == null ? 0 : Arrays.hashCode(imageRequestArr))) * 31;
        String[] strArr = this.LIZJ;
        return iHashCode + (strArr != null ? Arrays.hashCode(strArr) : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileAvatarPageParam(mIsDigged=");
        sb.append(this.LIZ);
        sb.append(", mRequests=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", mAwemeList=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C08NJ() {
        this(false, null, null);
    }

    public C08NJ(boolean z, ImageRequest[] imageRequestArr, String[] strArr) {
        this.LIZ = z;
        this.LIZIZ = imageRequestArr;
        this.LIZJ = strArr;
    }
}
