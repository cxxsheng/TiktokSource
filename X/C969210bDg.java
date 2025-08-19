package X;

import com.bytedance.kmp.live.klivedataflow.KLiveDataFlow;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bDg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969210bDg<T> extends AbstractC970140bFB<T> {
    public C969060bDR LIZLLL;
    public final KLiveDataFlow<T> LJ;

    @Override // X.InterfaceC969610bEK
    public final KLiveDataFlow LIZLLL() {
        return this.LJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C969210bDg(C970990bGY<T> config, Function1<? super T, KLiveDataFlow<T>> createValue) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(createValue, "createValue");
        this.LIZLLL = new C969060bDR();
        this.LJ = createValue.invoke(config.LIZLLL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC969610bEK
    public final void LIZ(Boolean bool, final Function1 valueChange) {
        Intrinsics.checkNotNullParameter(valueChange, "valueChange");
        this.LJ.LIZIZ(this.LIZLLL, new InterfaceC374330EfE<Object>() { // from class: X.0bDf
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC374330EfE
            public final void onChanged(Object value) {
                Intrinsics.checkNotNullParameter(value, "value");
                valueChange.invoke(value);
                this.LIZIZ = value;
            }
        }, bool);
    }
}
