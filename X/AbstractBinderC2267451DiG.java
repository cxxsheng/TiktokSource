package X;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: X.1DiG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractBinderC2267451DiG extends Binder implements IInterface {
    public AbstractBinderC2267451DiG() {
        attachInterface(this, "com.xiaomi.mirror.ISynergyCallback");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        C0IU5 c0iu5;
        if (i != 1) {
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString("com.xiaomi.mirror.ISynergyCallback");
            return true;
        }
        parcel.enforceInterface("com.xiaomi.mirror.ISynergyCallback");
        int i3 = parcel.readInt();
        BinderC2267441DiF binderC2267441DiF = (BinderC2267441DiF) this;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2 && (c0iu5 = binderC2267441DiF.a.LIZIZ) != null) {
                    ((C2267511DiM) c0iu5).LIZ(new Bundle());
                }
            } else if (binderC2267441DiF.a.LIZIZ != null) {
                C2215191BgA.LIZIZ("RH", "onRelayEnable", null);
                return true;
            }
        } else if (binderC2267441DiF.a.LIZIZ != null) {
            C2215191BgA.LIZIZ("RH", "onRelayDisable", null);
            return true;
        }
        return true;
    }
}
