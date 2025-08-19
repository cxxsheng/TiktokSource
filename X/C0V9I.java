package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V9I, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V9I {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("find_account_url")
    public final String LIZIZ;

    @SerializedName("interval")
    public final int LIZJ;

    @SerializedName("self_solve_url")
    public final String LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0V9I) {
            return CheckNpe.checkEqual(((C0V9I) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SelfServiceSmsCodeStruct:%s,%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C0V9I() {
        this(false, "", 0, "");
    }

    public C0V9I(boolean z, String findAccountUrl, int i, String faqUrl) {
        Intrinsics.checkNotNullParameter(findAccountUrl, "findAccountUrl");
        Intrinsics.checkNotNullParameter(faqUrl, "faqUrl");
        this.LIZ = z;
        this.LIZIZ = findAccountUrl;
        this.LIZJ = i;
        this.LIZLLL = faqUrl;
    }
}
