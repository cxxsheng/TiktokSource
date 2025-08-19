package X;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: X.0wV1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractBinderC1787200wV1 extends Binder implements InterfaceC1787170wUy {
    public static final /* synthetic */ int a = 0;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    public AbstractBinderC1787200wV1() {
        attachInterface(this, "com.ss.android.ugc.cut_downloader.IDownloadService");
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        InterfaceC1787130wUu interfaceC1787130wUu;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 1598968902) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    parcel2.writeString("com.ss.android.ugc.cut_downloader.IDownloadService");
                    return true;
                }
                parcel.enforceInterface("com.ss.android.ugc.cut_downloader.IDownloadService");
                ((BinderC1787230wV4) this).LLJJ(parcel.readString());
                return true;
            }
            parcel.enforceInterface("com.ss.android.ugc.cut_downloader.IDownloadService");
            ((BinderC1787230wV4) this).LJLJJL(parcel.readString());
            return true;
        }
        parcel.enforceInterface("com.ss.android.ugc.cut_downloader.IDownloadService");
        final IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            interfaceC1787130wUu = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.ss.android.ugc.cut_downloader.IDownloadCallback");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC1787130wUu)) {
                interfaceC1787130wUu = (InterfaceC1787130wUu) iInterfaceQueryLocalInterface;
            } else {
                interfaceC1787130wUu = new InterfaceC1787130wUu(strongBinder) { // from class: X.0wV2
                    public final IBinder a;

                    @Override // android.os.IInterface
                    public final IBinder asBinder() {
                        return this.a;
                    }

                    {
                        this.a = strongBinder;
                    }

                    @Override // X.InterfaceC1787130wUu
                    public final void onCancel(String str) {
                        Parcel parcelObtain = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.ss.android.ugc.cut_downloader.IDownloadCallback");
                            parcelObtain.writeString(str);
                            this.a.transact(3, parcelObtain, null, 1);
                        } finally {
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC1787130wUu
                    public final void onSuccess(String str, String str2) {
                        Parcel parcelObtain = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.ss.android.ugc.cut_downloader.IDownloadCallback");
                            parcelObtain.writeString(str);
                            parcelObtain.writeString(str2);
                            this.a.transact(1, parcelObtain, null, 1);
                        } finally {
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC1787130wUu
                    public final void onError(String str, int i3) {
                        Parcel parcelObtain = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.ss.android.ugc.cut_downloader.IDownloadCallback");
                            parcelObtain.writeString(str);
                            parcelObtain.writeInt(i3);
                            this.a.transact(2, parcelObtain, null, 1);
                        } finally {
                            parcelObtain.recycle();
                        }
                    }
                };
            }
        }
        ((BinderC1787230wV4) this).LJJIJIL(interfaceC1787130wUu);
        return true;
    }
}
