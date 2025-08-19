package X;

import com.bytedance.ies.popviewmanager.PopViewState;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xc3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C856480Xc3 implements InterfaceC856520Xc7 {
    public final InterfaceC19822612aL LIZ;
    public final C856600XcF LIZIZ;
    public final AbstractC856610XcG LIZJ;

    @Override // X.InterfaceC856520Xc7
    public final void LIZ(Function4<? super String, ? super PopViewState, ? super PopViewState, ? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ.LJFF(callback);
    }

    public final void LIZIZ(Function4<? super String, ? super PopViewState, ? super PopViewState, ? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ.LIZ(callback);
    }

    public C856480Xc3(InterfaceC19822612aL registry, C856600XcF stateWrapper, AbstractC856610XcG task) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(stateWrapper, "stateWrapper");
        Intrinsics.checkNotNullParameter(task, "task");
        this.LIZ = registry;
        this.LIZIZ = stateWrapper;
        this.LIZJ = task;
    }
}
