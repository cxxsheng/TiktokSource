package X;

import com.bytedance.android.ec.model.order.IBuyNowQuery;
import com.bytedance.android.shopping.data.api.IChainMonitor;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dhs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350490Dhs {
    public static C350500Dht LIZ(String str) {
        if (str != null && str.length() != 0) {
            return (C350500Dht) ((LinkedHashMap) C350500Dht.LIZLLL).get(str);
        }
        return null;
    }

    public final synchronized C350500Dht LIZIZ(String sessionId, String bizCode, IBuyNowQuery schemaQuery, IChainMonitor iChainMonitor) {
        C350500Dht c350500Dht;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        Intrinsics.checkNotNullParameter(schemaQuery, "schemaQuery");
        c350500Dht = new C350500Dht(bizCode, schemaQuery, iChainMonitor);
        C350500Dht.LIZLLL.put(sessionId, c350500Dht);
        return c350500Dht;
    }
}
