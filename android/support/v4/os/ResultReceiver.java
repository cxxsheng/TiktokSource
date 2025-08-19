package android.support.v4.os;

import X.BinderC2267381Di9;
import X.InterfaceC2267401DiB;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.v4.os.ResultReceiver;

/* loaded from: classes46.dex */
public class ResultReceiver implements Parcelable {
    public static final Parcelable.Creator<ResultReceiver> CREATOR = new Parcelable.Creator<ResultReceiver>() { // from class: X.1DiA
        @Override // android.os.Parcelable.Creator
        public final ResultReceiver[] newArray(int i) {
            return new ResultReceiver[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ResultReceiver createFromParcel(Parcel parcel) {
            return new ResultReceiver(parcel);
        }
    };
    public InterfaceC2267401DiB a;

    public void LIZ(int i, Bundle bundle) {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public ResultReceiver(Parcel parcel) {
        InterfaceC2267401DiB interfaceC2267401DiB;
        final IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            interfaceC2267401DiB = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(InterfaceC2267401DiB.LIZIZ);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC2267401DiB)) {
                interfaceC2267401DiB = (InterfaceC2267401DiB) iInterfaceQueryLocalInterface;
            } else {
                interfaceC2267401DiB = new InterfaceC2267401DiB(strongBinder) { // from class: X.1Di7
                    public final IBinder a;

                    @Override // android.os.IInterface
                    public final IBinder asBinder() {
                        return this.a;
                    }

                    {
                        this.a = strongBinder;
                    }

                    @Override // X.InterfaceC2267401DiB
                    public final void LJJIZ(int i, Bundle bundle) {
                        Parcel parcelObtain = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken(InterfaceC2267401DiB.LIZIZ);
                            parcelObtain.writeInt(i);
                            if (bundle == null) {
                                parcelObtain.writeInt(0);
                            } else {
                                parcelObtain.writeInt(1);
                                bundle.writeToParcel(parcelObtain, 0);
                            }
                            this.a.transact(1, parcelObtain, null, 1);
                        } finally {
                            parcelObtain.recycle();
                        }
                    }
                };
            }
        }
        this.a = interfaceC2267401DiB;
    }

    public final void LIZIZ(int i, Bundle bundle) {
        InterfaceC2267401DiB interfaceC2267401DiB = this.a;
        if (interfaceC2267401DiB != null) {
            try {
                interfaceC2267401DiB.LJJIZ(i, bundle);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            if (this.a == null) {
                this.a = new BinderC2267381Di9(this);
            }
            parcel.writeStrongBinder(this.a.asBinder());
        }
    }
}
