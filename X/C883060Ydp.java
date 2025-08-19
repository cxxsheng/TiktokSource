package X;

import androidx.collection.RenamedSparseArrayCompat;

/* renamed from: X.0Ydp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C883060Ydp {
    public static final float[] LIZ = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};
    public static volatile RenamedSparseArrayCompat<C0F04> LIZIZ = new RenamedSparseArrayCompat<>(10);
    public static final Object[] LIZJ;

    static {
        Object[] objArr = new Object[0];
        LIZJ = objArr;
        synchronized (objArr) {
            LIZJ(LIZIZ, 1.15f, new C787720UoR(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            LIZJ(LIZIZ, 1.3f, new C787720UoR(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            LIZJ(LIZIZ, 1.5f, new C787720UoR(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            LIZJ(LIZIZ, 1.8f, new C787720UoR(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            LIZJ(LIZIZ, 2.0f, new C787720UoR(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        if ((LIZIZ.keyAt(0) / 100.0f) - 0.01f > 1.03f) {
            return;
        }
        "You should only apply non-linear scaling to font scales > 1".toString();
        throw new IllegalStateException("You should only apply non-linear scaling to font scales > 1");
    }

    public static C0F04 LIZ(float f) {
        float fKeyAt;
        C0F04 c0f04ValueAt;
        int i = 0;
        if (f >= 1.03f) {
            int i2 = (int) (f * 100.0f);
            C0F04 c0f04 = LIZIZ.get(i2);
            if (c0f04 != null) {
                return c0f04;
            }
            int iIndexOfKey = LIZIZ.indexOfKey(i2);
            if (iIndexOfKey >= 0) {
                return LIZIZ.valueAt(iIndexOfKey);
            }
            int i3 = (-(iIndexOfKey + 1)) - 1;
            int i4 = i3 + 1;
            if (i4 >= LIZIZ.size()) {
                C787720UoR c787720UoR = new C787720UoR(new float[]{1.0f}, new float[]{f});
                synchronized (LIZJ) {
                    RenamedSparseArrayCompat<C0F04> renamedSparseArrayCompatM60clone = LIZIZ.m60clone();
                    LIZJ(renamedSparseArrayCompatM60clone, f, c787720UoR);
                    LIZIZ = renamedSparseArrayCompatM60clone;
                }
                return c787720UoR;
            }
            float[] fArr = LIZ;
            if (i3 < 0) {
                c0f04ValueAt = new C787720UoR(fArr, fArr);
                fKeyAt = 1.0f;
            } else {
                fKeyAt = LIZIZ.keyAt(i3) / 100.0f;
                c0f04ValueAt = LIZIZ.valueAt(i3);
            }
            float fLIZ = C799840VJb.LIZ(0.0f, 1.0f, fKeyAt, LIZIZ.keyAt(i4) / 100.0f, f);
            C0F04 c0f04ValueAt2 = LIZIZ.valueAt(i4);
            float[] fArr2 = new float[9];
            do {
                float f2 = fArr[i];
                float fLIZ2 = c0f04ValueAt.LIZ(f2);
                fArr2[i] = fLIZ2 + ((c0f04ValueAt2.LIZ(f2) - fLIZ2) * fLIZ);
                i++;
            } while (i < 9);
            C787720UoR c787720UoR2 = new C787720UoR(fArr, fArr2);
            LIZIZ(f, c787720UoR2);
            return c787720UoR2;
        }
        return null;
    }

    public static void LIZIZ(float f, C787720UoR c787720UoR) {
        synchronized (LIZJ) {
            RenamedSparseArrayCompat<C0F04> renamedSparseArrayCompatM60clone = LIZIZ.m60clone();
            LIZJ(renamedSparseArrayCompatM60clone, f, c787720UoR);
            LIZIZ = renamedSparseArrayCompatM60clone;
        }
    }

    public static void LIZJ(RenamedSparseArrayCompat renamedSparseArrayCompat, float f, C787720UoR c787720UoR) {
        renamedSparseArrayCompat.put((int) (f * 100.0f), c787720UoR);
    }
}
