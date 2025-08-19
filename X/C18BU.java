package X;

import com.ss.android.ugc.aweme.c2page.common.config.IC2FeedConfigService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18BU, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18BU {
    public static final /* synthetic */ C18BU LIZ = new C18BU();
    public static final Map<String, InterfaceC21284918Bg> LIZIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set services = ServiceManager.get().getServices(IC2FeedConfigService.class, true);
        Intrinsics.checkNotNullExpressionValue(services, "getServices(...)");
        Iterator it = services.iterator();
        while (it.hasNext()) {
            InterfaceC21284918Bg c2FeedConfigProvider = ((IC2FeedConfigService) it.next()).getC2FeedConfigProvider();
            linkedHashMap.put(c2FeedConfigProvider.getId(), c2FeedConfigProvider);
        }
        LIZIZ = linkedHashMap;
    }
}
