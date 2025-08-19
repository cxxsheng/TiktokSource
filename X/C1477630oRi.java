package X;

import com.bytedance.android.live.broadcastgame.api.xplay.XplayGuestType;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.android.live.xplay.basic.XplayScope;
import com.bytedance.android.live.xplay.basic.log.XplayLog;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oRi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1477630oRi implements InterfaceC651700PaX {
    public XplayScope LIZIZ;
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public final XplayGuestType LIZJ = XplayGuestType.DEFAULT;

    @Override // X.InterfaceC651700PaX
    public final XplayScene getScene() {
        return null;
    }

    @Override // X.InterfaceC651700PaX
    public final XplayGuestType LIZ() {
        return this.LIZJ;
    }

    static {
        C1477680oRn c1477680oRn = C1477680oRn.LIZIZ;
        c1477680oRn.getClass();
        ScopeManager.LIZ.registerModule(c1477680oRn);
    }

    @Override // X.InterfaceC651700PaX
    public final void stop() {
        InterfaceC1466950oAU interfaceC1466950oAU;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xplayDestroy, xplayScope=");
        sb.append(this.LIZIZ);
        XplayLog.LIZJ("XplayInstance", StringBuilderCache.release(sb));
        Set<C0PB3> set = C1477880oS7.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("dispatch instance destroy: ");
        sb2.append(this);
        XplayLog.LIZ("XplayExtensionManager", StringBuilderCache.release(sb2));
        for (C0PB3 c0pb3 : C1477880oS7.LIZ) {
            if ((c0pb3 instanceof InterfaceC1466950oAU) && (interfaceC1466950oAU = (InterfaceC1466950oAU) c0pb3) != null) {
                interfaceC1466950oAU.LIZ(this);
            }
        }
        XplayScope xplayScope = this.LIZIZ;
        if (xplayScope != null) {
            C21234017wV.LIZJ(xplayScope);
        }
        C1477600oRf c1477600oRf = C1477600oRf.LIZ;
        C1477600oRf.LIZIZ.remove(this);
        this.LIZIZ = null;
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
