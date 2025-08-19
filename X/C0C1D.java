package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C1D, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C1D extends C0C1L {
    @Override // X.C0C1L
    public final int LIZLLL() {
        return R.drawable.__res_0x7f086cea;
    }

    @Override // X.C0C1L
    public final String LJIIIZ() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a1f5);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0C1D(InterfaceC310990C0w action) {
        super(action);
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // X.C0C1L
    public final void LJIIJ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.LIZ.disconnect();
    }
}
