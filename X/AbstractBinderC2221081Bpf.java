package X;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.xiaomi.dist.handoff.sdk.callback.HandoffCallback;
import java.util.Arrays;
import java.util.IllegalFormatException;

/* renamed from: X.1Bpf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractBinderC2221081Bpf extends Binder implements IInterface {
    public AbstractBinderC2221081Bpf() {
        attachInterface(this, "com.xiaomi.dist.handoff.IHandoffCallback");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.xiaomi.dist.handoff.IHandoffCallback");
                return true;
            }
            parcel.enforceInterface("com.xiaomi.dist.handoff.IHandoffCallback");
            int i3 = parcel.readInt();
            String string = parcel.readString();
            BinderC2221091Bpg binderC2221091Bpg = (BinderC2221091Bpg) this;
            Object[] objArr = {Integer.valueOf(i3), string};
            try {
                String.format("onError, code=%s, msg=%s", objArr);
            } catch (IllegalFormatException unused) {
                Arrays.toString(objArr);
            }
            HandoffCallback handoffCallback = binderC2221091Bpg.a.get();
            if (handoffCallback != null) {
                handoffCallback.onError(i3, string);
            }
            parcel2.writeNoException();
            return true;
        }
        parcel.enforceInterface("com.xiaomi.dist.handoff.IHandoffCallback");
        C2215191BgA.LIZJ("HH", "onHandoffDone", null);
        HandoffCallback handoffCallback2 = ((BinderC2221091Bpg) this).a.get();
        if (handoffCallback2 != null) {
            handoffCallback2.onHandoffDone();
        }
        parcel2.writeNoException();
        return true;
    }
}
