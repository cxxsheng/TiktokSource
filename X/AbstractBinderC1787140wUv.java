package X;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: X.0wUv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractBinderC1787140wUv extends Binder implements InterfaceC1787130wUu {
    public static final /* synthetic */ int a = 0;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    public AbstractBinderC1787140wUv() {
        attachInterface(this, "com.ss.android.ugc.cut_downloader.IDownloadCallback");
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 1598968902) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    parcel2.writeString("com.ss.android.ugc.cut_downloader.IDownloadCallback");
                    return true;
                }
                parcel.enforceInterface("com.ss.android.ugc.cut_downloader.IDownloadCallback");
                ((BinderC1787120wUt) this).onCancel(parcel.readString());
                return true;
            }
            parcel.enforceInterface("com.ss.android.ugc.cut_downloader.IDownloadCallback");
            ((BinderC1787120wUt) this).onError(parcel.readString(), parcel.readInt());
            return true;
        }
        parcel.enforceInterface("com.ss.android.ugc.cut_downloader.IDownloadCallback");
        ((BinderC1787120wUt) this).onSuccess(parcel.readString(), parcel.readString());
        return true;
    }
}
