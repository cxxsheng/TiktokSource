package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ttg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C765490Ttg {

    @SerializedName("open_platform_key")
    public final String LIZ;

    @SerializedName("upload_origin")
    public final String LIZIZ;

    @SerializedName("raw_biz_data")
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C765490Ttg) {
            return CheckNpe.checkEqual(((C765490Ttg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ICommonFeedService$AnchorControlInfo:%s,%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C765490Ttg() {
        this("", "", "");
    }

    public C765490Ttg(String openPlatformKey, String uploadOrigin, String rawBizData) {
        Intrinsics.checkNotNullParameter(openPlatformKey, "openPlatformKey");
        Intrinsics.checkNotNullParameter(uploadOrigin, "uploadOrigin");
        Intrinsics.checkNotNullParameter(rawBizData, "rawBizData");
        this.LIZ = openPlatformKey;
        this.LIZIZ = uploadOrigin;
        this.LIZJ = rawBizData;
    }
}
