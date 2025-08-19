package X;

import com.bytedance.android.ec.innerflow.di.IECInnerFlowDetailService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DMJ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DMJ {
    public static final IECInnerFlowDetailService LIZ;

    static {
        IECInnerFlowDetailService iECInnerFlowDetailService = new C0DRZ().LIZ;
        if (iECInnerFlowDetailService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("innerFlowDetailService");
            iECInnerFlowDetailService = null;
        }
        LIZ = iECInnerFlowDetailService;
    }
}
