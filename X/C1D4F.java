package X;

import X.C1D4Z;
import com.ss.android.ugc.aweme.familiar.dot.processor.FTDHandlerManager;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D4F, reason: invalid class name */
/* loaded from: classes44.dex */
public abstract class C1D4F<DATA extends C1D4Z> {
    public final C2254101D4j LIZ;
    public final FTDHandlerManager LIZIZ;

    public abstract void LIZIZ(C1D4W c1d4w);

    public abstract void LIZJ(InterfaceC2254111D4k interfaceC2254111D4k, Function1 function1);

    public static InterfaceC2253951D3u LIZ() {
        return FamiliarTabService.INSTANCE.dotService().LJIJJLI();
    }

    public C1D4F(C2254101D4j mobHelper, FTDHandlerManager processor) {
        Intrinsics.checkNotNullParameter(mobHelper, "mobHelper");
        Intrinsics.checkNotNullParameter(processor, "processor");
        this.LIZ = mobHelper;
        this.LIZIZ = processor;
    }
}
