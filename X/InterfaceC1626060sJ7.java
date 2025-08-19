package X;

import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.android.live.room.api.messagewindow.model.CommonCardInitScene;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: X.0sJ7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1626060sJ7 {
    Map<MsgWindowPosition, Map<Integer, Pair<AbstractC1625090sHY, InterfaceC1626180sJJ>>> AW();

    Pair<String, BaseStatefulMethod.Provider> Hs0();

    Pair<String, BaseStatelessMethod<JSONObject, JSONObject>> I41(Function1<? super Boolean, Unit> function1);

    void IV(HybridCard hybridCard, Observable<AbstractC1625410sI4> observable);

    Map<Integer, C0AE7> Jq0();

    Map<Integer, C1471820oIL> Kb0();

    void MT(C1626160sJH c1626160sJH, CompositeDisposable compositeDisposable);

    Map<AbstractC1625090sHY, C1626160sJH> NO();

    void NO0(Map<AbstractC1625090sHY, C1626160sJH> map);

    Pair<String, BaseStatelessMethod<JSONObject, JSONObject>> UI(Function1<? super Boolean, Unit> function1);

    void Wc0(Map<Integer, C0AE7> map);

    Map<String, Object> c60(C0AE7 c0ae7);

    Map<String, Object> el0(C0AE9 c0ae9, CommonCardInitScene commonCardInitScene);

    Map<Integer, C0AE9> getBottomRightCardData();

    boolean getHasInitialized();

    Map<Integer, Pair<AbstractC1625090sHY, InterfaceC1626180sJJ>> kh1();

    void mR(Map<Integer, Pair<AbstractC1625090sHY, InterfaceC1626180sJJ>> map);

    Map<C784510UjG, Map<Integer, Pair<AbstractC1625090sHY, InterfaceC1626180sJJ>>> mW();

    Pair<String, BaseStatelessMethod<JSONObject, JSONObject>> o70(Function1<? super Boolean, Unit> function1);

    Pair<String, BaseStatelessMethod<JSONObject, JSONObject>> ow0(Function0<Unit> function0);

    void setHasInitialized(boolean z);

    void xx0(Map<Integer, C0AE9> map);

    CompositeDisposable zu(AbstractC1625090sHY abstractC1625090sHY, C1471830oIM c1471830oIM);
}
