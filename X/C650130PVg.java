package X;

import com.bytedance.android.live.core.log.ALogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PVg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C650130PVg {
    public boolean LIZ;
    public boolean LIZIZ;

    public final C650120PVf LIZ(AnonymousClass0775 manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        C650120PVf c650120PVf = new C650120PVf();
        if (this.LIZ) {
            AnonymousClass0776 anonymousClass0776 = manager.LIZ.get(2);
            if (anonymousClass0776 == null) {
                ALogger.e("LiveStreamInfoSenderHolder", "IM_ENABLE is null");
            } else {
                c650120PVf.LIZ.add(anonymousClass0776);
                c650120PVf.LIZIZ = true;
            }
        }
        if (this.LIZIZ) {
            AnonymousClass0776 anonymousClass07762 = manager.LIZ.get(1);
            if (anonymousClass07762 == null) {
                ALogger.e("LiveStreamInfoSenderHolder", "SEI_ENABLE is null");
            } else {
                c650120PVf.LIZ.add(anonymousClass07762);
                return c650120PVf;
            }
        }
        return c650120PVf;
    }
}
