package Y;

import X.C1682310tlq;
import X.C1682330tls;
import X.C1682350tlu;
import X.C1682370tlw;
import X.C1682380tlx;
import X.C1682400tlz;
import X.C2247371Cqy;
import X.InterfaceC1659530tB6;
import X.InterfaceC1676670tck;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardFetchResponse;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.service.RelationService;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class AOSubscribeS373S0200000_33 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<C1682330tls> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS373S0200000_33 aOSubscribeS373S0200000_33, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        AlienCardTemplateManager alienCardTemplateManager = AlienCardTemplateManager.LIZ;
        String businessId = BusinessIdModel.IM_GREET_MIX_CARD.getBusinessId();
        InterfaceC1659530tB6 interfaceC1659530tB6 = (InterfaceC1659530tB6) aOSubscribeS373S0200000_33.l0;
        IMProxy.get().getFeedService().LJIIJ();
        Map<String, Object> mapLJI = C2247371Cqy.LIZ.LJI();
        final C1682380tlx c1682380tlx = (C1682380tlx) aOSubscribeS373S0200000_33.l1;
        alienCardTemplateManager.LJIIIIZZ(businessId, interfaceC1659530tB6, mapLJI, new InterfaceC1676670tck() { // from class: X.0tlt
            @Override // X.InterfaceC1676670tck
            public final void LIZIZ(C1110170et2 result) {
                Intrinsics.checkNotNullParameter(result, "result");
                emitter.onNext(new C1682330tls(c1682380tlx.getBusinessId()));
                emitter.onComplete();
            }

            @Override // X.InterfaceC1676670tck
            public final void LIZ(C1110170et2 result) {
                List<Aweme> awemeList;
                double d;
                Intrinsics.checkNotNullParameter(result, "result");
                AlienCardFetchResponse alienCardFetchResponse = result.LIZJ;
                if (alienCardFetchResponse != null && (awemeList = alienCardFetchResponse.getAwemeList()) != null) {
                    ArrayList arrayList = new ArrayList();
                    c1682380tlx.getClass();
                    C1682400tlz.LIZ.getClass();
                    double dLJIIL = C1682400tlz.LJIIL();
                    if (dLJIIL >= 1.0d) {
                        d = 10000.0d;
                    } else {
                        d = (0.5d * dLJIIL) / (1 - dLJIIL);
                    }
                    C1682380tlx c1682380tlx2 = c1682380tlx;
                    for (Aweme aweme : awemeList) {
                        aweme.appendMobParam("im_greet_single_card_unique_key", UUID.randomUUID().toString());
                        arrayList.add(new C1682310tlq(aweme, d, c1682380tlx2.getBusinessId(), true));
                    }
                    emitter.onNext(new C1682330tls(arrayList, c1682380tlx.getBusinessId()));
                } else {
                    emitter.onNext(new C1682330tls(c1682380tlx.getBusinessId()));
                }
                emitter.onComplete();
            }
        });
    }

    public static final void subscribe$1(AOSubscribeS373S0200000_33 aOSubscribeS373S0200000_33, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        ArrayList arrayList = new ArrayList();
        C1682350tlu c1682350tlu = (C1682350tlu) aOSubscribeS373S0200000_33.l0;
        int i = c1682350tlu.LIZIZ - c1682350tlu.LIZ;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                C1682400tlz c1682400tlz = C1682400tlz.LIZ;
                c1682400tlz.getClass();
                Aweme awemeLIZIZ = RelationService.INSTANCE.familiarFeedInsertRecommendUserCardManager().LIZIZ(c1682400tlz.LIZ(C1682400tlz.LJII()) + i2);
                if (awemeLIZIZ == null) {
                    break;
                }
                ((C1682370tlw) aOSubscribeS373S0200000_33.l1).getClass();
                arrayList.add(new C1682310tlq(awemeLIZIZ, 0.5d, ((C1682370tlw) aOSubscribeS373S0200000_33.l1).getBusinessId(), false));
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        emitter.onNext(new C1682330tls(arrayList, ((C1682370tlw) aOSubscribeS373S0200000_33.l1).getBusinessId()));
        emitter.onComplete();
    }

    public AOSubscribeS373S0200000_33(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
