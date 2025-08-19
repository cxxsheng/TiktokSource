package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.0y7i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class CallableC1849630y7i<V> implements Callable {
    public static final CallableC1849630y7i<V> a = new CallableC1849630y7i<>();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C1849620y7h c1849620y7h = C1849620y7h.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("关系组存储至本地 ");
        Map<String, C1081890e9Q> map = C1849620y7h.LIZJ;
        sb.append(map);
        C1849620y7h.LJI(StringBuilderCache.release(sb));
        GsonUtil.LIZ.getClass();
        C1849620y7h.LIZJ().storeString("social_network_each_group_show_info", GsonProtectorUtils.toJson(GsonUtil.LIZJ(), map));
        return Unit.INSTANCE;
    }
}
