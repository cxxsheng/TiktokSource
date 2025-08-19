package X;

import androidx.fragment.app.FragmentActivity;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gcM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1176710gcM extends AbstractC1178090gea {
    public final Set<InterfaceC1176720gcN> b;

    @Override // X.AbstractC1178090gea, X.InterfaceC1176720gcN
    public final void finish() {
        Iterator<InterfaceC1176720gcN> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().finish();
        }
    }

    @Override // X.AbstractC1178090gea, X.InterfaceC1176720gcN
    public void onDestroy() {
        Iterator<InterfaceC1176720gcN> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
    }

    @Override // X.AbstractC1178090gea, X.InterfaceC1176720gcN
    public final void onPause() {
        Iterator<InterfaceC1176720gcN> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onPause();
        }
    }

    @Override // X.AbstractC1178090gea, X.InterfaceC1176720gcN
    public final void onResume() {
        Iterator<InterfaceC1176720gcN> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onResume();
        }
    }

    @Override // X.AbstractC1178090gea, X.InterfaceC1176720gcN
    public void onStart() {
        Iterator<InterfaceC1176720gcN> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onStart();
        }
    }

    @Override // X.AbstractC1178090gea, X.InterfaceC1176720gcN
    public void onStop() {
        Iterator<InterfaceC1176720gcN> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onStop();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1176710gcM(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.b = new HashSet();
    }
}
