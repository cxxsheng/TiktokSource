package X;

import android.graphics.Bitmap;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eg3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C374840Eg3 {
    public final String LIZ;
    public final Bitmap LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C374840Eg3) {
            return CheckNpe.checkEqual(((C374840Eg3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HangoutWidget44Action$ContentData:%s,%s,%s", LIZ());
    }

    public C374840Eg3(Bitmap image, String aid, String desc) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.LIZ = aid;
        this.LIZIZ = image;
        this.LIZJ = desc;
    }
}
