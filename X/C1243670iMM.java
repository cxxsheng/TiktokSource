package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0iMM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243670iMM {

    @SerializedName("tags")
    public final List<String> LIZ;

    @SerializedName("sample_rate")
    public final Map<String, Integer> LIZIZ;

    @SerializedName("priority")
    public final Map<String, Integer> LIZJ;

    public final Map<String, Integer> LIZ() {
        return this.LIZJ;
    }

    public final Map<String, Integer> LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZ;
    }

    public C1243670iMM() {
        this(CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap());
    }

    public C1243670iMM(List<String> list, Map<String, Integer> map, Map<String, Integer> map2) {
        this.LIZ = list;
        this.LIZIZ = map;
        this.LIZJ = map2;
    }
}
