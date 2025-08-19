package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CNU, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CNU extends C05F4 {
    @Override // X.C05F4
    public final int LIZJ() {
        return R.drawable.__res_0x7f086cea;
    }

    @Override // X.C05F4
    public final String LIZLLL() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a1f5);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0CNU(InterfaceC316800CNf action) {
        super(action);
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // X.C05F4
    public final void LJ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.LIZ.disconnect();
    }
}
