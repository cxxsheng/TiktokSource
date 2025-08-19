package X;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bg2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C986790bg2 implements InterfaceC986800bg3 {
    public final List<InterfaceC986800bg3> a = new ArrayList();
    public boolean b;

    @Override // X.InterfaceC986800bg3
    public final void unbind() {
        if (this.b) {
            Iterator<InterfaceC986800bg3> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().unbind();
            }
            this.b = false;
        }
    }

    public final void LIZLLL(AbstractC986720bfv presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        ((ArrayList) this.a).add(presenter);
    }

    @Override // X.InterfaceC986800bg3
    public final void LIZIZ(InterfaceC986780bg1 interfaceC986780bg1, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Iterator<InterfaceC986800bg3> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(interfaceC986780bg1, view);
        }
        this.b = true;
    }
}
