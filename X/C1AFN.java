package X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AFN, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AFN<Data> implements C1AFQ<Data> {
    public final C1AFQ<Data> LIZ;
    public final Function1<Data, Boolean> LIZIZ;

    @Override // X.C1AFQ
    public final void update(Data data) {
        if (this.LIZIZ.invoke(data).booleanValue()) {
            this.LIZ.update(data);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1AFN(C1AFQ<Data> observer, Function1<? super Data, Boolean> filter) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.LIZ = observer;
        this.LIZIZ = filter;
    }
}
