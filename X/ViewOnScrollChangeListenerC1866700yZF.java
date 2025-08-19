package X;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0yZF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class ViewOnScrollChangeListenerC1866700yZF implements View.OnScrollChangeListener {
    public final List<View.OnScrollChangeListener> LIZ = new ArrayList();

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        Iterator<View.OnScrollChangeListener> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onScrollChange(view, i, i2, i3, i4);
        }
    }
}
