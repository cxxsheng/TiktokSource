package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0zxl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920340zxl {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("retry_status_codes")
    public List<Integer> LIZIZ = CollectionsKt__CollectionsJVMKt.listOf(4);

    @SerializedName("retry_error_codes")
    public List<Integer> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{-199, -100, -2, -21, -101, -102, -103, -109, -197});

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZJ;
    }

    public final List<Integer> LIZJ() {
        return this.LIZIZ;
    }
}
