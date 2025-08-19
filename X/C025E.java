package X;

import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.025E, reason: invalid class name */
/* loaded from: classes.dex */
public final class C025E {

    @SerializedName("events")
    public final Set<String> LIZ;

    @SerializedName("filters")
    public final Map<String, List<Map<String, String>>> LIZIZ;

    public C025E() {
        this(new LinkedHashSet(), new LinkedHashMap());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C025E(Set<String> set, Map<String, ? extends List<? extends Map<String, String>>> map) {
        this.LIZ = set;
        this.LIZIZ = map;
    }
}
