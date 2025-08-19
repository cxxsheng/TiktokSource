package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0nYv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1443660nYv {
    public static final C1443660nYv LIZJ = new C1443660nYv();

    @SerializedName("enabled")
    public boolean LIZ;

    @SerializedName("mode_list")
    public List<C1443780nZ7> LIZIZ;

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final List<C1443780nZ7> LIZ() {
        List<C1443780nZ7> list = this.LIZIZ;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }
}
