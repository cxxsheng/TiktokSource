package X;

import androidx.lifecycle.MutableLiveData;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: X.07Cu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1866907Cu {
    public static volatile C1866907Cu LIZIZ;
    public static volatile int LIZJ;
    public final MutableLiveData<Boolean> LIZ = new MutableLiveData<>();

    public final void LIZ() {
        LIZJ++;
        this.LIZ.postValue(Boolean.TRUE);
    }

    public C1866907Cu() {
        new HashSet();
        new HashMap();
    }

    public static C1866907Cu LIZIZ() {
        if (LIZIZ == null) {
            synchronized (C1866907Cu.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C1866907Cu();
                }
            }
        }
        return LIZIZ;
    }

    public final void LIZJ() {
        LIZJ--;
        if (LIZJ < 0) {
            LIZJ = 0;
        }
        if (LIZJ == 0) {
            this.LIZ.postValue(Boolean.FALSE);
        }
    }
}
