package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k3v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1309120k3v extends AbstractC1309620k4j {
    public final boolean i;
    public Function0<Unit> j;

    @Override // X.AbstractC1330370kcC
    public final int LJIILLIIL() {
        if (this.i) {
            return R.layout.__res_0x7f0d3656;
        }
        return R.layout.__res_0x7f0d3657;
    }

    public C1309120k3v(boolean z) {
        this.i = z;
    }

    @Override // X.AbstractC1309620k4j
    public final AbstractC1309630k4k LJIJJLI(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return new C1309110k3u(view, this);
    }
}
