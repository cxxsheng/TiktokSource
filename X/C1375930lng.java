package X;

import android.graphics.Bitmap;
import android.util.Size;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375930lng {
    public final String LIZ;
    public final String LIZIZ;
    public final Bitmap LIZJ;
    public final Size LIZLLL;
    public final Size LJ;
    public final Size LJFF;
    public final Size LJI;
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1375930lng)) {
            return false;
        }
        C1375930lng c1375930lng = (C1375930lng) obj;
        return Intrinsics.areEqual(this.LIZ, c1375930lng.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1375930lng.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1375930lng.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1375930lng.LIZLLL) && Intrinsics.areEqual(this.LJ, c1375930lng.LJ) && Intrinsics.areEqual(this.LJFF, c1375930lng.LJFF) && Intrinsics.areEqual(this.LJI, c1375930lng.LJI) && Intrinsics.areEqual(this.LJII, c1375930lng.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Bitmap bitmap = this.LIZJ;
        return ((((((((((iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditPackSourceInfo(mainTrackPath=");
        sb.append(this.LIZ);
        sb.append(", sourceFilePath=");
        sb.append(this.LIZIZ);
        sb.append(", sourceBitmap=");
        sb.append(this.LIZJ);
        sb.append(", bitmapResolution=");
        sb.append(this.LIZLLL);
        sb.append(", sourceResolution=");
        sb.append(this.LJ);
        sb.append(", previewResolution=");
        sb.append(this.LJFF);
        sb.append(", exportResolution=");
        sb.append(this.LJI);
        sb.append(", sourceUUID=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public C1375930lng(String mainTrackPath, String sourceFilePath, Bitmap bitmap, Size bitmapResolution, Size sourceResolution, Size previewResolution, Size exportResolution) {
        String sourceUUID = UUID.randomUUID().toString();
        Intrinsics.checkNotNullParameter(mainTrackPath, "mainTrackPath");
        Intrinsics.checkNotNullParameter(sourceFilePath, "sourceFilePath");
        Intrinsics.checkNotNullParameter(bitmapResolution, "bitmapResolution");
        Intrinsics.checkNotNullParameter(sourceResolution, "sourceResolution");
        Intrinsics.checkNotNullParameter(previewResolution, "previewResolution");
        Intrinsics.checkNotNullParameter(exportResolution, "exportResolution");
        Intrinsics.checkNotNullParameter(sourceUUID, "sourceUUID");
        this.LIZ = mainTrackPath;
        this.LIZIZ = sourceFilePath;
        this.LIZJ = bitmap;
        this.LIZLLL = bitmapResolution;
        this.LJ = sourceResolution;
        this.LJFF = previewResolution;
        this.LJI = exportResolution;
        this.LJII = sourceUUID;
    }
}
