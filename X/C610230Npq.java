package X;

import com.bytedance.android.window.shop.eventcard.handler.LynxABReadHandler;
import com.bytedance.android.window.shop.eventcard.handler.LynxCallEventHandler;
import com.bytedance.android.window.shop.eventcard.handler.LynxNativeDBHandler;
import com.bytedance.android.window.shop.eventcard.handler.LynxPreferenceHandler;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Npq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C610230Npq {
    public final ECWindowViewModel LIZ;
    public final C01ZL LIZIZ;
    public final LynxCallEventHandler LIZJ;
    public final Map<Integer, InterfaceC610270Npu> LIZLLL;

    public final Map<String, Object> LIZ(Map<String, ? extends Object> map) {
        int iIntValue;
        Integer num;
        Object obj = map.get("event_type");
        if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        InterfaceC610270Npu interfaceC610270Npu = this.LIZLLL.get(Integer.valueOf(iIntValue));
        if (interfaceC610270Npu == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return interfaceC610270Npu.LIZ(iIntValue, map);
    }

    public C610230Npq(ECWindowViewModel shopViewModel) {
        Intrinsics.checkNotNullParameter(shopViewModel, "shopViewModel");
        this.LIZ = shopViewModel;
        C01ZL c01zl = new C01ZL();
        this.LIZIZ = c01zl;
        LynxCallEventHandler lynxCallEventHandler = new LynxCallEventHandler(shopViewModel);
        this.LIZJ = lynxCallEventHandler;
        this.LIZLLL = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(1, lynxCallEventHandler), TuplesKt.to(3, c01zl), TuplesKt.to(5, LynxPreferenceHandler.LIZ), TuplesKt.to(6, LynxABReadHandler.LIZ), TuplesKt.to(7, LynxNativeDBHandler.LIZ));
    }
}
