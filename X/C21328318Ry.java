package X;

import android.webkit.WebResourceRequest;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.18Ry, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21328318Ry {
    public final String LIZ;
    public final WebResourceRequest LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21328318Ry) {
            return CheckNpe.checkEqual(((C21328318Ry) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdLpSecResourceProxy$RequestInfo:%s,%s", LIZ());
    }

    public C21328318Ry(WebResourceRequest webResourceRequest, String str) {
        this.LIZ = str;
        this.LIZIZ = webResourceRequest;
    }
}
