package X;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.lang.ref.WeakReference;

/* renamed from: X.1Di0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractBinderC2267291Di0 extends Binder implements IInterface {
    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    public AbstractBinderC2267291Di0() {
        attachInterface(this, "com.coloros.gamespace.gamesdk.IHyperBoostNotifier");
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString("com.coloros.gamespace.gamesdk.IHyperBoostNotifier");
            return true;
        }
        parcel.enforceInterface("com.coloros.gamespace.gamesdk.IHyperBoostNotifier");
        String string = parcel.readString();
        BinderC2267281Dhz binderC2267281Dhz = (BinderC2267281Dhz) this;
        WeakReference<InterfaceC2267321Di3> weakReference = binderC2267281Dhz.a.LIZLLL;
        if (weakReference != null && weakReference.get() != null) {
            binderC2267281Dhz.a.LIZLLL.get().LIZ(string);
        }
        parcel2.writeNoException();
        return true;
    }
}
