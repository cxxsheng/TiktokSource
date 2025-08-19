package X;

import android.content.Context;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* renamed from: X.0PWZ, reason: invalid class name */
/* loaded from: classes8.dex */
public interface C0PWZ {
    void LIZ();

    void LIZIZ(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> c909610ZfY);

    void LIZJ();

    void LIZLLL(LiveWidget liveWidget, C0PWW c0pww, C650350PWc c650350PWc, Function2<? super String, ? super JSONObject, Unit> function2);

    void LJ();

    void LJFF(Function1<? super Long, Unit> function1);

    void LJI();

    void LJII(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> c909610ZfY);

    void LJIIIIZZ(int i);

    void LJIIIZ(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> c909610ZfY);

    void LJIIJ(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> c909610ZfY);

    Context getContext();

    DataCenter getDataCenter();

    int getLayoutId();

    void onDestroy();
}
