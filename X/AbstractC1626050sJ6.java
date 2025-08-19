package X;

import com.bytedance.android.live.room.api.messagewindow.model.CommonCardConstant$Position;
import com.bytedance.android.live.room.api.messagewindow.model.CommonCardInitScene;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sJ6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1626050sJ6<T> implements InterfaceC1626250sJQ<T> {
    public Map<Integer, Pair<AbstractC1625090sHY, InterfaceC1626180sJJ>> LIZ = new LinkedHashMap();

    public abstract String LIZJ();

    public void LJI() {
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL(LIZJ());
            cardAlogParamsBuilder.LIZJ("onHandlerDestroy");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
    }

    public void LJII() {
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL(LIZJ());
            cardAlogParamsBuilder.LIZJ("onInit");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
    }

    public void LIZIZ(T t2) {
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL(LIZJ());
            cardAlogParamsBuilder.LIZJ("destroyCard");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
    }

    public void LJIIIIZZ(InterfaceC2508409lX interfaceC2508409lX) {
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL(LIZJ());
            cardAlogParamsBuilder.LIZJ("recreateCard");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
    }

    public void LIZ(C1471830oIM commonCardEvent) {
        String str;
        Intrinsics.checkNotNullParameter(commonCardEvent, "commonCardEvent");
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL(LIZJ());
            cardAlogParamsBuilder.LIZJ("combineTypeCardRefresh");
            C1626160sJH c1626160sJH = commonCardEvent.LIZIZ;
            if (c1626160sJH != null && (str = c1626160sJH.LJFF) != null) {
                cardAlogParamsBuilder.LIZ(str, "card data info");
            }
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
    }

    public final void LJFF(Integer num) {
        AbstractC1625090sHY first;
        if (num != null) {
            num.intValue();
            InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
            if (interfaceC1623900sFdLIZ != null) {
                CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
                cardAlogParamsBuilder.LIZLLL(LIZJ());
                cardAlogParamsBuilder.LIZJ("onCardShow");
                String string = num.toString();
                if (string == null) {
                    string = "";
                }
                cardAlogParamsBuilder.LIZ(string, "cardType");
                interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
            }
            Pair<AbstractC1625090sHY, InterfaceC1626180sJJ> pair = this.LIZ.get(num);
            if (pair != null && (first = pair.getFirst()) != null) {
                first.show();
            }
        }
    }

    public void LJ(T t2, CommonCardInitScene initScene) {
        Intrinsics.checkNotNullParameter(initScene, "initScene");
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL(LIZJ());
            cardAlogParamsBuilder.LIZJ("initOrRefreshCard");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
    }

    public final void LJIIIZ(C1626160sJH commonCard, CompositeDisposable cd) {
        Intrinsics.checkNotNullParameter(commonCard, "commonCard");
        Intrinsics.checkNotNullParameter(cd, "cd");
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL(LIZJ());
            cardAlogParamsBuilder.LIZJ("combineCardRelease");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        InterfaceC1626060sJ7 interfaceC1626060sJ7Wa = wa();
        if (interfaceC1626060sJ7Wa != null) {
            interfaceC1626060sJ7Wa.MT(commonCard, cd);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(T t2, CommonCardInitScene initScene) {
        Integer numValueOf;
        C0AE7 c0ae7;
        C0AE7 c0ae72;
        C0AE9 c0ae9;
        Integer num;
        Intrinsics.checkNotNullParameter(initScene, "initScene");
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL(LIZJ());
            cardAlogParamsBuilder.LIZJ("initCommonCard");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ2 != null) {
            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_common_card_init");
            boolean z = t2 instanceof C0AE9;
            Integer num2 = null;
            if (z && t2 != 0) {
                numValueOf = Integer.valueOf(CommonCardConstant$Position.BOTTOM_RIGHT.getValue());
            } else if ((t2 instanceof C0AE7) && (c0ae7 = (C0AE7) t2) != null) {
                numValueOf = c0ae7.a;
            } else {
                numValueOf = null;
            }
            c1624220sG9.LIZIZ(numValueOf, "position");
            if (z && (c0ae9 = (C0AE9) t2) != null && (num = c0ae9.a) != null) {
                num2 = num;
            } else if ((t2 instanceof C0AE7) && (c0ae72 = (C0AE7) t2) != null) {
                num2 = c0ae72.b;
            }
            c1624220sG9.LIZIZ(num2, "type");
            c1624220sG9.LIZIZ(initScene, "init_scene");
            interfaceC1623900sFdLIZ2.LJ(c1624220sG9.LIZ());
        }
    }
}
