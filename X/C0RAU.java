package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RAU, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RAU {
    public static final void LIZIZ(C703930Rca ckCameraView) {
        Intrinsics.checkNotNullParameter(ckCameraView, "ckCameraView");
        ckCameraView.getFunctionApiMgr().LIZIZ(true, InterfaceC703780RcL.class, AFLambdaS371S0000000_16.get$arr$(317));
    }

    public static final InterfaceC703780RcL LIZ(C703930Rca ckCameraView) throws Exception {
        Intrinsics.checkNotNullParameter(ckCameraView, "ckCameraView");
        C0RA2 c0ra2LIZ = ckCameraView.getFunctionApiMgr().LIZ(InterfaceC703780RcL.class);
        if (c0ra2LIZ != null) {
            return (InterfaceC703780RcL) c0ra2LIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Not exist Impl for ");
        sb.append(InterfaceC703780RcL.class.getName());
        throw new Exception(StringBuilderCache.release(sb));
    }
}
