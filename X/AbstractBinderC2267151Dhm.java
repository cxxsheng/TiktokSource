package X;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: X.1Dhm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractBinderC2267151Dhm extends Binder implements InterfaceC2267141Dhl {
    public static final /* synthetic */ int a = 0;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    public AbstractBinderC2267151Dhm() {
        attachInterface(this, "com.benchmark.IBXManager");
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        InterfaceC2267171Dho interfaceC2267171Dho;
        if (i != 1) {
            if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.benchmark.IBXManager");
                return true;
            }
            parcel.enforceInterface("com.benchmark.IBXManager");
            ((BinderC2267941Dj3) this).LJJLIIIJJI();
            parcel2.writeNoException();
            return true;
        }
        parcel.enforceInterface("com.benchmark.IBXManager");
        int i3 = parcel.readInt();
        String string = parcel.readString();
        String string2 = parcel.readString();
        final IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            interfaceC2267171Dho = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.benchmark.IByteBenchCallback");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC2267171Dho)) {
                interfaceC2267171Dho = (InterfaceC2267171Dho) iInterfaceQueryLocalInterface;
            } else {
                interfaceC2267171Dho = new InterfaceC2267171Dho(strongBinder) { // from class: X.1Dhn
                    public final IBinder a;

                    @Override // android.os.IInterface
                    public final IBinder asBinder() {
                        return this.a;
                    }

                    {
                        this.a = strongBinder;
                    }

                    @Override // X.InterfaceC2267171Dho
                    public void onEvent(String str, String str2) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.benchmark.IByteBenchCallback");
                            parcelObtain.writeString(str);
                            parcelObtain.writeString(str2);
                            this.a.transact(2, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC2267171Dho
                    public final void onInfo(int i4, String str) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.benchmark.IByteBenchCallback");
                            parcelObtain.writeInt(i4);
                            parcelObtain.writeString(str);
                            this.a.transact(3, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC2267171Dho
                    public final void onError(int i4, int i5, String str) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.benchmark.IByteBenchCallback");
                            parcelObtain.writeInt(i4);
                            parcelObtain.writeInt(i5);
                            parcelObtain.writeString(str);
                            this.a.transact(4, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }
                };
            }
        }
        ((BinderC2267941Dj3) this).LJJJJ(i3, string, string2, interfaceC2267171Dho);
        parcel2.writeNoException();
        return true;
    }
}
