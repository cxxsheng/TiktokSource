package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RAW, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RAW {
    public static final InterfaceC704420RdN LIZ(C703930Rca ckCameraView) throws Exception {
        Intrinsics.checkNotNullParameter(ckCameraView, "ckCameraView");
        C0RA2 c0ra2LIZ = ckCameraView.getFunctionApiMgr().LIZ(InterfaceC704420RdN.class);
        if (c0ra2LIZ != null) {
            return (InterfaceC704420RdN) c0ra2LIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Not exist Impl for ");
        sb.append(InterfaceC704420RdN.class.getName());
        throw new Exception(StringBuilderCache.release(sb));
    }
}
