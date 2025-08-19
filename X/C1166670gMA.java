package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0gMA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166670gMA {

    @SerializedName("is_open")
    public final boolean LIZ = true;

    @SerializedName("source")
    public final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{UGCMonitor.EVENT_COMMENT, "bottom_search_bar", "detail_page"});

    @SerializedName("should_guide")
    public final boolean LIZJ = true;

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }
}
