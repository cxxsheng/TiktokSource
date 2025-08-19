package X;

import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.shopping.orderlist.common.yata.abilities.OrderCommonYataPageCallbackImpl;
import com.bytedance.android.shopping.orderlist.search.container.OrderSearchRequestType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0E0K, reason: invalid class name */
/* loaded from: classes53.dex */
public interface C0E0K {
    OrderCommonYataPageCallbackImpl LIZ();

    boolean LIZIZ();

    void LIZJ(OrderSearchRequestType orderSearchRequestType, DownLinkDataResponse downLinkDataResponse);

    void LIZLLL(OrderSearchRequestType orderSearchRequestType);

    void LJ();

    void LJFF();

    void LJI();

    void LJII();

    void LJIIIIZZ();

    void LJIIIZ(OrderSearchRequestType orderSearchRequestType, Function1<? super DownLinkDataResponse, Unit> function1, Function0<Unit> function0);
}
