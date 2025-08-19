package X;

import android.graphics.Bitmap;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LTX, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LTX {
    public final Bitmap LIZ;
    public final C547650LTc LIZIZ;
    public final Map<String, Object> LIZJ;

    public C0LTX() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LTX) {
            return CheckNpe.checkEqual(((C0LTX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DetectionContext:%s,%s,%s", LIZ());
    }

    public C0LTX(Bitmap bitmap, C547650LTc detectionStatus) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(detectionStatus, "detectionStatus");
        this.LIZ = bitmap;
        this.LIZIZ = detectionStatus;
        this.LIZJ = linkedHashMap;
    }
}
