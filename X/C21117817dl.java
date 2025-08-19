package X;

import com.bytedance.android.anya.MVIState;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS568S0200000_43;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17dl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21117817dl<OWNER extends MVIState<?>, STATE extends MVIState<?>> extends AbstractC21117617dj<OWNER, InterfaceC21120717eE<STATE>> implements InterfaceC21118117do<OWNER, STATE>, ReadOnlyProperty<OWNER, InterfaceC21118117do<OWNER, STATE>> {
    @Override // X.AbstractC21117617dj
    public final boolean LIZIZ(Object obj) {
        List list = (List) obj;
        if (LIZJ() != list && ((C21120317eA) LIZJ()).LJJ(list)) {
            return true;
        }
        return false;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object obj, KProperty kProperty) {
        return this;
    }

    public C21117817dl(List list, Function1 function1, Function1 function12) {
        super(new C21120317eA(null), function1, function12);
        C21120317eA c21120317eA = (C21120317eA) LIZJ();
        c21120317eA.a = new ALambdaS568S0200000_43(this, list, 6);
        c21120317eA.addAll(list);
    }
}
