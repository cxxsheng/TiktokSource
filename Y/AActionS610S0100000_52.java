package Y;

import X.AbstractC2387201IQh;
import X.AbstractC2387241IQl;
import X.C1GLW;
import X.C1GLX;
import X.C2387271IQo;
import X.C2387281IQp;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.extension.NearbyUgcDetailDataExtension;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.IncentiveChatPrivateInviteCellUI;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.Iterator;

/* loaded from: classes49.dex */
public class AActionS610S0100000_52 implements Action {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
        }
    }

    public static final void run$0(AActionS610S0100000_52 aActionS610S0100000_52) {
        ((NearbyUgcDetailDataExtension) aActionS610S0100000_52.l0).isLoadingMore = false;
    }

    public static final void run$1(AActionS610S0100000_52 aActionS610S0100000_52) {
        ((NearbyUgcDetailDataExtension) aActionS610S0100000_52.l0).isRefreshing = false;
    }

    public static final void run$2(AActionS610S0100000_52 aActionS610S0100000_52) {
        ((NearbyUgcDetailDataExtension) aActionS610S0100000_52.l0).isLoadingMore = false;
    }

    public static final void run$3(AActionS610S0100000_52 aActionS610S0100000_52) {
        Disposable disposable = ((IncentiveChatPrivateInviteCellUI) aActionS610S0100000_52.l0).disposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public static final void run$4(AActionS610S0100000_52 aActionS610S0100000_52) {
        C1GLW c1glw = C1GLX.LIZ;
        c1glw.LIZ.remove(((AbstractC2387201IQh) aActionS610S0100000_52.l0).LIZ);
        C2387271IQo c2387271IQo = C2387281IQp.LIZ;
        String str = ((AbstractC2387201IQh) aActionS610S0100000_52.l0).LIZ;
        Iterator<AbstractC2387241IQl> it = c2387271IQo.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJ(str);
        }
    }

    public AActionS610S0100000_52(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
