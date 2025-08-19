package X;

import Y.AObjectS164S0100000_26;
import Y.AObjectS82S0200000_26;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob.MobForAmpleShowManager;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.flowfeed.utils.w;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gsE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1186550gsE extends BaseModule {
    public InterfaceC891850Ys0<C898510Z6o> d;
    public RecyclerViewAbstract e;
    public C0Z4H<C898510Z6o> f;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        I0();
    }

    public final void I0() {
        List<CachalotCard<?>> listLLZZZZ;
        String strLJIIIIZZ;
        SearchResultParam searchResultParamLJIIIZ;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = this.d;
        String strLIZLLL = null;
        if (interfaceC891850Ys0 != null) {
            listLLZZZZ = interfaceC891850Ys0.LLZZZZ();
        } else {
            listLLZZZZ = null;
        }
        if (C619602Nb.LIZIZ(listLLZZZZ)) {
            Lazy<MobForAmpleShowManager> lazy = MobForAmpleShowManager.LIZLLL;
            MobForAmpleShowManager mobForAmpleShowManagerLIZ = C0ZD8.LIZ();
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null) {
                strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhlB0);
            } else {
                strLJIIIIZZ = null;
            }
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null) {
                searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB02);
            } else {
                searchResultParamLJIIIZ = null;
            }
            C0ZHL c0zhlB03 = B0();
            if (c0zhlB03 != null) {
                strLIZLLL = C897930Z4i.LIZLLL(c0zhlB03);
            }
            mobForAmpleShowManagerLIZ.LIZJ(strLJIIIIZZ, searchResultParamLJIIIZ, listLLZZZZ, strLIZLLL);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        RecyclerViewAbstract recyclerViewAbstractE;
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        ViewModelProviders.of(moduleContext.LIZJ).get(C0ZDW.class);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            recyclerViewAbstractE = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC891850Ys0)) {
            next = null;
        }
        this.d = (InterfaceC891850Ys0) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 == null || (next2 instanceof C0Z4H)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof C0Z4H)) {
            next2 = null;
        }
        this.f = (C0Z4H) next2;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = this.d;
        if (interfaceC891850Ys0 != null) {
            recyclerViewAbstractE = interfaceC891850Ys0.e();
        }
        this.e = recyclerViewAbstractE;
        if (recyclerViewAbstractE != null) {
            recyclerViewAbstractE.LJIILLIIL(new w() { // from class: X.0gsF
                @Override // com.ss.android.ugc.aweme.flowfeed.utils.w
                public final void LIZ(int i) {
                    if (i == 0) {
                        this.LIZ.I0();
                    }
                }
            });
        }
        C0Z4H<C898510Z6o> c0z4h = this.f;
        if (c0z4h != null) {
            c0z4h.LJJJJJ(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 37));
        }
        C0Z4H<C898510Z6o> c0z4h2 = this.f;
        if (c0z4h2 != null) {
            c0z4h2.LJJIIZI(moduleContext.LIZIZ, new AObjectS82S0200000_26(this, moduleContext, 3));
        }
    }
}
