package X;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bih, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988440bih implements InterfaceC989510bkQ {
    public boolean a;
    public String b;
    public final List<InterfaceC989510bkQ> c = new ArrayList();

    @Override // X.InterfaceC989510bkQ
    public final void LIZ(String pageUniqueId) {
        Intrinsics.checkNotNullParameter(pageUniqueId, "pageUniqueId");
        if (this.a) {
            return;
        }
        Iterator<InterfaceC989510bkQ> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LIZ(pageUniqueId);
        }
        this.a = true;
        this.b = pageUniqueId;
    }

    @Override // X.InterfaceC989510bkQ
    public final void LIZIZ(String pageUniqueId) {
        Intrinsics.checkNotNullParameter(pageUniqueId, "pageUniqueId");
        if (!TextUtils.equals(pageUniqueId, this.b)) {
            return;
        }
        if (TextUtils.equals(pageUniqueId, this.b)) {
            this.a = false;
            this.b = null;
        }
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            ((InterfaceC989510bkQ) it.next()).LIZIZ(pageUniqueId);
        }
    }
}
