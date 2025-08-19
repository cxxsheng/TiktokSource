package X;

import X.InterfaceC21117017dd;
import com.bytedance.android.anya.MVIState;
import kotlin.TypeCastException;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17da, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21116717da<OWNER extends MVIState<OWNER>, T, P extends InterfaceC21117017dd<OWNER, T>> implements InterfaceC21118317dq<OWNER, T, P> {
    public final P LIZ;

    public C21116717da(AbstractC21117617dj abstractC21117617dj) {
        this.LIZ = abstractC21117617dj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ReadOnlyProperty LIZ(KProperty kProperty) {
        P p = this.LIZ;
        if (p != null) {
            AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) p;
            abstractC21117617dj.a = kProperty.getName();
            ((AbstractC21117617dj) this.LIZ).e.invoke(abstractC21117617dj);
            return (ReadOnlyProperty) abstractC21117617dj;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.anya.internal.BasePropertyImpl<OWNER, T>");
    }
}
