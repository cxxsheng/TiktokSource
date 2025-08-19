package X;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: X.0HBB, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0HBB extends Binder implements C0HBA {
    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    public static C0HBA getDefaultImpl() {
        return C0HBC.b;
    }

    public C0HBB() {
        attachInterface(this, "com.ss.android.push_common_lib.ICrossProcessAIDL");
    }

    public static C0HBA asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.push_common_lib.ICrossProcessAIDL");
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof C0HBA)) {
            return (C0HBA) iInterfaceQueryLocalInterface;
        }
        return new C0HBC(iBinder);
    }

    public static boolean setDefaultImpl(C0HBA c0hba) {
        if (C0HBC.b == null) {
            if (c0hba != null) {
                C0HBC.b = c0hba;
                return true;
            }
            return false;
        }
        throw new IllegalStateException("setDefaultImpl() called twice");
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString("com.ss.android.push_common_lib.ICrossProcessAIDL");
            return true;
        }
        parcel.enforceInterface("com.ss.android.push_common_lib.ICrossProcessAIDL");
        String strInvoke = invoke(parcel.readString(), parcel.readString(), parcel.readArrayList(getClass().getClassLoader()));
        parcel2.writeNoException();
        parcel2.writeString(strInvoke);
        return true;
    }
}
