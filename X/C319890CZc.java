package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.0CZc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319890CZc {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("support_filter_appid_msg")
    public final Map<String, List<Integer>> LIZIZ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final Map<String, List<Integer>> LIZIZ() {
        return this.LIZIZ;
    }

    public C319890CZc() {
        this(false, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C319890CZc(boolean z, Map<String, ? extends List<Integer>> map) {
        this.LIZ = z;
        this.LIZIZ = map;
    }
}
