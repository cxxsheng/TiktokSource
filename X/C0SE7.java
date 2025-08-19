package X;

import androidx.lifecycle.MutableLiveData;

/* renamed from: X.0SE7, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SE7 {
    public static int LIZ;
    public static int LIZIZ = 100;
    public static final MutableLiveData<Integer> LIZJ = new MutableLiveData<>();
    public static final MutableLiveData<Integer> LIZLLL = new MutableLiveData<>();
    public static int LJ = 50;
    public static int LJFF = 50;
    public static final MutableLiveData<Integer> LJI = new MutableLiveData<>();

    public static int LIZ() {
        int i = LIZ + 1;
        LIZ = i;
        if (i >= LJ) {
            int i2 = LIZIZ + 50;
            LIZIZ = i2;
            LIZJ.setValue(Integer.valueOf(i2));
            int i3 = LJ + 50;
            LJ = i3;
            LJFF = i3;
            LJI.setValue(Integer.valueOf(i3));
        }
        return LIZ;
    }
}
