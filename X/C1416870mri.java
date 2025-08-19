package X;

import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1416870mri extends AbstractC1410800mhv<C1416880mrj, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1416880mrj params = (C1416880mrj) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = params.LIZ();
        String str = "";
        if (strLIZ == null) {
            strLIZ = "";
        }
        String strLIZIZ = params.LIZIZ();
        String strLIZJ = params.LIZJ();
        if (strLIZJ != null) {
            str = strLIZJ;
        }
        RxBus.LIZJ().LIZ(new C07S3(strLIZIZ, str, strLIZ, new WeakReference(context.getContext())));
        finishWithSuccess();
    }
}
