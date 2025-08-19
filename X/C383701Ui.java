package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Ui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C383701Ui {

    @SerializedName("code")
    public final long LIZ;

    @SerializedName("msg")
    public final String LIZIZ;

    @SerializedName("data")
    public final C594050NBo LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C383701Ui)) {
            return false;
        }
        C383701Ui c383701Ui = (C383701Ui) obj;
        return this.LIZ == c383701Ui.LIZ && Intrinsics.areEqual(this.LIZIZ, c383701Ui.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c383701Ui.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C594050NBo c594050NBo = this.LIZJ;
        return iHashCode + (c594050NBo != null ? c594050NBo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcomMobileWidgetResponse(code=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C383701Ui() {
        this(-1L, null, null);
    }

    public C383701Ui(long j, String str, C594050NBo c594050NBo) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = c594050NBo;
    }
}
