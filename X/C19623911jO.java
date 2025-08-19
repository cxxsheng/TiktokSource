package X;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11jO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19623911jO {
    public final C19602711fy LIZ;
    public final C19602811fz LIZIZ;

    public C19623911jO() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19623911jO) {
            return CheckNpe.checkEqual(((C19623911jO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DownloadItemUIStyle:%s,%s", LIZ());
    }

    public /* synthetic */ C19623911jO(int i) {
        this(new C19602711fy(0, 0, 0, 0, NitaOptAB.OPEN_ALL), new C19602811fz(0, 0, 0, 0, NitaOptAB.OPEN_ALL));
    }

    public C19623911jO(C19602711fy downloadBtnStyle, C19602811fz titleDownloadBtnStyle) {
        Intrinsics.checkNotNullParameter(downloadBtnStyle, "downloadBtnStyle");
        Intrinsics.checkNotNullParameter(titleDownloadBtnStyle, "titleDownloadBtnStyle");
        this.LIZ = downloadBtnStyle;
        this.LIZIZ = titleDownloadBtnStyle;
    }
}
