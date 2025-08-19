package X;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;

/* renamed from: X.0Hv9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractBinderC460640Hv9 extends Binder implements InterfaceC460630Hv8 {
    public static final /* synthetic */ int a = 0;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    public AbstractBinderC460640Hv9() {
        attachInterface(this, "com.ss.android.ugc.aweme.live.multiprocess.ILiveMultiProcessService");
    }

    public static InterfaceC460630Hv8 LLJJ(final IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.ugc.aweme.live.multiprocess.ILiveMultiProcessService");
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC460630Hv8)) {
            return (InterfaceC460630Hv8) iInterfaceQueryLocalInterface;
        }
        return new InterfaceC460630Hv8(iBinder) { // from class: X.0HvB
            public final IBinder a;

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.a;
            }

            @Override // X.InterfaceC460630Hv8
            public final void LJJJ() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.ugc.aweme.live.multiprocess.ILiveMultiProcessService");
                    this.a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            {
                this.a = iBinder;
            }

            @Override // X.InterfaceC460630Hv8
            public final ParcelFileDescriptor LJJIFFI(int i) {
                ParcelFileDescriptor parcelFileDescriptor;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.ugc.aweme.live.multiprocess.ILiveMultiProcessService");
                    parcelObtain.writeInt(i);
                    this.a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        parcelFileDescriptor = (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        parcelFileDescriptor = null;
                    }
                    return parcelFileDescriptor;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        };
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.ss.android.ugc.aweme.live.multiprocess.ILiveMultiProcessService");
                return true;
            }
            parcel.enforceInterface("com.ss.android.ugc.aweme.live.multiprocess.ILiveMultiProcessService");
            ParcelFileDescriptor parcelFileDescriptorLJJIFFI = LJJIFFI(parcel.readInt());
            parcel2.writeNoException();
            if (parcelFileDescriptorLJJIFFI != null) {
                parcel2.writeInt(1);
                parcelFileDescriptorLJJIFFI.writeToParcel(parcel2, 1);
                return true;
            }
            parcel2.writeInt(0);
            return true;
        }
        parcel.enforceInterface("com.ss.android.ugc.aweme.live.multiprocess.ILiveMultiProcessService");
        LJJJ();
        parcel2.writeNoException();
        return true;
    }
}
