package X;

import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y7P, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y7P {
    public final ItemMobParam LIZ;
    public final Map<String, Object> LIZIZ;
    public final String LIZJ;

    public final String LIZ() {
        String str = this.LIZ.LJJIIJZLJL.get("search_result_id");
        if (str == null) {
            return "";
        }
        return str;
    }

    public C0Y7P(ItemMobParam itemMobParam, Map map) {
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        this.LIZ = itemMobParam;
        this.LIZIZ = map;
        this.LIZJ = itemMobParam.LJJIIJZLJL.get("log_pb");
    }
}
