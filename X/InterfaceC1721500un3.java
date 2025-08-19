package X;

import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;

/* renamed from: X.0un3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1721500un3 {
    <S extends State, L extends BasicRipsLogic<S>, T extends RipsUI<L, S>> void bindInternal(T t2, int i, Class<T> cls, Class<L> cls2, Class<S> cls3);

    InterfaceC1728110uxi getRipsContext();

    RipsScene getScene();
}
