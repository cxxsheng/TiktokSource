package X;

import com.bytedance.ies.popviewmanager.PopViewState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12aa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19824112aa<PopView> extends AbstractC19823812aX<PopView> {
    public final boolean LJFF(C112J context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C14UK.LIZ.LIZ(context, i);
    }

    @Override // X.AbstractC856610XcG
    public final void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        super.onPopViewStateChanged(fromState, toState);
        C14UK.LIZ.LIZIZ(fromState, toState, -1);
    }
}
