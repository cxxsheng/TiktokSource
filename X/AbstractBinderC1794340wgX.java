package X;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: X.0wgX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractBinderC1794340wgX extends Binder implements InterfaceC1794370wga {
    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    public AbstractBinderC1794340wgX() {
        attachInterface(this, "com.minigame.merge.miniapphost.feedback.IFeedbackRecordCallback");
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.minigame.merge.miniapphost.feedback.IFeedbackRecordCallback");
                return true;
            }
            parcel.enforceInterface("com.minigame.merge.miniapphost.feedback.IFeedbackRecordCallback");
            onFail(parcel.readString());
            parcel2.writeNoException();
            return true;
        }
        parcel.enforceInterface("com.minigame.merge.miniapphost.feedback.IFeedbackRecordCallback");
        onSuccess(parcel.readString());
        parcel2.writeNoException();
        return true;
    }
}
