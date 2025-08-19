package X;

import android.graphics.Bitmap;
import android.util.Size;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lnf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375920lnf {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final WeakReference<Bitmap> LJ;
    public final Size LJFF;
    public final Size LJI;
    public final Size LJII;
    public final Size LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;

    public final int hashCode() {
        return (((((this.LIZ.hashCode() * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJIIJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditEraseSourceInfo(mainTrackPath='");
        sb.append(this.LIZ);
        sb.append("', sourcePreviewPath='");
        sb.append(this.LIZIZ);
        sb.append("', sourceFilePath='");
        sb.append(this.LIZJ);
        sb.append("', previewFilePath='");
        sb.append(this.LIZLLL);
        sb.append("', sourceResolution=");
        sb.append(this.LJFF);
        sb.append(", previewResolution=");
        sb.append(this.LJI);
        sb.append(", exportResolution=");
        sb.append(this.LJII);
        sb.append(", uploadResolution=");
        sb.append(this.LJIIIIZZ);
        sb.append(", sourceTosUri='");
        sb.append(this.LJIIIZ);
        sb.append("', sourceMapMosaicUUID='");
        sb.append(this.LJIIJ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1375920lnf.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.erase.model.EditEraseSourceInfo");
        C1375920lnf c1375920lnf = (C1375920lnf) obj;
        if (Intrinsics.areEqual(this.LIZ, c1375920lnf.LIZ) && Intrinsics.areEqual(this.LIZJ, c1375920lnf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1375920lnf.LIZLLL) && Intrinsics.areEqual(this.LJIIJ, c1375920lnf.LJIIJ)) {
            return true;
        }
        return false;
    }

    public static C1375920lnf LIZ(C1375920lnf c1375920lnf, String str, String str2, int i) {
        String mainTrackPath;
        String sourcePreviewPath;
        String previewFilePath;
        WeakReference<Bitmap> previewBitmap;
        Size sourceResolution;
        Size previewResolution;
        Size exportResolution;
        Size uploadResolution;
        String sourceMapMosaicUUID = str2;
        String sourceFilePath = str;
        String sourceTosUri = null;
        if ((i & 1) != 0) {
            mainTrackPath = c1375920lnf.LIZ;
        } else {
            mainTrackPath = null;
        }
        if ((i & 2) != 0) {
            sourcePreviewPath = c1375920lnf.LIZIZ;
        } else {
            sourcePreviewPath = null;
        }
        if ((i & 4) != 0) {
            sourceFilePath = c1375920lnf.LIZJ;
        }
        if ((i & 8) != 0) {
            previewFilePath = c1375920lnf.LIZLLL;
        } else {
            previewFilePath = null;
        }
        if ((i & 16) != 0) {
            previewBitmap = c1375920lnf.LJ;
        } else {
            previewBitmap = null;
        }
        if ((i & 32) != 0) {
            sourceResolution = c1375920lnf.LJFF;
        } else {
            sourceResolution = null;
        }
        if ((i & 64) != 0) {
            previewResolution = c1375920lnf.LJI;
        } else {
            previewResolution = null;
        }
        if ((i & 128) != 0) {
            exportResolution = c1375920lnf.LJII;
        } else {
            exportResolution = null;
        }
        if ((i & 256) != 0) {
            uploadResolution = c1375920lnf.LJIIIIZZ;
        } else {
            uploadResolution = null;
        }
        if ((i & 512) != 0) {
            sourceTosUri = c1375920lnf.LJIIIZ;
        }
        if ((i & 1024) != 0) {
            sourceMapMosaicUUID = c1375920lnf.LJIIJ;
        }
        c1375920lnf.getClass();
        Intrinsics.checkNotNullParameter(mainTrackPath, "mainTrackPath");
        Intrinsics.checkNotNullParameter(sourcePreviewPath, "sourcePreviewPath");
        Intrinsics.checkNotNullParameter(sourceFilePath, "sourceFilePath");
        Intrinsics.checkNotNullParameter(previewFilePath, "previewFilePath");
        Intrinsics.checkNotNullParameter(previewBitmap, "previewBitmap");
        Intrinsics.checkNotNullParameter(sourceResolution, "sourceResolution");
        Intrinsics.checkNotNullParameter(previewResolution, "previewResolution");
        Intrinsics.checkNotNullParameter(exportResolution, "exportResolution");
        Intrinsics.checkNotNullParameter(uploadResolution, "uploadResolution");
        Intrinsics.checkNotNullParameter(sourceTosUri, "sourceTosUri");
        Intrinsics.checkNotNullParameter(sourceMapMosaicUUID, "sourceMapMosaicUUID");
        return new C1375920lnf(mainTrackPath, sourcePreviewPath, sourceFilePath, previewFilePath, previewBitmap, sourceResolution, previewResolution, exportResolution, uploadResolution, sourceTosUri, sourceMapMosaicUUID);
    }

    public /* synthetic */ C1375920lnf(String str, String str2, String str3, String str4, WeakReference weakReference, Size size, Size size2, Size size3, Size size4, String str5, int i) {
        this(str, str2, str3, str4, (WeakReference<Bitmap>) ((i & 16) != 0 ? new WeakReference(null) : weakReference), (i & 32) != 0 ? new Size(0, 0) : size, (i & 64) != 0 ? new Size(0, 0) : size2, (i & 128) != 0 ? new Size(0, 0) : size3, (i & 256) != 0 ? new Size(0, 0) : size4, (i & 512) != 0 ? "" : null, (i & 1024) != 0 ? UUID.randomUUID().toString() : str5);
    }

    public C1375920lnf(String mainTrackPath, String sourcePreviewPath, String sourceFilePath, String previewFilePath, WeakReference<Bitmap> previewBitmap, Size sourceResolution, Size previewResolution, Size exportResolution, Size uploadResolution, String sourceTosUri, String sourceMapMosaicUUID) {
        Intrinsics.checkNotNullParameter(mainTrackPath, "mainTrackPath");
        Intrinsics.checkNotNullParameter(sourcePreviewPath, "sourcePreviewPath");
        Intrinsics.checkNotNullParameter(sourceFilePath, "sourceFilePath");
        Intrinsics.checkNotNullParameter(previewFilePath, "previewFilePath");
        Intrinsics.checkNotNullParameter(previewBitmap, "previewBitmap");
        Intrinsics.checkNotNullParameter(sourceResolution, "sourceResolution");
        Intrinsics.checkNotNullParameter(previewResolution, "previewResolution");
        Intrinsics.checkNotNullParameter(exportResolution, "exportResolution");
        Intrinsics.checkNotNullParameter(uploadResolution, "uploadResolution");
        Intrinsics.checkNotNullParameter(sourceTosUri, "sourceTosUri");
        Intrinsics.checkNotNullParameter(sourceMapMosaicUUID, "sourceMapMosaicUUID");
        this.LIZ = mainTrackPath;
        this.LIZIZ = sourcePreviewPath;
        this.LIZJ = sourceFilePath;
        this.LIZLLL = previewFilePath;
        this.LJ = previewBitmap;
        this.LJFF = sourceResolution;
        this.LJI = previewResolution;
        this.LJII = exportResolution;
        this.LJIIIIZZ = uploadResolution;
        this.LJIIIZ = sourceTosUri;
        this.LJIIJ = sourceMapMosaicUUID;
    }
}
