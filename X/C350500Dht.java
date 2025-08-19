package X;

import com.bytedance.android.ec.model.order.IBuyNowQuery;
import com.bytedance.android.shopping.data.api.IChainMonitor;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0Dht, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350500Dht {
    public static final C350490Dhs LIZJ = new C350490Dhs();
    public static final Map<String, C350500Dht> LIZLLL = new LinkedHashMap();
    public final C350460Dhp LIZ;
    public final C353770DnA LIZIZ;

    public C350500Dht(String str, IBuyNowQuery iBuyNowQuery, IChainMonitor iChainMonitor) {
        this.LIZ = new C350460Dhp(str, iBuyNowQuery, iChainMonitor);
        this.LIZIZ = new C353770DnA(str);
    }
}
