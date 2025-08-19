package X;

import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.host.api.alog.IECHostALogService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NzG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C616070NzG implements InterfaceC20216313wk {
    public static final C616070NzG LIZ = new C616070NzG();
    public static final IECHostALogService LIZIZ;

    @Override // X.InterfaceC20216313wk
    public final boolean LIZ(int i, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return i >= 4;
    }

    static {
        IECHostALogService iECHostALogService;
        IECHostService iECHostService = (IECHostService) ECServiceManager.INSTANCE.getService(IECHostService.class);
        if (iECHostService == null || (iECHostALogService = iECHostService.getIECHostALogService()) == null) {
            iECHostALogService = new IECHostALogService() { // from class: X.0NzH
                @Override // com.bytedance.android.ec.host.api.alog.IECHostALogService
                public final void log(int i, String str, String str2) {
                }
            };
        }
        LIZIZ = iECHostALogService;
    }

    @Override // X.InterfaceC20216313wk
    public final void LIZIZ(int i, String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZIZ.log(i, tag, msg);
    }
}
