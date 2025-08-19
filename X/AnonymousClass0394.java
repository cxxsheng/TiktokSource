package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0394, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0394 {

    @SerializedName("disable_rule_config")
    public final Map<String, List<String>> LIZ;

    public final Map<String, List<String>> LIZ() {
        return this.LIZ;
    }

    public AnonymousClass0394() {
        this(MapsKt__MapsKt.emptyMap());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnonymousClass0394(Map<String, ? extends List<String>> map) {
        this.LIZ = map;
    }
}
