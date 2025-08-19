package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0v05, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1729580v05 {

    @SerializedName("morning")
    public final List<String> LIZ = CollectionsKt__CollectionsJVMKt.listOf("早");

    @SerializedName("afternoon")
    public final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"午", "吃"});

    @SerializedName("evening")
    public final List<String> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"晚", "吃"});

    @SerializedName("night")
    public final List<String> LIZLLL = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"晚", "睡"});

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZJ() {
        return this.LIZ;
    }

    public final List<String> LIZLLL() {
        return this.LIZLLL;
    }
}
