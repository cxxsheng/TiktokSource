package X;

import android.text.TextUtils;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16AK, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16AK extends C16AL {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16AK(View origin) {
        super(origin);
        Intrinsics.checkNotNullParameter(origin, "origin");
    }

    @Override // X.C16AL
    public final void LJ(C16AJ state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.LJFF == null || this.i || this.k) {
            super.LJ(state);
        }
    }

    @Override // X.C16AL
    public final void LIZ(C16AJ state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.LJFF != null && !this.i && !this.k && !this.j) {
            this.e.setVisibility(0);
            this.e.setAlpha(1.0f);
            if (TextUtils.isEmpty(state.LIZIZ)) {
                this.e.setVisibility(8);
            }
            this.d.setVisibility(0);
            this.d.setAlpha(1.0f);
            this.d.setText(state.LIZIZ);
            this.f.setText(state.LIZJ);
            return;
        }
        super.LIZ(state);
    }
}
