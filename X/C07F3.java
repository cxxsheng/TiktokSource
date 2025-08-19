package X;

import android.app.Dialog;
import androidx.lifecycle.MutableLiveData;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.07F3, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07F3 {
    public static volatile C07F3 LJI;
    public static volatile int LJII;
    public final MutableLiveData<Boolean> LIZ = new MutableLiveData<>();
    public final Set<String> LIZIZ = new HashSet();
    public boolean LIZJ = false;
    public boolean LIZLLL = false;
    public final Map<String, WeakReference<Dialog>> LJ = new HashMap();
    public final Map<String, InterfaceC1030760cox> LJFF = new HashMap();

    public static boolean LJ() {
        if (LJII > 0) {
            return true;
        }
        return false;
    }

    public final void LIZ() {
        LJII++;
        this.LIZ.postValue(Boolean.TRUE);
    }

    public static C07F3 LIZLLL() {
        if (LJI == null) {
            synchronized (C07F3.class) {
                if (LJI == null) {
                    LJI = new C07F3();
                }
            }
        }
        return LJI;
    }

    public final void LJFF() {
        LJII--;
        if (LJII < 0) {
            LJII = 0;
        }
        if (LJII == 0) {
            this.LIZ.postValue(Boolean.FALSE);
        }
    }

    public final void LJI(String str) {
        ((HashMap) this.LJ).remove(str);
    }

    public final Dialog LIZJ(String str) {
        Reference reference = (Reference) ((HashMap) this.LJ).get(str);
        if (reference != null) {
            return (Dialog) reference.get();
        }
        return null;
    }

    public final void LJII(String str, InterfaceC1030760cox interfaceC1030760cox) {
        if (str == null) {
            return;
        }
        ((HashMap) this.LJFF).put(str, interfaceC1030760cox);
    }

    public final void LIZIZ(Dialog dialog, String str) {
        ((HashMap) this.LJ).put(str, new WeakReference(dialog));
        ((HashSet) this.LIZIZ).add(str);
    }
}
