package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ByK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C309730ByK extends C0C1L {
    public final boolean LJFF;

    @Override // X.C0C1L
    public final int LIZLLL() {
        if (this.LJFF) {
            return R.drawable.__res_0x7f086d1d;
        }
        return R.drawable.__res_0x7f086d1c;
    }

    @Override // X.C0C1L
    public final String LJIIIZ() {
        if (this.LJFF) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b28f);
            Intrinsics.checkNotNull(strLJJIII);
            return strLJJIII;
        }
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b28c);
        Intrinsics.checkNotNull(strLJJIII2);
        return strLJJIII2;
    }

    @Override // X.C0C1L
    public final void LJIIJ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.LIZ.showEnlargeCPositionDialog(this.LJFF);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C309730ByK(InterfaceC310990C0w action, boolean z) {
        super(action);
        Intrinsics.checkNotNullParameter(action, "action");
        this.LJFF = z;
    }
}
