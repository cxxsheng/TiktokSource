package X;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0HrC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458190HrC {
    public static final C458190HrC[] LIZLLL = new C458190HrC[6];
    public Parcel LIZ;
    public Parcel LIZIZ;
    public boolean LIZJ;

    public final void LIZLLL() {
        Parcel parcel = this.LIZ;
        if (parcel == null) {
            return;
        }
        if (this.LIZJ) {
            int i = parcel.readInt();
            int iDataPosition = this.LIZ.dataPosition();
            this.LIZ.setDataPosition(iDataPosition + i);
            Parcel parcelObtain = Parcel.obtain();
            this.LIZIZ = parcelObtain;
            parcelObtain.setDataPosition(0);
            this.LIZIZ.appendFrom(this.LIZ, iDataPosition, i);
            this.LIZIZ.setDataPosition(0);
            return;
        }
        this.LIZIZ = Parcel.obtain();
    }

    public final void LIZ() {
        int i = 0;
        if (this.LIZJ) {
            this.LIZIZ.recycle();
        } else if (this.LIZ != null) {
            int iDataSize = this.LIZIZ.dataSize();
            this.LIZ.writeInt(iDataSize);
            this.LIZ.appendFrom(this.LIZIZ, 0, iDataSize);
            this.LIZIZ.recycle();
        }
        this.LIZIZ = null;
        this.LIZ = null;
        this.LIZJ = false;
        C458190HrC[] c458190HrCArr = LIZLLL;
        synchronized (c458190HrCArr) {
            do {
                if (c458190HrCArr[i] == null) {
                    c458190HrCArr[i] = this;
                    return;
                }
                i++;
            } while (i < 6);
        }
    }

    public final void LJ(List list) {
        Parcel parcel = this.LIZIZ;
        if (parcel == null) {
            return;
        }
        if (list == null) {
            parcel.writeInt(-1);
            return;
        }
        int size = list.size();
        Parcel parcel2 = this.LIZIZ;
        if (parcel2 != null) {
            parcel2.writeInt(size);
        }
        for (int i = 0; i < size; i++) {
            Parcelable parcelable = (Parcelable) list.get(i);
            Parcel parcel3 = this.LIZIZ;
            if (parcel3 != null) {
                parcel3.writeParcelable(parcelable, 0);
            }
        }
    }

    public C458190HrC(Parcel parcel, boolean z) {
        this.LIZ = parcel;
        this.LIZJ = z;
    }

    public static C458190HrC LIZIZ(Parcel parcel, boolean z) {
        C458190HrC[] c458190HrCArr = LIZLLL;
        synchronized (c458190HrCArr) {
            int i = 0;
            do {
                C458190HrC c458190HrC = c458190HrCArr[i];
                if (c458190HrC != null) {
                    c458190HrCArr[i] = null;
                    c458190HrC.LIZ = parcel;
                    c458190HrC.LIZJ = z;
                    return c458190HrC;
                }
                i++;
            } while (i < 6);
            return new C458190HrC(parcel, z);
        }
    }

    public final void LIZJ(ClassLoader classLoader, List list) {
        int i;
        Parcelable parcelable;
        Parcel parcel = this.LIZIZ;
        int i2 = 0;
        if (parcel == null) {
            i = 0;
        } else {
            i = parcel.readInt();
            if (i == -1) {
                ((ArrayList) list).clear();
                return;
            }
        }
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size();
        while (true) {
            Parcelable parcelable2 = null;
            if (i2 >= size || i2 >= i) {
                break;
            }
            Parcel parcel2 = this.LIZIZ;
            if (parcel2 != null) {
                parcelable2 = parcel2.readParcelable(classLoader);
            }
            arrayList.set(i2, parcelable2);
            i2++;
        }
        while (i2 < i) {
            Parcel parcel3 = this.LIZIZ;
            if (parcel3 == null) {
                parcelable = null;
            } else {
                parcelable = parcel3.readParcelable(classLoader);
            }
            arrayList.add(parcelable);
            i2++;
        }
        while (i2 < size) {
            arrayList.remove(i);
            i2++;
        }
    }
}
