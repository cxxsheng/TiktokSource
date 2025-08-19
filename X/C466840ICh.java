package X;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: X.0ICh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C466840ICh implements InterfaceC466880ICl<C0IDM, String> {
    public final /* synthetic */ C466810ICe LIZ;

    public C466840ICh(C466810ICe c466810ICe) {
        this.LIZ = c466810ICe;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0IDM, android.os.IInterface] */
    @Override // X.InterfaceC466880ICl
    public final C0IDM LIZ(final IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        ?? QueryLocalInterface = iBinder.queryLocalInterface("com.hihonor.cloudservice.oaid.IOAIDService");
        if (QueryLocalInterface != 0 && (QueryLocalInterface instanceof C0IDM)) {
            return QueryLocalInterface;
        }
        return new C0IDM(iBinder) { // from class: X.0ICj
            public final IBinder a;

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.a;
            }

            {
                this.a = iBinder;
            }

            @Override // X.C0IDM
            public final void LJLJJLL(C0IDK c0idk) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.cloudservice.oaid.IOAIDService");
                    if (c0idk == null) {
                        c0idk = null;
                    }
                    parcelObtain.writeStrongBinder(c0idk);
                    this.a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // X.C0IDM
            public final void LLJILLL(C0IDL c0idl) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.hihonor.cloudservice.oaid.IOAIDService");
                    if (c0idl == null) {
                        c0idl = null;
                    }
                    parcelObtain.writeStrongBinder(c0idl);
                    this.a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        };
    }

    @Override // X.InterfaceC466880ICl
    public final String LIZIZ(C0IDM c0idm) {
        C0IDM c0idm2 = c0idm;
        if (c0idm2 == null) {
            C0I9Q.LIZIZ("honor# service is null");
            return null;
        }
        c0idm2.LLJILLL(this.LIZ.LIZJ);
        c0idm2.LJLJJLL(this.LIZ.LIZLLL);
        return "";
    }
}
