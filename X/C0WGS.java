package X;

import android.content.DialogInterface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0WGS, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WGS implements DialogInterface.OnDismissListener {
    public final List<DialogInterface.OnDismissListener> a = new ArrayList();

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ((ArrayList) this.a).clear();
    }
}
