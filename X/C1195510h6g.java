package X;

import Y.AObjectS164S0100000_26;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.newhubble.ability.AbilityId;
import com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodUtils;
import com.ss.android.ugc.aweme.search.visualsearch.ability.VisualSearchFeelGoodAbility;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h6g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1195510h6g extends BaseModule implements InterfaceC900300ZDl {
    public C0Z4H<C898510Z6o> d;
    public AbstractC887860YlZ<Object> e;
    public VisualSearchFeelGoodAbility f;

    @Override // X.InterfaceC900300ZDl
    public final void LLLLLL() {
    }

    @Override // X.InterfaceC900300ZDl
    public final void LJJJJI() {
        Fragment fragment;
        ISearchFeelGoodUtils iSearchFeelGoodUtils;
        VisualSearchFeelGoodAbility visualSearchFeelGoodAbility = this.f;
        if (visualSearchFeelGoodAbility != null && (fragment = visualSearchFeelGoodAbility.j) != null && (iSearchFeelGoodUtils = visualSearchFeelGoodAbility.k) != null) {
            iSearchFeelGoodUtils.LIZIZ(fragment);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        InterfaceC1190660gyr interfaceC1190660gyrDf;
        VisualSearchFeelGoodAbility visualSearchFeelGoodAbility;
        C0Z4H<C898510Z6o> c0z4h;
        ?? next;
        Object next2;
        InterfaceC1178870gfq interfaceC1178870gfq;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        KeyEventDispatcher.Component component = moduleContext.LIZJ;
        AbstractC887860YlZ<Object> abstractC887860YlZ = null;
        if ((component instanceof InterfaceC1178870gfq) && (interfaceC1178870gfq = (InterfaceC1178870gfq) component) != null) {
            interfaceC1190660gyrDf = interfaceC1178870gfq.df(AbilityId.VISUAL_FEEL_GOOD.getId());
        } else {
            interfaceC1190660gyrDf = null;
        }
        if (interfaceC1190660gyrDf instanceof VisualSearchFeelGoodAbility) {
            visualSearchFeelGoodAbility = (VisualSearchFeelGoodAbility) interfaceC1190660gyrDf;
        } else {
            visualSearchFeelGoodAbility = null;
        }
        this.f = visualSearchFeelGoodAbility;
        C874120YAt c874120YAt = moduleContext.LIZLLL;
        if (c874120YAt != null) {
            Iterator it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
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
            c0z4h = (C0Z4H) next2;
        } else {
            c0z4h = null;
        }
        this.d = c0z4h;
        C874120YAt c874120YAt2 = moduleContext.LIZLLL;
        if (c874120YAt2 != null) {
            Iterator it2 = c874120YAt2.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (next == 0 || (next instanceof AbstractC887860YlZ)) {
                        break;
                    }
                } else {
                    next = 0;
                    break;
                }
            }
            if (next instanceof AbstractC887860YlZ) {
                abstractC887860YlZ = next;
            }
            abstractC887860YlZ = abstractC887860YlZ;
        }
        this.e = abstractC887860YlZ;
        C0Z4H<C898510Z6o> c0z4h2 = this.d;
        if (c0z4h2 != null) {
            c0z4h2.LJJIIZI(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 225));
        }
    }
}
