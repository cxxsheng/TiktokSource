package X;

import Y.ASListenerS2S0101000_23;
import com.bytedance.locallife.aweme.groupon.basic.data.NearbyC2CardState;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bcV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984600bcV extends AbstractC982700bZR {
    public final ArrayList<AbstractC988070bi6> LJJLIIIJILLIZJL() {
        C985910bec c985910bec = this.a.LJIJ;
        if (c985910bec != null) {
            return c985910bec.LJII;
        }
        return null;
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void LJJJJLL() {
        InterfaceC982730bZU interfaceC982730bZUDq = this.a.LJIILIIL.Dq();
        if (interfaceC982730bZUDq != null) {
            interfaceC982730bZUDq.LJLZ(new ASListenerS2S0101000_23(this, 1));
        }
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void onResume() {
        ArrayList<AbstractC988070bi6> arrayListLJJLIIIJILLIZJL = LJJLIIIJILLIZJL();
        if (arrayListLJJLIIIJILLIZJL != null) {
            Iterator<AbstractC988070bi6> it = arrayListLJJLIIIJILLIZJL.iterator();
            while (it.hasNext()) {
                AbstractC988070bi6 next = it.next();
                if (!next.i && next.j) {
                    next.i = true;
                    next.k = System.currentTimeMillis();
                    next.o.LIZ(NearbyC2CardState.HANDLE_PAGE);
                }
                next.j = false;
            }
        }
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void onPause() {
        ArrayList<AbstractC988070bi6> arrayListLJJLIIIJILLIZJL = LJJLIIIJILLIZJL();
        if (arrayListLJJLIIIJILLIZJL != null) {
            Iterator<AbstractC988070bi6> it = arrayListLJJLIIIJILLIZJL.iterator();
            while (it.hasNext()) {
                AbstractC988070bi6 next = it.next();
                if (next.i) {
                    next.i = false;
                    next.o.LIZJ(next.j2(), NearbyC2CardState.HANDLE_PAGE);
                }
            }
        }
        if (AppStatusManager.getInstance().isAppBackground()) {
            ArrayList<AbstractC988070bi6> arrayListLJJLIIIJILLIZJL2 = LJJLIIIJILLIZJL();
            if (arrayListLJJLIIIJILLIZJL2 != null) {
                Iterator<AbstractC988070bi6> it2 = arrayListLJJLIIIJILLIZJL2.iterator();
                while (it2.hasNext()) {
                    it2.next().l2(true);
                }
                return;
            }
            return;
        }
        ArrayList<AbstractC988070bi6> arrayListLJJLIIIJILLIZJL3 = LJJLIIIJILLIZJL();
        if (arrayListLJJLIIIJILLIZJL3 != null) {
            Iterator<AbstractC988070bi6> it3 = arrayListLJJLIIIJILLIZJL3.iterator();
            while (it3.hasNext()) {
                it3.next().l2(false);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C984600bcV(C982690bZQ feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }
}
