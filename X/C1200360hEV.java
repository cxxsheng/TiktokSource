package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.lang.ref.SoftReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hEV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1200360hEV {
    public static final /* synthetic */ int LIZJ = 0;
    public final SoftReference<Bitmap> LIZ;
    public final UrlModel LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1200360hEV() {
        this(null, 0 == true ? 1 : 0, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1200360hEV)) {
            return false;
        }
        C1200360hEV c1200360hEV = (C1200360hEV) obj;
        return Intrinsics.areEqual(this.LIZ, c1200360hEV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1200360hEV.LIZIZ);
    }

    public final int hashCode() {
        SoftReference<Bitmap> softReference = this.LIZ;
        int iHashCode = (softReference == null ? 0 : softReference.hashCode()) * 31;
        UrlModel urlModel = this.LIZIZ;
        return iHashCode + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiQueryImageInfo(imageBitmapRef=");
        sb.append(this.LIZ);
        sb.append(", imageInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1200360hEV(SoftReference<Bitmap> softReference, UrlModel urlModel) {
        Bitmap bitmap;
        this.LIZ = softReference;
        this.LIZIZ = urlModel;
        if (softReference != null && (bitmap = softReference.get()) != null && (!bitmap.isRecycled()) && urlModel != null && urlModel.getWidth().intValue() <= 0 && urlModel.getHeight().intValue() <= 0) {
            urlModel.setHeight(Integer.valueOf(bitmap.getHeight()));
            urlModel.setWidth(Integer.valueOf(bitmap.getWidth()));
        }
    }

    public /* synthetic */ C1200360hEV(SoftReference softReference, UrlModel urlModel, int i) {
        this((i & 1) != 0 ? null : softReference, (i & 2) != 0 ? null : urlModel);
    }
}
