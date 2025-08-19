package X;

import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.android.live.revenue.platform.container.impl.core.NotifyServiceCenterStateRequest;
import com.bytedance.platform.aio.context.AioCallContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Zf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC21092417Zf implements C17W5, C07VH, InterfaceC1610706Cg {
    public final InterfaceC21122117eS a;
    public final Map<InterfaceC1530005s7, InterfaceC21092017Zb> b;
    public C21122317eU c;

    @Override // X.C07VH
    public final void onStop() {
    }

    public final void LIZLLL() {
        C17MI c17mi;
        C21122317eU c21122317eU = this.c;
        if (c21122317eU != null && (c17mi = c21122317eU.LIZIZ) != null) {
            c17mi.dispose();
        }
        this.c = null;
        this.a.LJIILIIL();
    }

    public AbstractC21092417Zf(InterfaceC21122117eS centerDriverService) {
        Intrinsics.checkNotNullParameter(centerDriverService, "centerDriverService");
        this.a = centerDriverService;
        this.b = new LinkedHashMap();
    }

    public final String LIZ(RevenueInstanceScope revenueInstanceScope) {
        InterfaceC21092017Zb interfaceC21092017Zb = (InterfaceC21092017Zb) ((LinkedHashMap) this.b).get(revenueInstanceScope);
        if (interfaceC21092017Zb != null) {
            return interfaceC21092017Zb.getServiceVersion();
        }
        return null;
    }

    public final void LJIIIZ(InterfaceC21092017Zb centerServiceManager, RevenueInstanceScope scope) {
        Intrinsics.checkNotNullParameter(centerServiceManager, "centerServiceManager");
        Intrinsics.checkNotNullParameter(scope, "scope");
        if (Intrinsics.areEqual(((LinkedHashMap) this.b).get(scope), centerServiceManager)) {
            this.b.remove(scope);
        } else {
            C21223317um.LIZJ(4, "NativeHostServiceImpl", "remove wrong manager", null);
            this.b.remove(scope);
        }
    }

    @Override // X.C17W5
    public final void notifyServiceCenterState(NotifyServiceCenterStateRequest request, AioCallContext aioCallContext) {
        InterfaceC21092017Zb interfaceC21092017Zb;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(aioCallContext, "aioCallContext");
        Object obj = aioCallContext.get(C21093317Zo.LIZ.LIZIZ());
        if (obj != null && (interfaceC21092017Zb = (InterfaceC21092017Zb) ((LinkedHashMap) this.b).get(obj)) != null) {
            interfaceC21092017Zb.LIZIZ(request);
        }
    }
}
