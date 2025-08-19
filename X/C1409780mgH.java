package X;

import android.os.Bundle;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mgH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1409780mgH extends AbstractC1409770mgG<C1409790mgI, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1409790mgI params = (C1409790mgI) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = params.LIZ();
        if (strLIZ != null && strLIZ.length() != 0) {
            ((IMiddlewareHostAction) ServiceManager.LJIIJ(IMiddlewareHostAction.class)).handleSchema(context.getContext(), params.LIZ(), new Bundle());
        }
    }
}
