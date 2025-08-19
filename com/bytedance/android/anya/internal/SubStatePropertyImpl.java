package com.bytedance.android.anya.internal;

import X.AbstractC21117617dj;
import X.C21117717dk;
import X.InterfaceC21118617dt;
import com.bytedance.android.anya.MVIState;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS568S0200000_43;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class SubStatePropertyImpl<OWNER extends MVIState<?>, STATE extends MVIState<?>> extends AbstractC21117617dj<OWNER, STATE> implements InterfaceC21118617dt<OWNER, STATE>, ReadOnlyProperty<OWNER, InterfaceC21118617dt<OWNER, STATE>> {
    public final Class<STATE> f;

    @Override // X.AbstractC21117617dj
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{ \"name\": \"");
        sb.append(this.a);
        sb.append("@s\", \"value\": ");
        sb.append(this.b);
        sb.append(", \"type\": \"");
        sb.append(this.f.getCanonicalName());
        sb.append("\" } ");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(MVIState<?> mVIState) {
        this.b = mVIState;
        mVIState.notifyParentNodeChange = new ALambdaS874S0100000_43((SubStatePropertyImpl) this, 12);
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
        sb.append(mVIState.getClass());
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

    public SubStatePropertyImpl(Class cls, MVIState mVIState, Function1 function1, Function1 function12) {
        super(mVIState, function1, function12);
        this.f = cls;
        if (mVIState != null) {
            mVIState.notifyParentNodeChange = new ALambdaS568S0200000_43(this, function1, 7);
        }
    }
}
