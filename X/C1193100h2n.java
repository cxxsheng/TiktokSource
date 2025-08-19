package X;

import Y.AObjectS164S0100000_26;
import Y.AObjectS82S0200000_26;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h2n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1193100h2n extends BaseModule {
    public final C1193120h2p d;
    public final C1196770h8i<C0Z16> e;
    public final C1196770h8i<C0Z16> f;

    public C1193100h2n(C1193120h2p config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.d = config;
        new LinkedHashMap();
        this.e = new C1196770h8i<>();
        this.f = new C1196770h8i<>();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        Object next4;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC1200350hEU) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC1200350hEU)) {
            next = null;
        }
        InterfaceC897020Z0v interfaceC897020Z0v = (InterfaceC897020Z0v) next;
        if (interfaceC897020Z0v != null) {
            interfaceC897020Z0v.G(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 140));
        }
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof InterfaceC1200350hEU) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof InterfaceC1200350hEU)) {
            next2 = null;
        }
        InterfaceC897020Z0v interfaceC897020Z0v2 = (InterfaceC897020Z0v) next2;
        if (interfaceC897020Z0v2 != null) {
            interfaceC897020Z0v2.LJJIIZI(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 141));
        }
        Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 instanceof InterfaceC1200350hEU) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (!(next3 instanceof InterfaceC1200350hEU)) {
            next3 = null;
        }
        InterfaceC897020Z0v interfaceC897020Z0v3 = (InterfaceC897020Z0v) next3;
        if (interfaceC897020Z0v3 != null) {
            interfaceC897020Z0v3.LLJJJ(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 142));
        }
        if (this.d.LIZLLL) {
            Iterator<T> it4 = moduleContext.LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it4.hasNext()) {
                    next4 = it4.next();
                    if (next4 instanceof C0Z4H) {
                        break;
                    }
                } else {
                    next4 = null;
                    break;
                }
            }
            if (next4 instanceof C0Z4H) {
                obj = next4;
            }
            C0Z4H c0z4h = (C0Z4H) obj;
            if (c0z4h != null) {
                c0z4h.LJJIIZI(moduleContext.LIZJ, new AObjectS82S0200000_26(moduleContext, this, 14));
            }
        }
    }
}
