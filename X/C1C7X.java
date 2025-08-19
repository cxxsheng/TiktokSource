package X;

import android.net.Uri;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import com.xiaomi.dist.handoff.sdk.HandoffSession;
import com.xiaomi.dist.handoff.sdk.callback.DeepLinkCallback;
import java.util.function.Supplier;

/* renamed from: X.1C7X, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1C7X extends Binder implements IInterface {
    public C1C7X() {
        attachInterface(this, "com.xiaomi.dist.handoff.ISessionHostCallback");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        ?? r2;
        byte[] bArrOnSaveState;
        DeepLinkCallback deepLinkCallback;
        DeepLinkCallback deepLinkCallback2;
        if (i != 1598968902) {
            Supplier<Uri> supplier = null;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                return super.onTransact(i, parcel, parcel2, i2);
                            }
                            parcel.enforceInterface("com.xiaomi.dist.handoff.ISessionHostCallback");
                            byte[] bArrCreateByteArray = parcel.createByteArray();
                            C2215191BgA.LIZJ("HH", "onRestoreSessionState", null);
                            HandoffSession handoffSession = ((C1C7Y) this).a.get();
                            if (handoffSession != null && (deepLinkCallback2 = handoffSession.d) != null) {
                                deepLinkCallback2.onRestoreState(bArrCreateByteArray);
                            }
                            parcel2.writeNoException();
                            return true;
                        }
                        parcel.enforceInterface("com.xiaomi.dist.handoff.ISessionHostCallback");
                        C2215191BgA.LIZJ("HH", "onSaveSessionState", null);
                        HandoffSession handoffSession2 = ((C1C7Y) this).a.get();
                        if (handoffSession2 != null && (deepLinkCallback = handoffSession2.d) != null) {
                            bArrOnSaveState = deepLinkCallback.onSaveState();
                        } else {
                            bArrOnSaveState = new byte[0];
                        }
                        parcel2.writeNoException();
                        parcel2.writeByteArray(bArrOnSaveState);
                        return true;
                    }
                    parcel.enforceInterface("com.xiaomi.dist.handoff.ISessionHostCallback");
                    HandoffSession handoffSession3 = ((C1C7Y) this).a.get();
                    if (handoffSession3 != null && handoffSession3.d != null) {
                        r2 = 1;
                    } else {
                        r2 = 0;
                    }
                    C2215191BgA.LIZJ("HH", "hasDeeplinkCallBack %s", Boolean.valueOf((boolean) r2));
                    parcel2.writeNoException();
                    parcel2.writeInt(r2);
                    return true;
                }
                parcel.enforceInterface("com.xiaomi.dist.handoff.ISessionHostCallback");
                HandoffSession handoffSession4 = ((C1C7Y) this).a.get();
                if (handoffSession4 != null) {
                    supplier = handoffSession4.c;
                }
                String strLIZIZ = C1C7Z.LIZIZ(supplier);
                if (TextUtils.isEmpty(strLIZIZ) || (!strLIZIZ.startsWith("http://") && !strLIZIZ.startsWith("https://"))) {
                    strLIZIZ = "";
                }
                C2215191BgA.LIZJ("HH", "getAppLink: %s", strLIZIZ);
                parcel2.writeNoException();
                parcel2.writeString(strLIZIZ);
                return true;
            }
            parcel.enforceInterface("com.xiaomi.dist.handoff.ISessionHostCallback");
            HandoffSession handoffSession5 = ((C1C7Y) this).a.get();
            if (handoffSession5 != null) {
                supplier = handoffSession5.b;
            }
            String strLIZIZ2 = C1C7Z.LIZIZ(supplier);
            C2215191BgA.LIZJ("HH", "getDeepLink: %s", strLIZIZ2);
            parcel2.writeNoException();
            parcel2.writeString(strLIZIZ2);
            return true;
        }
        parcel2.writeString("com.xiaomi.dist.handoff.ISessionHostCallback");
        return true;
    }
}
