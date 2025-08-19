package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.adaption.ContainerCornerComponent;
import com.ss.android.ugc.aweme.feed.adaption.ContainerCornerExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1IJD, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IJD implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ContainerCornerComponent a;

    public C1IJD(ContainerCornerComponent containerCornerComponent) {
        this.a = containerCornerComponent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup = (ViewGroup) this.a.f9786m.getValue();
        if (viewGroup == null) {
            viewGroup = (ViewGroup) this.a.n.getValue();
        }
        if (C14HE.LJIIJJI() > 0) {
            ContainerCornerComponent.LJLJL(0, ContainerCornerComponent.LJLJJLL((View) this.a.r.getValue(), viewGroup));
            ContainerCornerComponent.LJLJL(0, ContainerCornerComponent.LJLJJLL((View) this.a.s.getValue(), viewGroup));
        } else {
            ContainerCornerComponent.LJLJL(8, (View) this.a.r.getValue());
            ContainerCornerComponent.LJLJL(8, (View) this.a.s.getValue());
        }
        if (C14HE.LJIJ > 0 && ((Number) ContainerCornerExperiment.LIZ.getValue()).intValue() == 2) {
            ContainerCornerComponent.LJLJL(0, ContainerCornerComponent.LJLJJLL((View) this.a.f9787t.getValue(), viewGroup));
            ContainerCornerComponent.LJLJL(0, ContainerCornerComponent.LJLJJLL((View) this.a.u.getValue(), viewGroup));
        } else {
            ContainerCornerComponent.LJLJL(8, (View) this.a.f9787t.getValue());
            ContainerCornerComponent.LJLJL(8, (View) this.a.u.getValue());
        }
    }
}
