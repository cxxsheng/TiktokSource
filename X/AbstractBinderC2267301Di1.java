package X;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.lang.ref.WeakReference;

/* renamed from: X.1Di1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractBinderC2267301Di1 extends Binder implements IInterface {
    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    public AbstractBinderC2267301Di1() {
        attachInterface(this, "com.oplus.cosa.gamemanagersdk.IOplusHyperBoostNotifier");
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString("com.oplus.cosa.gamemanagersdk.IOplusHyperBoostNotifier");
            return true;
        }
        parcel.enforceInterface("com.oplus.cosa.gamemanagersdk.IOplusHyperBoostNotifier");
        String string = parcel.readString();
        BinderC2267311Di2 binderC2267311Di2 = (BinderC2267311Di2) this;
        WeakReference<InterfaceC2267321Di3> weakReference = binderC2267311Di2.a.LIZLLL;
        if (weakReference != null && weakReference.get() != null) {
            binderC2267311Di2.a.LIZLLL.get().LIZ(string);
        }
        parcel2.writeNoException();
        return true;
    }
}
