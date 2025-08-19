package X;

import android.app.Dialog;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0nlk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1451610nlk extends C1455780nsT {
    public final ArrayList<Dialog> f = new ArrayList<>();

    @Override // X.C1455780nsT, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Iterator<Dialog> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().dismiss();
        }
        this.f.clear();
    }
}
