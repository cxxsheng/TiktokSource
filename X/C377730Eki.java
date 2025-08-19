package X;

import com.ss.android.ugc.aweme.localize.storage.model.LocalizeException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C377730Eki<V> implements InterfaceC377610EkW<V> {
    public final V LIZ;

    @Override // X.InterfaceC378420Elp
    public final V commit() {
        return this.LIZ;
    }

    @Override // X.InterfaceC378420Elp
    public final Object LIZIZ(Continuation<? super V> continuation) {
        return this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C377730Eki(C378090ElI c378090ElI) {
        this.LIZ = c378090ElI;
    }

    @Override // X.InterfaceC377610EkW
    public final InterfaceC377610EkW LIZ(C377460EkH param, Class tableEntity) {
        Intrinsics.checkNotNullParameter(tableEntity, "tableEntity");
        Intrinsics.checkNotNullParameter(param, "param");
        return new C377730Eki(C377370Ek8.LIZ(new LocalizeException("no impl", -1)));
    }
}
