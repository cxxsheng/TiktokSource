package X;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: X.1Dhj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2267121Dhj implements InterfaceC941110aUM {
    public final IBinder a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }

    public C2267121Dhj(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override // X.InterfaceC941110aUM
    public final int LLFFF(InterfaceC941110aUM interfaceC941110aUM) {
        IBinder iBinderAsBinder;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.ss.android.ugc.aweme.live.multiprocess.ILiveConnectBinder");
            if (interfaceC941110aUM == null) {
                iBinderAsBinder = null;
            } else {
                iBinderAsBinder = interfaceC941110aUM.asBinder();
            }
            parcelObtain.writeStrongBinder(iBinderAsBinder);
            this.a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
