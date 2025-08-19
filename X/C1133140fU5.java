package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.ug_common.capsule.PendantCapsuleView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fU5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133140fU5 extends AbstractC1130440fPj {
    public PendantCapsuleView c;
    public float d;

    @Override // X.InterfaceC1133400fUV
    public final void hide() {
        PendantCapsuleView pendantCapsuleView = this.c;
        if (pendantCapsuleView != null) {
            pendantCapsuleView.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1133400fUV
    public final void show() {
        PendantCapsuleView pendantCapsuleView = this.c;
        if (pendantCapsuleView != null) {
            pendantCapsuleView.setVisibility(0);
        }
    }

    @Override // X.AbstractC1130440fPj
    public final View LIZLLL(ViewGroup parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Context context = parentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        PendantCapsuleView pendantCapsuleView = new PendantCapsuleView(context, null, 0, 0);
        this.c = pendantCapsuleView;
        pendantCapsuleView.setVisibility(8);
        PendantCapsuleView pendantCapsuleView2 = this.c;
        if (pendantCapsuleView2 != null) {
            pendantCapsuleView2.setPendantSizeScale(this.d);
        }
        return this.c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1133140fU5(ViewGroup pendant, InterfaceC1136760fZv bContext) {
        super(pendant, bContext);
        Intrinsics.checkNotNullParameter(pendant, "pendant");
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        this.d = 1.0f;
    }
}
