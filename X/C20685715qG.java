package X;

import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15qG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20685715qG {
    public final String LIZ;
    public final QRCodeInfo LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20685715qG) {
            return CheckNpe.checkEqual(((C20685715qG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LongImageMixData:%s,%s", LIZ());
    }

    public C20685715qG(String shareInfo, QRCodeInfo qrCodeInfo) {
        Intrinsics.checkNotNullParameter(shareInfo, "shareInfo");
        Intrinsics.checkNotNullParameter(qrCodeInfo, "qrCodeInfo");
        this.LIZ = shareInfo;
        this.LIZIZ = qrCodeInfo;
    }
}
