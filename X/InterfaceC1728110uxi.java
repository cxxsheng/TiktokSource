package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.RipsBackPressDispatcher;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0uxi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1728110uxi {
    InterfaceC834820WiD LIZ();

    void LIZIZ(Method method, Function1<? super Object[], ? extends Object> function1);

    void LIZJ(InterfaceC1867010yZk interfaceC1867010yZk);

    boolean LIZLLL(Class<? extends RipsUI<?, ?>> cls);

    C19527011Ld LJ();

    <S extends State, L extends BasicRipsLogic<S>, T extends RipsUI<L, S>> void LJFF(InterfaceC2277001Dxf interfaceC2277001Dxf, T t2, Class<T> cls, Class<L> cls2, Class<S> cls3);

    C2279821E5h LJI();

    RipsBackPressDispatcher LJII();

    Context LJIIIIZZ();

    void bindInternal(RipsUI ripsUI, int i, Class cls, Class cls2, Class cls3);

    void clean();

    LifecycleOwner getLifecycleOwner();
}
