package X;

import X.InterfaceC1231640i2x;
import X.InterfaceC1231660i2z;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.interest.IInterestSquareTabFactory;
import com.ss.android.ugc.aweme.interest.model.InterestPageParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dkh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2268961Dkh<R extends InterfaceC1231640i2x, T extends InterfaceC1231660i2z<R>> implements InterfaceC2268971Dki, InterfaceC1231600i2t {
    public final List<R> LIZ = new ArrayList();
    public final List<InterfaceC2268981Dkj> LIZIZ = new ArrayList();
    public int LIZJ = -1;

    @Override // X.InterfaceC2268971Dki
    public final void LIZIZ() {
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC2268971Dki) it.next()).LIZIZ();
        }
    }

    @Override // X.InterfaceC2268971Dki
    public final void onCreate() {
        Iterator<InterfaceC2268981Dkj> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onCreate();
        }
    }

    @Override // X.InterfaceC2268971Dki
    public final void onDestroy() {
        Iterator<InterfaceC2268981Dkj> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
    }

    @Override // X.InterfaceC2268971Dki
    public final void onPause() {
        Iterator<InterfaceC2268981Dkj> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onPause();
        }
    }

    @Override // X.InterfaceC2268971Dki
    public final void onResume() {
        Iterator<InterfaceC2268981Dkj> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onResume();
        }
    }

    public final InterfaceC2268981Dkj LIZLLL(int i) {
        if (!((ArrayList) this.LIZIZ).isEmpty() && ((ArrayList) this.LIZIZ).size() > i) {
            return (InterfaceC2268981Dkj) ((ArrayList) this.LIZIZ).get(i);
        }
        return ((InterfaceC1231660i2z) ServiceManager.get().getService(IInterestSquareTabFactory.class, ((C1231630i2w) LJ(i)).LJ)).LIZ(LJ(i));
    }

    public final R LJ(int i) {
        if (!((ArrayList) this.LIZ).isEmpty() && ((ArrayList) this.LIZ).size() > i) {
            return (R) ((ArrayList) this.LIZ).get(i);
        }
        C2268951Dkg c2268951Dkg = (C2268951Dkg) this;
        InterestPageParam interestPageParam = c2268951Dkg.LIZLLL;
        Intrinsics.checkNotNullParameter(interestPageParam, "<this>");
        return new C1231630i2w(interestPageParam.getEnterMethod(), interestPageParam.getEnterFrom(), interestPageParam.getEventType(), interestPageParam.getInterestLabelList().get(i).getText(), interestPageParam.getInterestLabelList().get(i).getTabType(), interestPageParam.isMulti(), c2268951Dkg, interestPageParam.getInterestLabelList().get(i).getInitItems());
    }
}
