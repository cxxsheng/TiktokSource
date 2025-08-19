package X;

import android.view.View;
import com.bytedance.android.live.xplay.basic.api.XplayBasicState;
import com.bytedance.android.live.xplay.basic.api.XplayException;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0PMo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public interface InterfaceC647870PMo {
    void LIZ(String str, boolean z);

    void LIZIZ(String str, float f, float f2, float f3, boolean z);

    void LIZJ(float f, float f2, float f3);

    Observable<InterfaceC644720PAl> LIZLLL();

    void LJFF(Function2<? super View, ? super String, Unit> function2);

    void LJII(C647860PMn c647860PMn);

    Observable<XplayException> LJIIIIZZ();

    Observable<XplayBasicState> LJIIIZ();

    List<C648030PNe> LLZZLLIL();

    View getXplayView();

    int switchRemoteSimulcastStreamType(int i);
}
