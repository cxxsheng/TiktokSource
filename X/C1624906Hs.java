package X;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.06Hs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1624906Hs extends Fragment {
    public static final String f = C1624906Hs.class.getCanonicalName();
    public View c;
    public final List<AbstractC1625006Ht> d = new CopyOnWriteArrayList();
    public int e = 0;

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        this.e = 4;
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        this.e = 3;
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.e = 2;
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.e = 5;
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        if (this.e == 6) {
            return;
        }
        this.e = 6;
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            AbstractC1625006Ht abstractC1625006Ht = (AbstractC1625006Ht) it.next();
            Iterator it2 = ((HashSet) abstractC1625006Ht.LIZIZ).iterator();
            while (it2.hasNext()) {
                Dialog dialog = (Dialog) it2.next();
                if (dialog != null && dialog.isShowing()) {
                    dialog.dismiss();
                }
            }
            ((HashSet) abstractC1625006Ht.LIZIZ).clear();
        }
        ((CopyOnWriteArrayList) this.d).clear();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.e = 1;
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((AbstractC1625006Ht) it.next()).LIZ = this.c;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }
}
