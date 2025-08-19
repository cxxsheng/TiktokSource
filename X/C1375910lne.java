package X;

import android.graphics.Bitmap;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lne, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375910lne {
    public final String LIZ;
    public final String LIZIZ;
    public final WeakReference<Bitmap> LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1375910lne) {
            return CheckNpe.checkEqual(((C1375910lne) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EditEraseMosaicInfo:%s,%s,%s", LIZIZ());
    }

    public static C1375910lne LIZ(C1375910lne c1375910lne) {
        String uuid = c1375910lne.LIZ;
        String mosaicFilePath = c1375910lne.LIZIZ;
        WeakReference<Bitmap> mosaicBitmap = c1375910lne.LIZJ;
        c1375910lne.getClass();
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(mosaicFilePath, "mosaicFilePath");
        Intrinsics.checkNotNullParameter(mosaicBitmap, "mosaicBitmap");
        return new C1375910lne(uuid, mosaicFilePath, mosaicBitmap);
    }

    public C1375910lne(String uuid, String mosaicFilePath, WeakReference<Bitmap> mosaicBitmap) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(mosaicFilePath, "mosaicFilePath");
        Intrinsics.checkNotNullParameter(mosaicBitmap, "mosaicBitmap");
        this.LIZ = uuid;
        this.LIZIZ = mosaicFilePath;
        this.LIZJ = mosaicBitmap;
    }
}
