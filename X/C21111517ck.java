package X;

import X.InterfaceC289520BGh;
import com.bytedance.android.anya.BaseMVIView;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.anya.internal.DelegatingMVIBindingImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.17ck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21111517ck<STATE extends MVIState<?>, ACTION extends InterfaceC289520BGh, VIEW extends BaseMVIView<STATE, ACTION>> extends DelegatingMVIBindingImpl<STATE, ACTION, VIEW> {
    public final int LJI;

    public C21111517ck(InterfaceC21112017cp<?, ACTION> interfaceC21112017cp, VIEW view, STATE state, int i, Function1<? super DelegatingMVIBindingImpl<STATE, ACTION, VIEW>, Unit> function1) {
        super(interfaceC21112017cp, view, state, function1);
        this.LJI = i;
    }
}
