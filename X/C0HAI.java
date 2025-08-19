package X;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: X.0HAI, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0HAI extends Binder implements C0HAH {
    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    public C0HAI() {
        attachInterface(this, C0HAH.R2);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        IInterface iInterfaceQueryLocalInterface;
        String str = C0HAH.R2;
        if (i >= 1) {
            if (i <= 16777215) {
                parcel.enforceInterface(str);
            } else if (i == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i == 1) {
                final IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    iInterfaceQueryLocalInterface = null;
                } else {
                    iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(C0HAJ.Q2);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof C0HAJ)) {
                        iInterfaceQueryLocalInterface = new C0HAJ(strongBinder) { // from class: X.0HAK
                            public final IBinder a;

                            @Override // android.os.IInterface
                            public final IBinder asBinder() {
                                return this.a;
                            }

                            {
                                this.a = strongBinder;
                            }
                        };
                    }
                }
                C0H9W c0h9w = (C0H9W) this;
                if (iInterfaceQueryLocalInterface != null) {
                    c0h9w.a.LIZ();
                }
                return true;
            }
        }
        return super.onTransact(i, parcel, parcel2, i2);
    }
}
