package X;

import com.bytedance.android.ec.innerflow.di.IECInnerFlowDetailService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DRZ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DRZ {
    public IECInnerFlowDetailService LIZ;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0DRg] */
    public C0DRZ() {
        C343300DRd c343300DRd = new C343300DRd();
        if (c343300DRd.LIZ == null) {
            c343300DRd.LIZ = new Object() { // from class: X.0DRg
            };
        }
        IECInnerFlowDetailService iECInnerFlowDetailService = new C0DSV(c343300DRd.LIZ).LIZ.get();
        Intrinsics.checkNotNullParameter(iECInnerFlowDetailService, "<set-?>");
        this.LIZ = iECInnerFlowDetailService;
    }
}
