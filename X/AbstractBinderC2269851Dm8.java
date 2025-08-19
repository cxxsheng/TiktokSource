package X;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import com.bytedance.bdp.bdpbase.ipc.CallbackRequest;
import com.bytedance.bdp.bdpbase.ipc.Response;
import com.bytedance.bdp.bdpbase.util.ClassLoaderUtil;

/* renamed from: X.1Dm8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractBinderC2269851Dm8 extends Binder implements InterfaceC2269841Dm7 {
    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    public AbstractBinderC2269851Dm8() {
        attachInterface(this, "com.bytedance.bdp.bdpbase.ipc.ICallback");
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        CallbackRequest callbackRequestCreateFromParcel;
        if (i != 1) {
            if (i != 1598968902) {
                if (i != 4) {
                    if (i != 5) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    parcel.enforceInterface("com.bytedance.bdp.bdpbase.ipc.ICallback");
                    ((BinderC2269871DmA) this).a.LIZIZ.LIZIZ();
                    parcel2.writeNoException();
                    return true;
                }
                parcel.enforceInterface("com.bytedance.bdp.bdpbase.ipc.ICallback");
                ((BinderC2269871DmA) this).LJJLL(parcel.readArrayList(ClassLoaderUtil.getApplicationClassLoader()));
                parcel2.writeNoException();
                return true;
            }
            parcel2.writeString("com.bytedance.bdp.bdpbase.ipc.ICallback");
            return true;
        }
        parcel.enforceInterface("com.bytedance.bdp.bdpbase.ipc.ICallback");
        if (parcel.readInt() != 0) {
            long j = parcel.readLong();
            callbackRequestCreateFromParcel = CallbackRequest.CREATOR.createFromParcel(parcel);
            parcel2.writeLong(System.nanoTime() - j);
        } else {
            callbackRequestCreateFromParcel = null;
        }
        Response responseLJJI = ((BinderC2269871DmA) this).LJJI(callbackRequestCreateFromParcel);
        parcel2.writeNoException();
        parcel2.writeInt(1);
        parcel2.writeLong(System.nanoTime());
        responseLJJI.writeToParcel(parcel2, 1);
        return true;
    }
}
