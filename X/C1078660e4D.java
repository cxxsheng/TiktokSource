package X;

import com.ss.android.ugc.aweme.dsp.playpage.widget.custom.ViewTooltip;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e4D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1078660e4D implements InterfaceC1077380e29 {
    @Override // X.InterfaceC1077380e29
    public final void LIZ(C1077350e26 view, ViewTooltip.HideReason hideReason) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(hideReason, "hideReason");
        int i = C1078670e4E.LIZ[hideReason.ordinal()];
        if (i != 1 && i != 2) {
        } else {
            throw null;
        }
    }
}
