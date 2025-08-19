package X;

import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pcK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522650pcK extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "getVideoShowTime";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, final InterfaceC1565110qio iReturn) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        EventBusWrapper.post(new C1971807hB(new InterfaceC1668750tPy() { // from class: X.0pcJ
            @Override // X.InterfaceC1668750tPy
            public final void LIZ(long j, String from) {
                Intrinsics.checkNotNullParameter(from, "from");
                if (j == -1) {
                    iReturn.onFailed(0, "video start time not record");
                } else {
                    iReturn.onSuccess(new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("show_time", Long.valueOf(System.currentTimeMillis() - j)))));
                }
            }
        }));
    }
}
