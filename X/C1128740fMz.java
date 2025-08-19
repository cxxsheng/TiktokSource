package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fMz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1128740fMz implements InterfaceC1128130fM0 {
    public final View LIZ;

    @Override // X.InterfaceC1128130fM0
    public final void release() {
    }

    @Override // X.InterfaceC1128130fM0
    public final View getView() {
        return this.LIZ;
    }

    public C1128740fMz(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
    }
}
