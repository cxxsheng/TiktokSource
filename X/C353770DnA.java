package X;

import com.bytedance.android.shopping.buynow.monitor.param.BuyNowOrderNode;
import com.bytedance.android.shopping.buynow.tracker.BuyNowLog;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS53S0200100_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DnA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C353770DnA {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Map<String, Object> LJFF;
    public final ConcurrentHashMap<BuyNowOrderNode, Long> LJI;
    public JSONObject LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public final List<BuyNowOrderNode> LJIIJ;

    public final String LIZIZ() {
        return (String) this.LIZLLL.getValue();
    }

    public C353770DnA(String bizCode) {
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        this.LIZ = "ies_ecommerce_fe_custom_log";
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BuyNowOrderMonitor_");
        sb.append("ies_ecommerce_fe_custom_log");
        this.LIZIZ = StringBuilderCache.release(sb);
        this.LIZJ = "a1.b7411.c5642.d1959";
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 501));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 502));
        this.LJFF = new LinkedHashMap();
        this.LJI = new ConcurrentHashMap<>();
        this.LJIIJ = CollectionsKt__CollectionsKt.listOf((Object[]) new BuyNowOrderNode[]{BuyNowOrderNode.INITIAL, BuyNowOrderNode.REQUEST_START, BuyNowOrderNode.REQUEST_END, BuyNowOrderNode.STANDARD_RENDER_START, BuyNowOrderNode.STANDARD_RENDER_END});
    }

    public final void LIZJ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!((Map) this.LJ.getValue()).containsKey(key)) {
            return;
        }
        ((Map) this.LJ.getValue()).put(key, obj);
    }

    public final void LIZ(BuyNowOrderNode node, long j) {
        InterfaceC338530D8u interfaceC338530D8u;
        InterfaceC338530D8u interfaceC338530D8u2;
        JSONObject jSONObject;
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(node, "node");
        if (!this.LJIIIZ && !this.LJIIIIZZ) {
            if (this.LJI.contains(node)) {
                this.LJIIIIZZ = true;
                return;
            }
            this.LJI.put(node, Long.valueOf(j));
            if (node == BuyNowOrderNode.END) {
                Lazy lazy = BuyNowLog.LIZ;
                String str = this.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("add node: ");
                sb.append(node.getValue());
                sb.append(" 查单完成，上报埋点");
                BuyNowLog.LIZ(str, StringBuilderCache.release(sb));
                JSONObject jSONObject2 = this.LJII;
                if (jSONObject2 != null && jSONObject2.length() != 0 && (jSONObject = this.LJII) != null && (itKeys = jSONObject.keys()) != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONObject jSONObject3 = this.LJII;
                        if (jSONObject3 != null) {
                            Long lValueOf = Long.valueOf(jSONObject3.optLong(next, 0L));
                            if (lValueOf.longValue() > 0) {
                                long jLongValue = lValueOf.longValue();
                                InterfaceC338530D8u interfaceC338530D8u3 = C0E5M.LIZ.get(LIZIZ());
                                if (interfaceC338530D8u3 != null) {
                                    Intrinsics.checkNotNull(next);
                                    interfaceC338530D8u3.LIZIZ(Long.valueOf(jLongValue), next);
                                }
                            }
                        }
                    }
                }
                for (Map.Entry<String, String> entry : C346410DbI.LIZ.entrySet()) {
                    String value = entry.getValue();
                    InterfaceC338530D8u interfaceC338530D8u4 = C0E5M.LIZ.get(LIZIZ());
                    if (interfaceC338530D8u4 != null) {
                        interfaceC338530D8u4.LIZIZ(value, entry.getKey());
                    }
                }
                Map<String, Object> map = this.LJFF;
                if (map != null) {
                    for (Map.Entry entry2 : ((LinkedHashMap) map).entrySet()) {
                        Object value2 = entry2.getValue();
                        if (value2 != null && (interfaceC338530D8u2 = C0E5M.LIZ.get(LIZIZ())) != null) {
                            interfaceC338530D8u2.LIZIZ(value2, (String) entry2.getKey());
                        }
                    }
                }
                for (Map.Entry entry3 : ((Map) this.LJ.getValue()).entrySet()) {
                    Object value3 = entry3.getValue();
                    if (value3 != null && (interfaceC338530D8u = C0E5M.LIZ.get(LIZIZ())) != null) {
                        interfaceC338530D8u.LIZIZ(value3.toString(), (String) entry3.getKey());
                    }
                }
                InterfaceC338530D8u interfaceC338530D8u5 = C0E5M.LIZ.get(LIZIZ());
                if (interfaceC338530D8u5 != null) {
                    interfaceC338530D8u5.report();
                }
                this.LJIIIZ = true;
                return;
            }
            if (this.LJIIJ.contains(node)) {
                if (node == BuyNowOrderNode.STANDARD_RENDER_END) {
                    HandlerC361100Dyz handlerC361100Dyz = C350510Dhu.LIZ;
                    C350510Dhu.LIZ(new ALambdaS53S0200100_7(this, node, j, 0));
                    return;
                } else {
                    InterfaceC338530D8u interfaceC338530D8u6 = C0E5M.LIZ.get(LIZIZ());
                    if (interfaceC338530D8u6 == null) {
                        return;
                    }
                    interfaceC338530D8u6.LIZJ(j, node.getValue());
                    return;
                }
            }
            InterfaceC338530D8u interfaceC338530D8u7 = C0E5M.LIZ.get(LIZIZ());
            if (interfaceC338530D8u7 == null) {
                return;
            }
            interfaceC338530D8u7.LIZIZ(Long.valueOf(j), node.getValue());
        }
    }
}
