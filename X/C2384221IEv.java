package X;

import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.Arrays;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS577S0200000_52;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IEv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384221IEv<State extends C2Model> {
    public final State LIZ;
    public final State LIZIZ;
    public final C2FeedPayloads LIZJ;

    public C2384221IEv(State pre, State target) {
        Intrinsics.checkNotNullParameter(pre, "pre");
        Intrinsics.checkNotNullParameter(target, "target");
        this.LIZ = pre;
        this.LIZIZ = target;
        this.LIZJ = new C2FeedPayloads();
    }

    public final void LIZ(C1686720tsx[] field, Function1 stateField) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(stateField, "stateField");
        C2FeedPayloads c2FeedPayloads = this.LIZJ;
        Object[] field2 = Arrays.copyOf(field, field.length);
        ALambdaS577S0200000_52 aLambdaS577S0200000_52 = new ALambdaS577S0200000_52(stateField, (Function1<C2Model, ? extends Object>) this, (C2384221IEv<C2Model>) 8);
        c2FeedPayloads.getClass();
        Intrinsics.checkNotNullParameter(field2, "field");
        if (((Boolean) aLambdaS577S0200000_52.invoke()).booleanValue()) {
            CollectionsKt__MutableCollectionsKt.addAll(c2FeedPayloads.LIZ, field2);
        }
    }
}
