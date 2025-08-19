package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.085m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21027085m {

    @SerializedName("err_no")
    public final int LIZ;

    @SerializedName("err_tips")
    public final String LIZIZ;

    @SerializedName("data")
    public final C21026085l LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21027085m) {
            return CheckNpe.checkEqual(((C21027085m) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShortcutProfitDetail:%s,%s,%s", LIZIZ());
    }

    public final C21026085l LIZ() {
        return this.LIZJ;
    }

    public C21027085m() {
        this(-1, "", new C21026085l(new C21025085k(0, "")));
    }

    public C21027085m(int i, String errTips, C21026085l data) {
        Intrinsics.checkNotNullParameter(errTips, "errTips");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = i;
        this.LIZIZ = errTips;
        this.LIZJ = data;
    }
}
