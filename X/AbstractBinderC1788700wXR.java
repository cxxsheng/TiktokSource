package X;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: X.0wXR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractBinderC1788700wXR extends Binder implements InterfaceC1788660wXN {
    public static final /* synthetic */ int a = 0;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    public AbstractBinderC1788700wXR() {
        attachInterface(this, "androidx.room.IMultiInstanceInvalidationService");
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        InterfaceC1788730wXU interfaceC1788730wXU = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 1598968902) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    parcel2.writeString("androidx.room.IMultiInstanceInvalidationService");
                    return true;
                }
                parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
                ((BinderC1788710wXS) this).LLI(parcel.readInt(), parcel.createStringArray());
                return true;
            }
            parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
            final IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
                if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC1788730wXU)) {
                    interfaceC1788730wXU = (InterfaceC1788730wXU) iInterfaceQueryLocalInterface;
                } else {
                    interfaceC1788730wXU = new InterfaceC1788730wXU(strongBinder) { // from class: X.0wXT
                        public final IBinder a;

                        @Override // android.os.IInterface
                        public final IBinder asBinder() {
                            return this.a;
                        }

                        {
                            this.a = strongBinder;
                        }

                        @Override // X.InterfaceC1788730wXU
                        public final void LJJIJLIJ(String[] strArr) {
                            Parcel parcelObtain = Parcel.obtain();
                            try {
                                parcelObtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationCallback");
                                parcelObtain.writeStringArray(strArr);
                                this.a.transact(1, parcelObtain, null, 1);
                            } finally {
                                parcelObtain.recycle();
                            }
                        }
                    };
                }
            }
            ((BinderC1788710wXS) this).LJJIJIIJIL(interfaceC1788730wXU, parcel.readInt());
            parcel2.writeNoException();
            return true;
        }
        parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
        final IBinder strongBinder2 = parcel.readStrongBinder();
        if (strongBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
            if (iInterfaceQueryLocalInterface2 != null && (iInterfaceQueryLocalInterface2 instanceof InterfaceC1788730wXU)) {
                interfaceC1788730wXU = (InterfaceC1788730wXU) iInterfaceQueryLocalInterface2;
            } else {
                interfaceC1788730wXU = new InterfaceC1788730wXU(strongBinder2) { // from class: X.0wXT
                    public final IBinder a;

                    @Override // android.os.IInterface
                    public final IBinder asBinder() {
                        return this.a;
                    }

                    {
                        this.a = strongBinder2;
                    }

                    @Override // X.InterfaceC1788730wXU
                    public final void LJJIJLIJ(String[] strArr) {
                        Parcel parcelObtain = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationCallback");
                            parcelObtain.writeStringArray(strArr);
                            this.a.transact(1, parcelObtain, null, 1);
                        } finally {
                            parcelObtain.recycle();
                        }
                    }
                };
            }
        }
        int iLJJIJ = ((BinderC1788710wXS) this).LJJIJ(interfaceC1788730wXU, parcel.readString());
        parcel2.writeNoException();
        parcel2.writeInt(iLJJIJ);
        return true;
    }
}
