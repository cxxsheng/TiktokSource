package X;

import android.content.Context;
import android.widget.ImageView;
import androidx.lifecycle.ViewModel;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0sLs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1627770sLs<STATE> extends InterfaceC1627790sLu {
    C1627450sLM LIZJ(int i);

    Observable<Long> LIZLLL();

    void LJ();

    Long LJI();

    void LJII(STATE state);

    <T extends InterfaceC1627490sLQ> T LJIIIZ(Class<T> cls);

    void LJIIJ(long j, Long l, Object obj, Function1 function1);

    boolean LJIIJJI(Disposable disposable);

    @Deprecated(message = "计划删除，请勿新增使用")
    ImageView LJIILIIL(float f, float f2, int i);

    Long LJIILLIIL();

    boolean LJIJI(Disposable disposable);

    void LJIJJLI(String str);

    void LJIL();

    Context getContext();

    STATE getCurrentState();

    InterfaceC1627490sLQ getCurrentView();

    ViewModel getDataContext();

    void performClick();
}
