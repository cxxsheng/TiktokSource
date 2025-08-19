package Y;

import X.C1830900xdV;
import X.C1831010xdg;
import X.C1831510xeU;
import com.ss.android.ugc.aweme.im.business.chat.feature.publish.GroupMsgPublishHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.GroupValidateInfoResponse;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import com.ss.android.ugc.rxretrofit.RequestControl;
import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public class AConsumerS284S0200000_36 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS284S0200000_36 aConsumerS284S0200000_36, Object obj) {
        C1831010xdg c1831010xdg = (C1831010xdg) aConsumerS284S0200000_36.l0;
        GroupMsgPublishHelper.LIZLLL(new C1830900xdV(c1831010xdg.LIZJ, c1831010xdg.LIZLLL, c1831010xdg.LJ, c1831010xdg.LJFF, (GroupValidateInfoResponse) obj, (Function1) aConsumerS284S0200000_36.l1));
    }

    public static final void accept$1(AConsumerS284S0200000_36 aConsumerS284S0200000_36, Object obj) {
        ((ApiObserver) aConsumerS284S0200000_36.l0).onError((Throwable) obj);
        RequestControl requestControl = (RequestControl) aConsumerS284S0200000_36.l1;
        if (requestControl != null) {
            C1831510xeU.LIZ.remove(requestControl.LIZ);
        }
    }

    public AConsumerS284S0200000_36(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
