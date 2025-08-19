package X;

import android.graphics.Bitmap;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Efv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C374760Efv {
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
        if (obj instanceof C374760Efv) {
            return CheckNpe.checkEqual(((C374760Efv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HangoutWidget42Action$ContentData:%s,%s,%s", LIZ());
    }

    public C374760Efv(Bitmap image, String aid, String desc) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.LIZ = aid;
        this.LIZIZ = image;
        this.LIZJ = desc;
    }
}
