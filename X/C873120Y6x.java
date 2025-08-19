package X;

import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y6x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C873120Y6x {
    public final ItemMobParam LIZ;
    public final Map<String, Object> LIZIZ;
    public final int LIZJ;
    public final Map<String, Object> LIZLLL;

    public C873120Y6x(ItemMobParam itemMobParam, Map<String, ? extends Object> map, int i) {
        Map<String, Object> map2;
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        this.LIZ = itemMobParam;
        this.LIZIZ = map;
        this.LIZJ = i;
        CharSequence charSequence = itemMobParam.LJJIIJZLJL.get("logpb");
        if (charSequence instanceof Map) {
            map2 = (Map) charSequence;
        } else {
            map2 = null;
        }
        this.LIZLLL = map2;
    }
}
