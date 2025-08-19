package X;

import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: X.19oI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public abstract class AbstractBinderC21692719oI extends Binder implements InterfaceC1345230l0A {
    public static final /* synthetic */ int a = 0;

    public static InterfaceC1345230l0A LLJJ(final IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.ugc.aweme.familiar.IActivityForResultInterface");
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC1345230l0A)) {
            return (InterfaceC1345230l0A) iInterfaceQueryLocalInterface;
        }
        return new InterfaceC1345230l0A(iBinder) { // from class: X.19oH
            public final IBinder a;

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.a;
            }

            @Override // X.InterfaceC1345230l0A
            public final void LLILII() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.ugc.aweme.familiar.IActivityForResultInterface");
                    this.a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // X.InterfaceC1345230l0A
            public final boolean isValid() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.ugc.aweme.familiar.IActivityForResultInterface");
                    boolean z = false;
                    this.a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            {
                this.a = iBinder;
            }

            @Override // X.InterfaceC1345230l0A
            public final boolean LLIIIL(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.ugc.aweme.familiar.IActivityForResultInterface");
                    parcelObtain.writeInt(i);
                    boolean z = false;
                    this.a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // X.InterfaceC1345230l0A
            public final void LJJLJ(int i, int i2, Intent intent) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.ugc.aweme.familiar.IActivityForResultInterface");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (intent == null) {
                        parcelObtain.writeInt(0);
                    } else {
                        parcelObtain.writeInt(1);
                        intent.writeToParcel(parcelObtain, 0);
                    }
                    this.a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        };
    }
}
