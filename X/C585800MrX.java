package X;

import android.view.View;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MrX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C585800MrX extends C0N0J {
    public final C0N15 d;
    public final C0N2I e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C585800MrX(C0N15 manager, C0N2I c0n2i) {
        super("ec.popup_dismiss");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.d = manager;
        this.e = c0n2i;
    }

    @Override // X.C0N0J
    public final Pair<Boolean, String> LIZIZ(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
        String str;
        boolean z;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(result, "result");
        Object obj = params.get("container_id");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        View engineView = bridgeContext.getEngineView();
        if (str != null && engineView != null) {
            if (Intrinsics.areEqual(str, "self")) {
                C0N2I c0n2i = this.e;
                if (c0n2i != null) {
                    this.d.LIZLLL(c0n2i);
                }
                if (this.e != null) {
                    z = true;
                } else {
                    z = false;
                }
                return TuplesKt.to(Boolean.valueOf(z), null);
            }
            this.d.LLL(str);
            return TuplesKt.to(Boolean.TRUE, null);
        }
        return TuplesKt.to(Boolean.FALSE, null);
    }
}
