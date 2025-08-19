package X;

import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.perf.YataRefreshPerfMonitor;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dv9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C358720Dv9 extends C0E64 {
    public final CartViewModel LIZ;
    public final YaTaInstance LIZIZ;

    @Override // X.C0E64
    public final C0E66 LIZJ(C0E62 input) {
        String key;
        Intrinsics.checkNotNullParameter(input, "input");
        C0E6Y c0e6yLJIJI = input.LJIJI();
        if (c0e6yLJIJI != null) {
            key = c0e6yLJIJI.getKey();
        } else {
            key = null;
        }
        C358740DvB c358740DvB = this.LIZ.a;
        if (key != null && c358740DvB != null) {
            Boolean value = Boolean.TRUE;
            Intrinsics.checkNotNullParameter(value, "value");
            if (((LinkedHashMap) c358740DvB.LIZIZ).get(key) == null) {
                c358740DvB.LIZIZ.put(key, new HashMap());
            }
            Map map = (Map) ((LinkedHashMap) c358740DvB.LIZIZ).get(key);
            if (map != null) {
                map.put("counter_active", value);
            }
        }
        C360400Dxr c360400Dxr = C360400Dxr.LIZ;
        C360400Dxr.LIZJ(this.LIZ, "CartChangeCounterActive", new Runnable() { // from class: X.0Dv8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ.LJIJJLI(null, Strategy.Adjust.INSTANCE, new YataRefreshPerfMonitor(System.currentTimeMillis(), "biz_cart_change_counter"), null);
            }
        }, null);
        return C0E67.LIZJ(false, null, null, 7);
    }

    public C358720Dv9(CartViewModel cartViewModel, YaTaInstance instance) {
        Intrinsics.checkNotNullParameter(cartViewModel, "cartViewModel");
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.LIZ = cartViewModel;
        this.LIZIZ = instance;
    }
}
