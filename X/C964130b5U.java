package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b5U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964130b5U {

    @SerializedName("amount")
    public List<Integer> LIZ;

    @SerializedName("unit")
    public List<String> LIZIZ;

    public C964130b5U(List<Integer> amountList, List<String> unitList) {
        Intrinsics.checkNotNullParameter(amountList, "amountList");
        Intrinsics.checkNotNullParameter(unitList, "unitList");
        this.LIZ = amountList;
        this.LIZIZ = unitList;
    }
}
