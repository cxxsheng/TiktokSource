package X;

import com.bytedance.ies.popviewmanager.PopViewState;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xc4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C856490Xc4 implements InterfaceC856530Xc8 {
    public final C19820912a4 LIZ;
    public final AbstractC856610XcG LIZIZ;

    @Override // X.InterfaceC856530Xc8
    public final void LIZ(Function4<? super String, ? super PopViewState, ? super PopViewState, ? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LJI.getStateWrapper().LJFF(callback);
    }

    public final void LIZIZ(Function4<? super String, ? super PopViewState, ? super PopViewState, ? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LJI.getStateWrapper().LIZ(callback);
    }

    public C856490Xc4(C19820912a4 popViewRegistryWrapper, AbstractC856610XcG task) {
        Intrinsics.checkNotNullParameter(popViewRegistryWrapper, "popViewRegistryWrapper");
        Intrinsics.checkNotNullParameter(task, "task");
        this.LIZ = popViewRegistryWrapper;
        this.LIZIZ = task;
    }
}
