package X;

import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.ies.popviewmanager.SimpleCustomPopViewTask;
import com.ss.android.ugc.aweme.guide.edgeleftslideguide.EdgeLeftSlideTrigger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19f2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21635319f2 extends SimpleCustomPopViewTask {
    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    @Override // X.AbstractC19821912aE
    public final void dismiss() {
    }

    @Override // X.AbstractC856610XcG
    public final void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        if (toState != PopViewState.ON_FAILED) {
            PopViewState popViewState = PopViewState.ON_DISMISSED;
        }
        super.onPopViewStateChanged(fromState, toState);
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        EdgeLeftSlideTrigger edgeLeftSlideTrigger = EdgeLeftSlideTrigger.LIZ;
        edgeLeftSlideTrigger.getClass();
        InterfaceC21635219f1 interfaceC21635219f1 = (InterfaceC21635219f1) PopViewManager.LIZLLL(C0LNW.LIZ(edgeLeftSlideTrigger));
        if (interfaceC21635219f1 == null) {
            wrapper.LIZJ();
        } else {
            interfaceC21635219f1.LJJII(new C2243671Cl0(wrapper));
        }
    }
}
