package X;

import android.graphics.Bitmap;
import bytedance.io.BdMediaItem;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IAk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2383071IAk {
    public final BdMediaItem LIZ;
    public final Bitmap LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2383071IAk) {
            return CheckNpe.checkEqual(((C2383071IAk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScanAlbumGuideComponent$ImageItem:%s,%s", LIZ());
    }

    public C2383071IAk(BdMediaItem info, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.LIZ = info;
        this.LIZIZ = bitmap;
    }
}
