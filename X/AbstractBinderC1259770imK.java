package X;

import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import com.ss.android.ugc.aweme.familiar.IPageCallback;

/* renamed from: X.0imK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractBinderC1259770imK extends Binder implements IPageCallback {
    public static final /* synthetic */ int a = 0;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    public AbstractBinderC1259770imK() {
        attachInterface(this, "com.ss.android.ugc.aweme.familiar.interfaces.IPageCallback");
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        Intent intent;
        if (i != 1) {
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString("com.ss.android.ugc.aweme.familiar.interfaces.IPageCallback");
            return true;
        }
        parcel.enforceInterface("com.ss.android.ugc.aweme.familiar.interfaces.IPageCallback");
        if (parcel.readInt() != 0) {
            intent = (Intent) Intent.CREATOR.createFromParcel(parcel);
        } else {
            intent = null;
        }
        ((BinderC1259780imL) this).LJJLIIIJJIZ(intent);
        parcel2.writeNoException();
        return true;
    }
}
