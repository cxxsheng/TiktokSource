package X;

import Y.AObjectS158S0100000_20;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wf8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C832910Wf8 extends C097U {
    public Fragment c;
    public final AObjectS158S0100000_20 d;

    @Override // X.C097U
    public final void j2() {
        Fragment fragment = this.c;
        if (fragment != null && fragment.isAdded()) {
            ((C0YTX) new ViewModelProvider(fragment).get(C0YTX.class)).b.removeObserver(this.d);
        }
        this.c = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C832910Wf8(View v) {
        super(v);
        Intrinsics.checkNotNullParameter(v, "v");
        this.d = new AObjectS158S0100000_20(this, 53);
    }
}
