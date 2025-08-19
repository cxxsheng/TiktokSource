package X;

import android.view.View;
import com.bytedance.android.ec.model.response.ECCurrentPromotion;
import com.bytedance.android.ec.store.common.headlive.StoreV3LiveRoomVO;
import com.bytedance.android.shopping.store.home.event.StoreUserActionEvent;
import com.bytedance.android.shopping.store.viewmodel.ShopStatus;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0NcJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public interface InterfaceC601840NcJ extends InterfaceC601630Nby {
    void LIZ(StoreV3LiveRoomVO storeV3LiveRoomVO);

    void LIZIZ(ShopStatus shopStatus);

    void LIZJ();

    void LIZLLL(View view, String str);

    void LJ(boolean z);

    void LJFF(StoreUserActionEvent storeUserActionEvent);

    void LJI(String str, Function1<? super ECCurrentPromotion, Unit> function1);

    boolean LJII(View view, String str);

    void LJIIIIZZ();

    void doEventAction(String str, Pair<String, String>... pairArr);
}
