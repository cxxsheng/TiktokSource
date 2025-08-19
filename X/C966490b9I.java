package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0b9I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966490b9I {
    public static final List<Integer> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{6, 12, 14, 17});

    @SerializedName("cache_effective_period")
    public long LIZ;

    @SerializedName("strict_cache_card_type")
    public List<Integer> LIZIZ;

    public final long LIZ() {
        return this.LIZ;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZIZ;
    }

    public C966490b9I() {
        this(604800000L, null);
    }

    public C966490b9I(long j, List<Integer> list) {
        this.LIZ = j;
        this.LIZIZ = list;
    }
}
