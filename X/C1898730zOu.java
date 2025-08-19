package X;

import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0zOu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898730zOu {
    public static final C1898730zOu LIZ = new C1898730zOu();
    public static final ConcurrentHashMap<InterfaceC1898750zOw, InterfaceC1898710zOs> LIZIZ = new ConcurrentHashMap<>();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0zOv, java.lang.Object] */
    public final void LIZ(final InterfaceC1898750zOw cubeBroadcastReceiver) {
        Intrinsics.checkNotNullParameter(cubeBroadcastReceiver, "cubeBroadcastReceiver");
        ?? r1 = new InterfaceC1898710zOs() { // from class: X.0zOv
            @Override // X.InterfaceC1898710zOs
            public void onBulletBroadcastEvent(String event, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(event, "event");
                cubeBroadcastReceiver.LIZ(new C714150Rt4(event, jSONObject));
            }
        };
        LIZIZ.put(cubeBroadcastReceiver, r1);
        HostServiceUtilsKt.LJIILIIL().LIZIZ(r1);
    }

    public final void LIZIZ(InterfaceC1898750zOw cubeBroadcastReceiver) {
        Intrinsics.checkNotNullParameter(cubeBroadcastReceiver, "cubeBroadcastReceiver");
        InterfaceC1898710zOs interfaceC1898710zOsRemove = LIZIZ.remove(cubeBroadcastReceiver);
        if (interfaceC1898710zOsRemove != null) {
            HostServiceUtilsKt.LJIILIIL().LIZ(interfaceC1898710zOsRemove);
        }
    }
}
