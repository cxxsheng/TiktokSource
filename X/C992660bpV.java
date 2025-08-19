package X;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bpV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C992660bpV implements InterfaceC992880bpr {
    public final List<InterfaceC992880bpr> a = new ArrayList();

    @Override // X.InterfaceC992880bpr
    public final void onCreate() {
        Iterator<InterfaceC992880bpr> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onCreate();
        }
    }

    @Override // X.InterfaceC992880bpr
    public final void onDestroy() {
        Iterator<InterfaceC992880bpr> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
        ((ArrayList) this.a).clear();
    }

    @Override // X.InterfaceC992880bpr
    public final void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Iterator<InterfaceC992880bpr> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LIZ(view);
        }
    }
}
