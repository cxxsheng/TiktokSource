package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12X8, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12X8 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C12X8) {
            return CheckNpe.checkEqual(((C12X8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ZLinkParams:%s,%s,%s,%s,%s", LIZ());
    }

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://z-qishui.douyin.com/");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C12X8(String str, String str2, String str3, String str4, int i) {
        this(str, str2, (i & 4) != 0 ? "63606786" : str3, (i & 8) != 0 ? "107998210" : str4, (i & 16) == 0 ? null : "63606786");
    }

    public C12X8(String zLinkID, String gdLabel, String guideCertId, String positionCertId, String installCertId) {
        Intrinsics.checkNotNullParameter(zLinkID, "zLinkID");
        Intrinsics.checkNotNullParameter(gdLabel, "gdLabel");
        Intrinsics.checkNotNullParameter(guideCertId, "guideCertId");
        Intrinsics.checkNotNullParameter(positionCertId, "positionCertId");
        Intrinsics.checkNotNullParameter(installCertId, "installCertId");
        this.LIZ = zLinkID;
        this.LIZIZ = gdLabel;
        this.LIZJ = guideCertId;
        this.LIZLLL = positionCertId;
        this.LJ = installCertId;
    }
}
