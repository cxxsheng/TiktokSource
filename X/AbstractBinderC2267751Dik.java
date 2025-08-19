package X;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Dik, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractBinderC2267751Dik extends Binder implements InterfaceC2267171Dho {
    public static final /* synthetic */ int a = 0;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // X.InterfaceC2267171Dho
    public abstract /* synthetic */ void onEvent(String str, String str2);

    public AbstractBinderC2267751Dik() {
        attachInterface(this, "com.benchmark.IByteBenchCallback");
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 1598968902) {
                            return super.onTransact(i, parcel, parcel2, i2);
                        }
                        parcel2.writeString("com.benchmark.IByteBenchCallback");
                        return true;
                    }
                    parcel.enforceInterface("com.benchmark.IByteBenchCallback");
                    ((BinderC2267781Din) this).onError(parcel.readInt(), parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                }
                parcel.enforceInterface("com.benchmark.IByteBenchCallback");
                ((BinderC2267781Din) this).onInfo(parcel.readInt(), parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            parcel.enforceInterface("com.benchmark.IByteBenchCallback");
            onEvent(parcel.readString(), parcel.readString());
            parcel2.writeNoException();
            return true;
        }
        parcel.enforceInterface("com.benchmark.IByteBenchCallback");
        String string = parcel.readString();
        C1784050wPw.LIZ("ByteBenchServiceManager");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onException: ");
        sb.append(string);
        StringBuilderCache.release(sb);
        C1784050wPw.LIZ("ByteBench SladarCenter");
        InterfaceC2267771Dim interfaceC2267771Dim = C2267761Dil.LIZ;
        if (interfaceC2267771Dim != null) {
            interfaceC2267771Dim.onException(new RuntimeException(string));
        } else {
            C1784050wPw.LJ("ByteBench SladarCenter");
        }
        parcel2.writeNoException();
        return true;
    }
}
