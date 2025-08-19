package X;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06MU, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06MU implements C1G0L {
    public final WeakReference<ViewGroup> LIZ;

    @Override // X.C1G0L
    public final void LIZ() {
    }

    @Override // X.C1G0L
    public final void LIZJ(C956230ask dslData, String data) {
        Intrinsics.checkNotNullParameter(dslData, "dslData");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.C1G0L
    public final int LIZLLL() {
        return 1;
    }

    @Override // X.C1G0L
    public final ViewGroup LIZIZ() {
        return this.LIZ.get();
    }

    @Override // X.C1G0L
    public final void LJ() {
        ViewGroup viewGroup = this.LIZ.get();
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
    }

    public C06MU(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.LIZ = new WeakReference<>(viewGroup);
    }
}
