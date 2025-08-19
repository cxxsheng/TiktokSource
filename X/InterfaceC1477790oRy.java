package X;

import android.view.View;
import com.bytedance.android.live.xplay.basic.api.XplayBasicState;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0oRy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1477790oRy {
    void LIZ(String str, boolean z);

    void LIZIZ(String str, float f, float f2, float f3, boolean z);

    void LIZJ(float f, float f2, float f3);

    void LJFF(Function2<? super View, ? super String, Unit> function2);

    void LJII(C647860PMn c647860PMn);

    void LJIIIIZZ(C1477850oS4 c1477850oS4);

    List<C648030PNe> LJIIIZ();

    void LJIIJ(C1477620oRh c1477620oRh);

    void LJJLIIJ();

    PublishSubject LJJLIL();

    PublishSubject LJJLJ();

    PublishSubject getOnError();

    XplayBasicState getState();

    View getXplayView();

    void pauseGame();

    void resumeGame();

    int switchRemoteSimulcastStreamType(int i);
}
