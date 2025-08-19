package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.0FmC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404130FmC {

    @SerializedName("config")
    public final Map<String, Map<String, C576760Mcx>> LIZ;

    public final Map<String, Map<String, C576760Mcx>> LIZ() {
        return this.LIZ;
    }

    public C404130FmC() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C404130FmC(Map<String, ? extends Map<String, C576760Mcx>> map) {
        this.LIZ = map;
    }
}
