package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0pe5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1523740pe5 {

    @SerializedName("cid_list")
    public final List<String> LIZ;

    @SerializedName("only_verify_main_template")
    public final boolean LIZIZ;

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C1523740pe5() {
        this(null, true);
    }

    public C1523740pe5(List<String> list, boolean z) {
        this.LIZ = list;
        this.LIZIZ = z;
    }
}
