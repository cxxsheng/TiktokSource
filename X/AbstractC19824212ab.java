package X;

import com.bytedance.ies.popviewmanager.PopViewState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12ab, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19824212ab<PopView> extends AbstractC19824012aZ<PopView> {
    @Override // X.AbstractC856610XcG
    public void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        super.onPopViewStateChanged(fromState, toState);
        C14UK.LIZ.LIZIZ(fromState, toState, -1);
    }
}
