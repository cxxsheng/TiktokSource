package X;

import android.net.Uri;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.shopping.orderlist.common.monitor.business.OrderCommonBusinessMonitor;
import com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.OrderCommonFirstScreenMonitor;
import com.bytedance.android.shopping.orderlist.common.monitor.fps.OrderCommonFpsMonitor;
import com.bytedance.android.shopping.orderlist.common.monitor.skeleton.OrderCommonSkeletonMonitor;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0E05, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E05 {
    public static final Map<String, C0E05> LJFF = new LinkedHashMap();
    public final OrderCommonFirstScreenMonitor LIZ;
    public final OrderCommonFpsMonitor LIZIZ;
    public OrderCommonBusinessMonitor LIZJ;
    public C0E06 LIZLLL;
    public OrderCommonSkeletonMonitor LJ;

    public C0E05(String str, MonitorScenes monitorScenes, Uri uri) {
        this.LIZ = new OrderCommonFirstScreenMonitor(str, uri);
        this.LIZIZ = new OrderCommonFpsMonitor(monitorScenes);
    }
}
