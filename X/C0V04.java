package X;

import com.aweme.account.thirdauthapi.bean.ThirdPartyAuthInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V04, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V04 {
    public final ThirdPartyAuthInfo LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0V04) {
            return CheckNpe.checkEqual(((C0V04) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AuthorizeLoginOrBindTransformer$Params:%s,%s,%s,%s,%s", LIZ());
    }

    public C0V04(ThirdPartyAuthInfo info, String platformId, String platformName, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(platformId, "platformId");
        Intrinsics.checkNotNullParameter(platformName, "platformName");
        this.LIZ = info;
        this.LIZIZ = platformId;
        this.LIZJ = platformName;
        this.LIZLLL = z;
        this.LJ = z2;
    }
}
