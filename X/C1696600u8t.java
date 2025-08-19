package X;

import com.bytedance.ies.hunter.cache.HunterCachePool;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u8t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1696600u8t extends C1696590u8s {
    public final C1696580u8r Yk1() {
        return new C1696580u8r(this) { // from class: X.0u8q
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "listener");
            }

            @Override // X.C1696580u8r
            public final C1696450u8e LIZ(XReadableMap xReadableMap) {
                if (xReadableMap == null) {
                    return new C1696620u8v();
                }
                C1696620u8v c1696620u8v = new C1696620u8v();
                c1696620u8v.LIZ = xReadableMap.getString("a_id");
                c1696620u8v.LJ = xReadableMap.getString("mix_id");
                c1696620u8v.LIZJ = xReadableMap.getInt("order_type");
                c1696620u8v.LIZIZ = xReadableMap.getString("containerID");
                XReadableArray array = xReadableMap.getArray("unlock_episodes");
                List arrayList = null;
                if (array != null) {
                    arrayList = array.toList();
                }
                if (!(arrayList instanceof List) || arrayList == null) {
                    arrayList = new ArrayList();
                }
                c1696620u8v.LIZLLL = arrayList;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aid: ");
                sb.append(c1696620u8v.LIZ);
                sb.append(" mixId: ");
                sb.append(c1696620u8v.LJ);
                sb.append(" type: ");
                sb.append(c1696620u8v.LIZJ);
                ALog.i("MixPayJsEventSubscriber", StringBuilderCache.release(sb));
                return c1696620u8v;
            }
        };
    }

    public C1696600u8t() {
        new HunterCachePool(0, 3, 0);
    }
}
