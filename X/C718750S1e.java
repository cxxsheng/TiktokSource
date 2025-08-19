package X;

import androidx.lifecycle.MutableLiveData;

/* renamed from: X.0S1e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C718750S1e {
    public static int LIZ;
    public static int LIZIZ = 100;
    public static final MutableLiveData<Integer> LIZJ = new MutableLiveData<>();
    public static int LIZLLL;
    public static int LJ;
    public static final MutableLiveData<Integer> LJFF;

    static {
        new MutableLiveData();
        LIZLLL = 50;
        LJ = 50;
        LJFF = new MutableLiveData<>();
    }

    public static int LIZIZ() {
        int i = LJ + 1;
        LJ = i;
        int i2 = LIZIZ;
        if (i >= i2) {
            int i3 = i2 + 50;
            LIZIZ = i3;
            LIZJ.setValue(Integer.valueOf(i3));
        }
        return LJ;
    }

    public static int LIZ() {
        int i = LIZ + 1;
        LIZ = i;
        if (i >= LIZLLL) {
            int i2 = LIZIZ + 50;
            LIZIZ = i2;
            LIZJ.setValue(Integer.valueOf(i2));
            int i3 = LIZLLL + 50;
            LIZLLL = i3;
            LJ = i3;
            LJFF.setValue(Integer.valueOf(i3));
        }
        return LIZ;
    }
}
