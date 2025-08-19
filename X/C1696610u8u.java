package X;

import com.bytedance.ies.hunter.cache.HunterCachePool;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u8u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1696610u8u extends C1696590u8s {
    public final C1696580u8r Yk1() {
        return new C1696580u8r(this) { // from class: X.0u8p
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "listener");
            }

            @Override // X.C1696580u8r
            public final C1696450u8e LIZ(XReadableMap xReadableMap) {
                if (xReadableMap == null) {
                    return new C1696550u8o();
                }
                C1696550u8o c1696550u8o = new C1696550u8o();
                c1696550u8o.LIZ = xReadableMap.getString("a_id");
                c1696550u8o.LJ = xReadableMap.getString("content_id");
                c1696550u8o.LIZJ = xReadableMap.getInt("order_type");
                c1696550u8o.LIZIZ = xReadableMap.getString("containerID");
                XReadableArray array = xReadableMap.getArray("unlock_episodes");
                List arrayList = null;
                if (array != null) {
                    arrayList = array.toList();
                }
                if (!(arrayList instanceof List) || arrayList == null) {
                    arrayList = new ArrayList();
                }
                c1696550u8o.LIZLLL = arrayList;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aid: ");
                sb.append(c1696550u8o.LIZ);
                sb.append(" seriesId: ");
                sb.append(c1696550u8o.LJ);
                sb.append(" type: ");
                sb.append(c1696550u8o.LIZJ);
                ALog.i("SeriesPayJsEventSubscriber", StringBuilderCache.release(sb));
                return c1696550u8o;
            }
        };
    }

    public C1696610u8u() {
        new HunterCachePool(0, 3, 0);
    }
}
