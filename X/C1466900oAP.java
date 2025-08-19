package X;

import com.bytedance.android.live.broadcastgame.api.xplay.XplayGuestType;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.android.live.broadcastgame.xplay.XplayGlobalServiceImpl;
import com.bytedance.android.live.broadcastgame.xplay.XplayLog;
import com.bytedance.android.live.broadcastgame.xplay.XplayScope;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oAP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1466900oAP implements InterfaceC651700PaX {
    public XplayScope LIZIZ;
    public XplayScene LIZJ;
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public XplayGuestType LIZLLL = XplayGuestType.DEFAULT;

    @Override // X.InterfaceC651700PaX
    public final XplayGuestType LIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC651700PaX
    public final XplayScene getScene() {
        return this.LIZJ;
    }

    static {
        C1467030oAc c1467030oAc = C1467030oAc.LIZIZ;
        c1467030oAc.getClass();
        ScopeManager.LIZ.registerModule(c1467030oAc);
    }

    @Override // X.InterfaceC651700PaX
    public final void stop() {
        InterfaceC1466950oAU interfaceC1466950oAU;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xplayDestroy, xplayScope=");
        sb.append(this.LIZIZ);
        XplayLog.LIZJ("XplayInstance", StringBuilderCache.release(sb));
        Set<C0PB3> set = C1467080oAh.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("dispatch instance destroy: ");
        sb2.append(this);
        XplayLog.LIZ("XplayExtensionManager", StringBuilderCache.release(sb2));
        for (C0PB3 c0pb3 : C1467080oAh.LIZ) {
            if ((c0pb3 instanceof InterfaceC1466950oAU) && (interfaceC1466950oAU = (InterfaceC1466950oAU) c0pb3) != null) {
                interfaceC1466950oAU.LIZ(this);
            }
        }
        XplayScope xplayScope = this.LIZIZ;
        if (xplayScope != null) {
            C21234017wV.LIZJ(xplayScope);
        }
        XplayGlobalServiceImpl xplayGlobalServiceImpl = XplayGlobalServiceImpl.LIZ;
        XplayGlobalServiceImpl.LIZIZ.remove(this);
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZ.clear();
    }

    @Override // X.InterfaceC651700PaX
    public final <T> T getService(Class<T> serviceCls) {
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        XplayScope xplayScope = this.LIZIZ;
        if (xplayScope != null) {
            ScopeManager.LIZ.getClass();
            return (T) ScopeManager.LJFF(xplayScope, serviceCls);
        }
        return null;
    }
}
