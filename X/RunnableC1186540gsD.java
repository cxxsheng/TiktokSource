package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob.MobForAmpleShowManager;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.List;
import kotlin.Lazy;

/* renamed from: X.0gsD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class RunnableC1186540gsD implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1186550gsE a;
    public final /* synthetic */ InterfaceC891850Ys0<C898510Z6o> b;

    public RunnableC1186540gsD(C1186550gsE c1186550gsE, InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0) {
        this.a = c1186550gsE;
        this.b = interfaceC891850Ys0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Fragment fragment;
        String strLJIIIIZZ;
        SearchResultParam searchResultParamLJIIIZ;
        C0ZHL c0zhlB0 = this.a.B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null && fragment.getActivity() != null) {
            InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = this.b;
            C1186550gsE c1186550gsE = this.a;
            List<CachalotCard<?>> listLLZZZZ = interfaceC891850Ys0.LLZZZZ();
            if (C619602Nb.LIZIZ(listLLZZZZ)) {
                Lazy<MobForAmpleShowManager> lazy = MobForAmpleShowManager.LIZLLL;
                MobForAmpleShowManager mobForAmpleShowManagerLIZ = C0ZD8.LIZ();
                C0ZHL c0zhlB02 = c1186550gsE.B0();
                String strLIZLLL = null;
                if (c0zhlB02 != null) {
                    strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhlB02);
                } else {
                    strLJIIIIZZ = null;
                }
                C0ZHL c0zhlB03 = c1186550gsE.B0();
                if (c0zhlB03 != null) {
                    searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB03);
                } else {
                    searchResultParamLJIIIZ = null;
                }
                C0ZHL c0zhlB04 = c1186550gsE.B0();
                if (c0zhlB04 != null) {
                    strLIZLLL = C897930Z4i.LIZLLL(c0zhlB04);
                }
                mobForAmpleShowManagerLIZ.LIZJ(strLJIIIIZZ, searchResultParamLJIIIZ, listLLZZZZ, strLIZLLL);
            }
        }
    }
}
