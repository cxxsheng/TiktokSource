package X;

import com.bytedance.android.livesdk.log.ContextTraceLogger;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bwt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308840Bwt implements InterfaceC2359281HGx {
    public static final C308840Bwt a = new C308840Bwt();
    public static final ContextTraceLogger b = new ContextTraceLogger("DislikeParamsInjector", null);

    @Override // X.InterfaceC2359281HGx
    public final void A1() {
    }

    @Override // X.InterfaceC2359281HGx
    public final void LJJJLIIL() {
    }

    @Override // X.InterfaceC2359281HGx
    public final void f9(String eventName, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual(eventName, "livesdk_dislike")) {
            params.put("source_page", "native");
            b.d("inject source_page native");
        }
    }
}
