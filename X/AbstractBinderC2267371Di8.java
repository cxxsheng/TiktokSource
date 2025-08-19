package X;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: X.1Di8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractBinderC2267371Di8 extends Binder implements InterfaceC2267401DiB {
    public static final /* synthetic */ int a = 0;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    public AbstractBinderC2267371Di8() {
        attachInterface(this, InterfaceC2267401DiB.LIZIZ);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        Object objCreateFromParcel;
        String str = InterfaceC2267401DiB.LIZIZ;
        if (i >= 1) {
            if (i <= 16777215) {
                parcel.enforceInterface(str);
            } else if (i == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i == 1) {
                int i3 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                if (parcel.readInt() != 0) {
                    objCreateFromParcel = creator.createFromParcel(parcel);
                } else {
                    objCreateFromParcel = null;
                }
                ((BinderC2267381Di9) this).LJJIZ(i3, (Bundle) objCreateFromParcel);
                return true;
            }
        }
        return super.onTransact(i, parcel, parcel2, i2);
    }
}
