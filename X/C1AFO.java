package X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AFO, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AFO<Data, NewData> implements C1AFQ<Data> {
    public final C1AFQ<NewData> LIZ;
    public final Function1<Data, NewData> LIZIZ;

    @Override // X.C1AFQ
    public final void update(Data data) {
        this.LIZ.update(this.LIZIZ.invoke(data));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1AFO(C1AFQ<NewData> observer, Function1<? super Data, ? extends NewData> mapper) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        this.LIZ = observer;
        this.LIZIZ = mapper;
    }
}
