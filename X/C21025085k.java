package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.085k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21025085k {

    @SerializedName("cash_balance")
    public final int LIZ;

    @SerializedName("toast_detail")
    public final String LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21025085k) {
            return CheckNpe.checkEqual(((C21025085k) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CashStatus:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C21025085k() {
        this(0, "");
    }

    public final String LIZJ() {
        if (TextUtils.isEmpty(this.LIZIZ)) {
            return "";
        }
        if (this.LIZIZ.length() <= 10) {
            return this.LIZIZ;
        }
        double d = this.LIZ / 100.0d;
        boolean z = false;
        if (10.0d <= d && d <= 99.0d) {
            z = true;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("还有");
            sb.append(this.LIZ / 100);
            sb.append("元待提现");
            return StringBuilderCache.release(sb);
        }
        if (d >= 100.0d) {
            return "还有100元+待提现";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("还有");
        sb2.append(this.LIZ / 100.0d);
        sb2.append("元待提现");
        return StringBuilderCache.release(sb2);
    }

    public C21025085k(int i, String toastDetail) {
        Intrinsics.checkNotNullParameter(toastDetail, "toastDetail");
        this.LIZ = i;
        this.LIZIZ = toastDetail;
    }
}
