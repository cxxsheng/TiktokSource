package X;

import android.view.View;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CNK, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CNK extends C05F4 {
    public final String LIZIZ;

    @Override // X.C05F4
    public final int LIZJ() {
        return R.drawable.__res_0x7f086cf2;
    }

    @Override // X.C05F4
    public final String LIZLLL() {
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(this.LIZIZ)) {
            return this.LIZIZ;
        }
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a41d);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    @Override // X.C05F4
    public final void LJ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.LIZ.showProfile();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0CNK(InterfaceC316800CNf action, String title) {
        super(action);
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZIZ = title;
    }
}
