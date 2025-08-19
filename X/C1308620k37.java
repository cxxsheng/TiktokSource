package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k37, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1308620k37 extends AbstractC1309620k4j {
    public final C1304650jwi i;

    @Override // X.AbstractC1330370kcC
    public final int LJIILLIIL() {
        return R.layout.__res_0x7f0d365c;
    }

    public C1308620k37(C1304650jwi c1304650jwi) {
        this.i = c1304650jwi;
    }

    @Override // X.AbstractC1309620k4j
    public final AbstractC1309630k4k LJIJJLI(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return new C1311070k74(view, this.i);
    }
}
