package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;

/* renamed from: X.1EcS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2289331EcS implements InterfaceC2289521Ecl {
    public final /* synthetic */ RecyclerView LIZ;

    public final int LIZ() {
        return this.LIZ.getChildCount();
    }

    public C2289331EcS(RecyclerView recyclerView) {
        this.LIZ = recyclerView;
    }

    public final void LIZIZ(int i) {
        View childAt = this.LIZ.getChildAt(i);
        if (childAt != null) {
            this.LIZ.dispatchChildDetached(childAt);
            childAt.clearAnimation();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this.LIZ, i);
    }
}
