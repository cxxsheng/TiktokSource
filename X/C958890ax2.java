package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ax2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958890ax2 {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C958890ax2) {
            return CheckNpe.checkEqual(((C958890ax2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DownloadResource:%s,%s", LIZ());
    }

    public C958890ax2(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        this.LIZIZ = "tempo2_font_res_download";
    }
}
