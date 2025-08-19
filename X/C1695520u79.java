package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService;
import com.ss.android.ugc.aweme.exp.PlayletPerfDegradeExp;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u79, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695520u79 implements InterfaceC8180031j {
    public C1695330u6q LIZ;
    public Map<String, String> LIZIZ;
    public C909680Zff LIZJ;

    @Override // X.C1CZL
    public final void LIZ() {
    }

    @Override // X.C1CZL
    public final void LJFF() {
    }

    @Override // X.C1CZL
    public final void LJII() {
    }

    @Override // X.C1CZL
    public final void LJIIL(float f, long j) {
    }

    @Override // X.C1CZL
    public final void onHide() {
    }

    @Override // X.C1CZL
    public final void onShow() {
    }

    @Override // X.C1CZL
    public final void release() {
    }

    @Override // X.C1CZL
    public final void LJIIJ(C1CZZ paymentDataProvider) {
        Intrinsics.checkNotNullParameter(paymentDataProvider, "paymentDataProvider");
        this.LIZ = paymentDataProvider.LIZ;
        this.LIZIZ = paymentDataProvider.LJFF;
        this.LIZJ = paymentDataProvider.LIZJ;
    }

    @Override // X.InterfaceC8180031j
    public final void LJIILJJIL(final String eventType, final Map<String, ? extends Object> map, final Map<String, String> map2) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (PlayletPerfDegradeExp.LIZ().LJFF()) {
            QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.036d
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIJJLI(eventType, map, map2);
                }
            });
        } else {
            LJIJJLI(eventType, map, map2);
        }
    }

    public final void LJIJJLI(String str, Map<String, ? extends Object> map, Map<String, String> map2) {
        String str2;
        C2236651CZg c2236651CZgLIZ;
        C2236651CZg c2236651CZgLIZ2;
        C2236651CZg c2236651CZgLIZ3;
        C2236651CZg c2236651CZgLIZ4;
        String str3;
        C2236651CZg c2236651CZgLIZ5;
        IEntertainApiMobService iEntertainApiMobService;
        Map mapLJJIJIIJIL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map2 != null) {
            linkedHashMap.putAll(map2);
        }
        Map<String, String> map3 = this.LIZIZ;
        if (map3 != null) {
            linkedHashMap.putAll(map3);
        }
        C1695330u6q c1695330u6q = this.LIZ;
        ServiceManager serviceManager = ServiceManager.get();
        Integer num = null;
        if (serviceManager != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null && (mapLJJIJIIJIL = iEntertainApiMobService.LJJIJIIJIL(str, null, c1695330u6q)) != null) {
            linkedHashMap.putAll(mapLJJIJIIJIL);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (map != null) {
            linkedHashMap2.putAll(map);
        }
        C909680Zff c909680Zff = this.LIZJ;
        if (c909680Zff != null && (c2236651CZgLIZ5 = c909680Zff.LIZ()) != null && (c2236651CZgLIZ5 instanceof C2236661CZh)) {
            str2 = "try";
        } else {
            C909680Zff c909680Zff2 = this.LIZJ;
            if (c909680Zff2 != null && (c2236651CZgLIZ4 = c909680Zff2.LIZ()) != null && (c2236651CZgLIZ4 instanceof C2236671CZi)) {
                str2 = "watch";
            } else {
                C909680Zff c909680Zff3 = this.LIZJ;
                if (c909680Zff3 != null && (c2236651CZgLIZ3 = c909680Zff3.LIZ()) != null && (c2236651CZgLIZ3 instanceof C2236691CZk) && ((C2236691CZk) c2236651CZgLIZ3).LIZIZ == 1) {
                    str2 = "tryend";
                } else {
                    C909680Zff c909680Zff4 = this.LIZJ;
                    if (c909680Zff4 != null && (c2236651CZgLIZ2 = c909680Zff4.LIZ()) != null && (c2236651CZgLIZ2 instanceof C2236691CZk) && ((C2236691CZk) c2236651CZgLIZ2).LIZIZ == 2) {
                        str2 = "watchend";
                    } else {
                        C909680Zff c909680Zff5 = this.LIZJ;
                        if (c909680Zff5 != null && (c2236651CZgLIZ = c909680Zff5.LIZ()) != null && (c2236651CZgLIZ instanceof C2236681CZj)) {
                            str2 = "success";
                        } else {
                            str2 = "";
                        }
                    }
                }
            }
        }
        linkedHashMap2.put("ce_watch_status", str2);
        C1695330u6q c1695330u6q2 = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaymentTraceAbility[");
        sb.append(hashCode());
        sb.append("][");
        C1695330u6q c1695330u6q3 = this.LIZ;
        if (c1695330u6q3 != null) {
            str3 = c1695330u6q3.LIZ;
        } else {
            str3 = null;
        }
        sb.append(str3);
        sb.append("][");
        C1695330u6q c1695330u6q4 = this.LIZ;
        if (c1695330u6q4 != null) {
            num = c1695330u6q4.LIZLLL;
        }
        sb.append(num);
        sb.append(']');
        C1695430u70.LJII(str, c1695330u6q2, linkedHashMap2, linkedHashMap, StringBuilderCache.release(sb));
    }
}
