package Y;

import X.C970930bGS;
import X.C970970bGW;
import X.C970980bGX;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;

/* loaded from: classes17.dex */
public class AActionS72S1200000_23 implements Action {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public static final void run$0(AActionS72S1200000_23 aActionS72S1200000_23) {
        ((IMessageManager) aActionS72S1200000_23.l1).removeMessageListener(aActionS72S1200000_23.s0, (OnMessageListener) aActionS72S1200000_23.l2);
    }

    public static final void run$1(AActionS72S1200000_23 aActionS72S1200000_23) {
        C970930bGS c970930bGS;
        C970970bGW c970970bGWRemove;
        Disposable disposable;
        C970980bGX c970980bGX = (C970980bGX) aActionS72S1200000_23.l1;
        String str = aActionS72S1200000_23.s0;
        C970930bGS c970930bGS2 = (C970930bGS) aActionS72S1200000_23.l2;
        synchronized (c970980bGX) {
            C970970bGW c970970bGW = c970980bGX.LIZ.get(str);
            if (c970970bGW != null) {
                c970930bGS = c970970bGW.LIZ;
            } else {
                c970930bGS = null;
            }
            if (c970930bGS == c970930bGS2 && (c970970bGWRemove = c970980bGX.LIZ.remove(str)) != null && (disposable = c970970bGWRemove.LIZIZ) != null) {
                disposable.dispose();
            }
        }
    }

    public AActionS72S1200000_23(Object obj, String str, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
    }
}
