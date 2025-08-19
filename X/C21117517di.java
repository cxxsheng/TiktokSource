package X;

import X.AbstractC21112717cw;
import com.bytedance.android.anya.MVIState;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17di, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21117517di<OWNER extends MVIState<?>, STATE extends AbstractC21112717cw<?>> extends AbstractC21117617dj<OWNER, STATE> implements InterfaceC21118417dr, ReadOnlyProperty<OWNER, Object> {
    public final Class<STATE> f;

    @Override // X.AbstractC21117617dj
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{ \"name\": \"");
        sb.append(this.a);
        sb.append("@r\", \"value\": ");
        sb.append(this.b);
        sb.append(" }");
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC21117617dj
    public final boolean LIZIZ(Object obj) {
        MVIState mVIState = (MVIState) obj;
        if (Intrinsics.areEqual(mVIState.getClass(), this.f)) {
            C21117717dk.LIZ(LIZJ(), mVIState);
            return !r0.modifiedProperties.isEmpty();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Incoming state value type [");
        sb.append(AbstractC21112717cw.class);
        sb.append("] is different from previous [");
        sb.append(this.f);
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object obj, KProperty kProperty) {
        return this;
    }

    public C21117517di(Class cls, AbstractC21112717cw abstractC21112717cw, Function1 function1, Function1 function12) {
        super(abstractC21112717cw, function1, function12);
        this.f = cls;
    }
}
