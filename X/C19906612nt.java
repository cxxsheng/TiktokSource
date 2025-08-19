package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12nt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19906612nt {

    @SerializedName("max_size")
    public final int LIZ;

    @SerializedName("next_url_suffix")
    public final List<String> LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19906612nt) {
            return CheckNpe.checkEqual(((C19906612nt) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoginQrCodeSubmitSettings$LoginQrCodeSubmitCondition:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C19906612nt() {
        this(2048, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/passport/mobile/scan_qrcode/", "/passport/web/scan_qrcode/", "/passport/sso/scan_qrcode/"}));
    }

    public C19906612nt(int i, List<String> nextUrlSuffix) {
        Intrinsics.checkNotNullParameter(nextUrlSuffix, "nextUrlSuffix");
        this.LIZ = i;
        this.LIZIZ = nextUrlSuffix;
    }
}
