package X;

import android.content.Context;
import android.widget.ImageView;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;

/* renamed from: X.17S3, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17S3<STATE> {
    C1627830sLy LIZJ(int i);

    Observable<Long> LIZLLL();

    void LJFF();

    void LJII(STATE state);

    <T extends InterfaceC21071517Re> T LJIIIZ(Class<T> cls);

    void LJIIJ(long j, Long l, Object obj, Function1 function1);

    boolean LJIIJJI(Disposable disposable);

    @Deprecated(message = "计划删除，请勿新增使用")
    ImageView LJIILIIL(float f, float f2, int i);

    int LJIILL(int i, long j);

    Long LJIILLIIL();

    long LJIIZILJ(int i);

    boolean LJIJI(Disposable disposable);

    void LJIL();

    void LJJI(String str);

    Context getContext();

    STATE getCurrentState();

    InterfaceC21071517Re getCurrentView();

    void showNormalState();
}
