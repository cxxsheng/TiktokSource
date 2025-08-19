package X;

import com.bytedance.gamecp.cloudgame_impl.helper.CloudGamePayHelper;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.125m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197411125m {
    public final ConcurrentHashMap<String, Integer> LIZ = new ConcurrentHashMap<>();
    public final /* synthetic */ CloudGamePayHelper LIZIZ;

    public final boolean LIZ() {
        Collection<Integer> collectionValues = this.LIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        if (collectionValues.isEmpty()) {
            return false;
        }
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            if (((Integer) it.next()).intValue() > 0) {
                return true;
            }
        }
        return false;
    }

    public final void LIZIZ() {
        InterfaceC197421125w interfaceC197421125w;
        C124V c124vLIZ;
        String strName;
        if (LIZ()) {
            C1EWE.LIZIZ(4, "LiveCloudGamePay", "上报销毁时存在云游戏支付页的情况");
            ConcurrentHashMap<String, Integer> concurrentHashMap = this.LIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Integer> entry : concurrentHashMap.entrySet()) {
                if (entry.getValue().intValue() > 0) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            CloudGamePayHelper cloudGamePayHelper = this.LIZIZ;
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                Object key = entry2.getKey();
                int iIntValue = ((Number) entry2.getValue()).intValue();
                for (int i = 0; i < iIntValue; i++) {
                    Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("out_order_id", key));
                    AnonymousClass1258 anonymousClass1258 = cloudGamePayHelper.LJIIJ;
                    if (anonymousClass1258 != null && (interfaceC197421125w = anonymousClass1258.LIZ) != null && (c124vLIZ = C127B.LIZ(interfaceC197421125w)) != null && (strName = c124vLIZ.LIZLLL.name()) != null) {
                        mapMutableMapOf.put("cloud_game_state", strName);
                    }
                    mapMutableMapOf.putAll(cloudGamePayHelper.LIZ());
                    C124M c124m = cloudGamePayHelper.LIZLLL;
                    if (c124m != null) {
                        c124m.LIZLLL("pending_wallet_pay_when_close", mapMutableMapOf);
                    }
                    C124W c124w = cloudGamePayHelper.LJ;
                    if (c124w != null) {
                        C197386124n c197386124n = c124w.f3999m;
                        c197386124n.getClass();
                        c197386124n.LIZ.LJL("livesdk_cg_pending_wallet_page", mapMutableMapOf);
                    }
                }
            }
        }
        this.LIZ.clear();
    }

    public C197411125m(CloudGamePayHelper cloudGamePayHelper) {
        this.LIZIZ = cloudGamePayHelper;
    }

    public final synchronized void LIZLLL(String orderId) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        ConcurrentHashMap<String, Integer> concurrentHashMap = this.LIZ;
        Integer num = concurrentHashMap.get(orderId);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        concurrentHashMap.put(orderId, Integer.valueOf(iIntValue + 1));
        CloudGamePayHelper cloudGamePayHelper = this.LIZIZ;
        C124M c124m = cloudGamePayHelper.LIZLLL;
        if (c124m != null) {
            Map<String, String> mapLIZ = cloudGamePayHelper.LIZ();
            mapLIZ.put("out_order_id", orderId);
            c124m.LIZLLL("show_wallet_page", mapLIZ);
        }
    }

    public final synchronized void LIZJ(String orderId) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Integer num = this.LIZ.get(orderId);
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue > 1) {
                this.LIZ.put(orderId, Integer.valueOf(iIntValue - 1));
            } else {
                this.LIZ.remove(orderId);
            }
        }
        CloudGamePayHelper cloudGamePayHelper = this.LIZIZ;
        C124M c124m = cloudGamePayHelper.LIZLLL;
        if (c124m != null) {
            Map<String, String> mapLIZ = cloudGamePayHelper.LIZ();
            mapLIZ.put("out_order_id", orderId);
            c124m.LIZLLL("close_wallet_page", mapLIZ);
        }
    }
}
