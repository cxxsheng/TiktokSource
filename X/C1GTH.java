package X;

import com.bytedance.multi.rpc.infz.IRpcInitService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.1GTH, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GTH {
    public static volatile boolean LIZ;
    public static C1GTG LIZIZ;
    public static final Object LIZJ = new Object();

    public static C2400031Iqc LIZ(String serviceName) throws Throwable {
        IRpcInitService iRpcInitService;
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        if (!LIZ && (iRpcInitService = (IRpcInitService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(IRpcInitService.class))) != null) {
            synchronized (LIZJ) {
                if (!LIZ) {
                    C1GLZ config = iRpcInitService.init();
                    Intrinsics.checkNotNullParameter(config, "config");
                    if (!LIZ) {
                        LIZIZ = new C1GTG(config);
                        LIZ = true;
                    }
                }
            }
        }
        if (LIZ) {
            C1GTG c1gtg = LIZIZ;
            Intrinsics.checkNotNull(c1gtg);
            return new C2400031Iqc(serviceName, c1gtg);
        }
        throw new Throwable("no init, please init first");
    }
}
