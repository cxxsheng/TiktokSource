package X;

import Y.AObjectS199S0200000_32;
import com.bytedance.android.live.revenue.core.util.AsyncService;
import com.bytedance.android.livesdk.revenue.sti.IRevIconModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sMb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1628220sMb extends AsyncService implements InterfaceC1628150sMU {
    public final InterfaceC1634610sWu d;

    @Override // com.bytedance.android.live.revenue.core.util.AsyncService
    public final Object LIZJ(Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    public C1628220sMb(InterfaceC1634610sWu revStiService) {
        Intrinsics.checkNotNullParameter(revStiService, "revStiService");
        this.d = revStiService;
    }

    @Override // X.InterfaceC1628150sMU
    public final <M extends IRevIconModel<?>> void OF0(Class<M> modelClass, Function0<? extends M> factory) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(factory, "factory");
        LIZLLL(this.d, new AObjectS199S0200000_32(modelClass, factory, 0));
    }
}
