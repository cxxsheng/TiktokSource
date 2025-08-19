package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0iWR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249920iWR {

    @SerializedName("bridge_validate_list")
    public final List<String> LIZ;

    @SerializedName("bridge_free_list")
    public final List<String> LIZIZ;

    @SerializedName("bridge_report_list")
    public final List<String> LIZJ;

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public C1249920iWR() {
        this(null, null, null);
    }

    public C1249920iWR(List<String> list, List<String> list2, List<String> list3) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
    }
}
