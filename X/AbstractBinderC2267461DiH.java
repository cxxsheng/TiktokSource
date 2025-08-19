package X;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: X.1DiH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractBinderC2267461DiH extends Binder implements IInterface {
    public AbstractBinderC2267461DiH() {
        attachInterface(this, "com.xiaomi.mirror.IRelayCallback");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        Bundle bundle = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 1598968902) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    parcel2.writeString("com.xiaomi.mirror.IRelayCallback");
                    return true;
                }
                parcel.enforceInterface("com.xiaomi.mirror.IRelayCallback");
                if (((BinderC2267471DiI) this).a.LIZIZ != null) {
                    C2215191BgA.LIZIZ("RH", "onRelayDisable", null);
                }
                return true;
            }
            parcel.enforceInterface("com.xiaomi.mirror.IRelayCallback");
            if (parcel.readInt() != 0) {
                bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
            }
            C0IU5 c0iu5 = ((BinderC2267471DiI) this).a.LIZIZ;
            if (c0iu5 != null) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                ((C2267511DiM) c0iu5).LIZ(bundle);
            }
            return true;
        }
        parcel.enforceInterface("com.xiaomi.mirror.IRelayCallback");
        if (((BinderC2267471DiI) this).a.LIZIZ != null) {
            C2215191BgA.LIZIZ("RH", "onRelayEnable", null);
        }
        return true;
    }
}
