package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mz6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C590490Mz6 {
    public final List<ImageRequest> LIZ;
    public final Object LIZIZ;
    public final C590510Mz8 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C590490Mz6)) {
            return false;
        }
        C590490Mz6 c590490Mz6 = (C590490Mz6) obj;
        return Intrinsics.areEqual(this.LIZ, c590490Mz6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c590490Mz6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c590490Mz6.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Object obj = this.LIZIZ;
        return ((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageCache(imageRequest=");
        sb.append(this.LIZ);
        sb.append(", imageContext=");
        sb.append(this.LIZIZ);
        sb.append(", monitorAdapter=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C590490Mz6(List<? extends ImageRequest> imageRequest, Object obj, C590510Mz8 monitorAdapter) {
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        Intrinsics.checkNotNullParameter(monitorAdapter, "monitorAdapter");
        this.LIZ = imageRequest;
        this.LIZIZ = obj;
        this.LIZJ = monitorAdapter;
    }
}
