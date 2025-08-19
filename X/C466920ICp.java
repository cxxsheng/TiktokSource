package X;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: X.0ICp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C466920ICp implements InterfaceC467100IDh {
    public final IBinder a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }

    public C466920ICp(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override // X.InterfaceC467100IDh
    public final String LLIIII(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
            parcelObtain.writeString(str);
            this.a.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
