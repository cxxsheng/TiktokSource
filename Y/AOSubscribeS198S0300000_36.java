package Y;

import X.C1845050y0K;
import X.C1846160y27;
import X.C1847130y3g;
import X.C1855070yGU;
import X.C579520MhP;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.CompetitionPipeLine;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class AOSubscribeS198S0300000_36 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<OUTPUT> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS198S0300000_36 aOSubscribeS198S0300000_36, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((CompetitionPipeLine) aOSubscribeS198S0300000_36.l0).LIZIZ(it, 0, aOSubscribeS198S0300000_36.l1, (C1847130y3g) aOSubscribeS198S0300000_36.l2);
    }

    public static final void subscribe$1(AOSubscribeS198S0300000_36 aOSubscribeS198S0300000_36, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1845050y0K c1845050y0K = (C1845050y0K) aOSubscribeS198S0300000_36.l0;
        C1847130y3g c1847130y3g = (C1847130y3g) aOSubscribeS198S0300000_36.l1;
        c1845050y0K.getClass();
        SharePackage sharePackage = c1847130y3g.LIZJ;
        List<IMContact> list = c1847130y3g.LJ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(C1846160y27.LIZ((IMContact) obj).LIZIZ(), Boolean.TRUE)) {
                arrayList.add(obj);
            }
        }
        String string = sharePackage.getExtras().getString("aid");
        String string2 = sharePackage.getExtras().getString("enter_from");
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            IMContact iMContact = (IMContact) it2.next();
            C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
            if (c1855070yGU.LJ().LJII(iMContact)) {
                c1855070yGU.LJ().LJFF(iMContact, string, string2, AFLambdaS417S0000000_4.get$arr$(76));
            }
        }
        it.onNext((C579520MhP) aOSubscribeS198S0300000_36.l2);
        it.onComplete();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AOSubscribeS198S0300000_36(Object obj, CompetitionPipeLine<INPUT, OUTPUT> competitionPipeLine, INPUT input, C1847130y3g c1847130y3g) {
        this.$t = c1847130y3g;
        this.l0 = obj;
        this.l1 = competitionPipeLine;
        this.l2 = input;
    }
}
