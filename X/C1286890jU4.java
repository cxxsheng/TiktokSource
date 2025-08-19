package X;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: X.0jU4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1286890jU4 implements InterfaceC1286950jUA {
    public final IBinder a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }

    public C1286890jU4(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override // X.InterfaceC1286950jUA
    public final void LJI(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.bytedance.apm6.traffic.ITrafficTransportInterface");
            parcelObtain.writeString(str);
            this.a.transact(4, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // X.InterfaceC1286950jUA
    public final void LJII(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.bytedance.apm6.traffic.ITrafficTransportInterface");
            parcelObtain.writeString(str);
            this.a.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // X.InterfaceC1286950jUA
    public final void LJLIL(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.bytedance.apm6.traffic.ITrafficTransportInterface");
            parcelObtain.writeString(str);
            this.a.transact(6, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // X.InterfaceC1286950jUA
    public final void LJIILL(String str, boolean z) {
        int i;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.bytedance.apm6.traffic.ITrafficTransportInterface");
            parcelObtain.writeString(str);
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            parcelObtain.writeInt(i);
            this.a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // X.InterfaceC1286950jUA
    public final void LJJIIZ(String str, String str2) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.bytedance.apm6.traffic.ITrafficTransportInterface");
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            this.a.transact(7, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // X.InterfaceC1286950jUA
    public final void LIZJ(long j, String str, String str2) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.bytedance.apm6.traffic.ITrafficTransportInterface");
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            parcelObtain.writeLong(j);
            this.a.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // X.InterfaceC1286950jUA
    public final void LLILL(long j, String str, String str2, String str3, String str4, String str5) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.bytedance.apm6.traffic.ITrafficTransportInterface");
            parcelObtain.writeLong(j);
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            parcelObtain.writeString(str3);
            parcelObtain.writeString(str4);
            parcelObtain.writeString(str5);
            this.a.transact(5, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
