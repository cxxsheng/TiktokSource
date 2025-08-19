package X;

import android.text.TextUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mgj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1410060mgj extends AbstractC1410050mgi<C1410070mgk, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1410070mgk params = (C1410070mgk) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = params.LIZ();
        String strLIZJ = params.LIZJ();
        String str = "";
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        String strLIZIZ = params.LIZIZ();
        if (strLIZIZ != null) {
            str = strLIZIZ;
        }
        if (TextUtils.isEmpty(strLIZ)) {
            ToastUtil.showOnlyTwoRowsTextToast(context.getContext(), strLIZJ, str);
        } else {
            ToastUtil.showImageWithTwoRowsTextToast(context.getContext(), strLIZ, strLIZJ, str);
        }
    }
}
