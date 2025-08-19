package X;

import com.ss.android.ugc.aweme.ml.api.SmartOHRService;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13B2, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13B2 {
    public static InterfaceC912630ZkQ LIZ;
    public static final SmartOHRService LIZIZ = C1212510hY6.LIZ;
    public static final C13B1 LIZJ = new InterfaceC200061139k() { // from class: X.13B1
        @Override // X.InterfaceC200061139k
        public final void LIZ() {
            InterfaceC912630ZkQ interfaceC912630ZkQ = C13B2.LIZ;
            if (interfaceC912630ZkQ != null) {
                interfaceC912630ZkQ.LIZ();
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("OHRcallback");
            }
        }

        @Override // X.InterfaceC200061139k
        public final void LIZIZ(C962250b2S result) {
            Intrinsics.checkNotNullParameter(result, "result");
            Map<String, Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("confidence", Float.valueOf(result.LIZIZ())), TuplesKt.to("hand", Integer.valueOf(result.LIZ())), TuplesKt.to("leftPercent", Float.valueOf(result.LIZ)), TuplesKt.to("rightPercent", Float.valueOf(result.LIZIZ)));
            InterfaceC912630ZkQ interfaceC912630ZkQ = C13B2.LIZ;
            if (interfaceC912630ZkQ != null) {
                interfaceC912630ZkQ.LIZIZ(mapMapOf);
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("OHRcallback");
            }
        }
    };
}
