package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KaU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C524270KaU {
    public final /* synthetic */ AbstractC524260KaT LIZ;
    public final /* synthetic */ XBridgeMethod.Callback LIZIZ;

    public C524270KaU(AbstractC524260KaT abstractC524260KaT, XBridgeMethod.Callback callback) {
        this.LIZ = abstractC524260KaT;
        this.LIZIZ = callback;
    }

    public final void LIZ(C524290KaW result, String msg) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(msg, "msg");
        onSuccess(this.LIZIZ, new LinkedHashMap(), msg);
    }
}
