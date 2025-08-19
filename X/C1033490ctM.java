package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ctM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1033490ctM extends AbstractC1033500ctN {
    public final long LIZ;
    public final UrlModel LIZIZ;
    public final String LIZJ;

    @Override // X.AbstractC1033500ctN
    public final int LIZ() {
        return 0;
    }

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1033490ctM) {
            return CheckNpe.checkEqual(((C1033490ctM) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MerchantVo:%s,%s,%s", LIZIZ());
    }

    public C1033490ctM(UrlModel merchantIcon, String merchantName, long j) {
        Intrinsics.checkNotNullParameter(merchantIcon, "merchantIcon");
        Intrinsics.checkNotNullParameter(merchantName, "merchantName");
        this.LIZ = j;
        this.LIZIZ = merchantIcon;
        this.LIZJ = merchantName;
    }
}
