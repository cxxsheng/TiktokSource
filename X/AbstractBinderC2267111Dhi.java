package X;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: X.1Dhi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractBinderC2267111Dhi extends Binder implements InterfaceC941110aUM {
    public static final /* synthetic */ int a = 0;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    public AbstractBinderC2267111Dhi() {
        attachInterface(this, "com.ss.android.ugc.aweme.live.multiprocess.ILiveConnectBinder");
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        InterfaceC941110aUM c2267121Dhj;
        if (i != 1) {
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString("com.ss.android.ugc.aweme.live.multiprocess.ILiveConnectBinder");
            return true;
        }
        parcel.enforceInterface("com.ss.android.ugc.aweme.live.multiprocess.ILiveConnectBinder");
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            c2267121Dhj = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.ss.android.ugc.aweme.live.multiprocess.ILiveConnectBinder");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC941110aUM)) {
                c2267121Dhj = (InterfaceC941110aUM) iInterfaceQueryLocalInterface;
            } else {
                c2267121Dhj = new C2267121Dhj(strongBinder);
            }
        }
        int iLLFFF = LLFFF(c2267121Dhj);
        parcel2.writeNoException();
        parcel2.writeInt(iLLFFF);
        return true;
    }
}
