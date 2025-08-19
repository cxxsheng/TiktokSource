package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dcd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347240Dcd {

    @SerializedName("load_more_offset_item")
    public final int LIZ;

    @SerializedName("error_msg")
    public final String LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C347240Dcd) {
            return CheckNpe.checkEqual(((C347240Dcd) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoadMoreInfo:%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C347240Dcd() {
        this(4, "部分商品加载失败，请重试");
    }

    public C347240Dcd(int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.LIZ = i;
        this.LIZIZ = errorMsg;
    }
}
