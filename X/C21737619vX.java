package X;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.List;

/* renamed from: X.19vX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21737619vX extends C21737519vW implements InterfaceC21737819vZ {
    public C21737619vX(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.install.protocol.IInstallService");
    }

    @Override // X.InterfaceC21737819vZ
    public final void LJJLI(String str, Bundle bundle, BinderC21738319ve binderC21738319ve) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.b);
        parcelObtain.writeString(str);
        parcelObtain.writeInt(1);
        bundle.writeToParcel(parcelObtain, 0);
        C21737719vY.LIZ(parcelObtain, binderC21738319ve);
        try {
            this.a.transact(2, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // X.InterfaceC21737819vZ
    public final void LLIILZL(String str, List list, Bundle bundle, BinderC21739119vm binderC21739119vm) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.b);
        parcelObtain.writeString(str);
        parcelObtain.writeTypedList(list);
        parcelObtain.writeInt(1);
        bundle.writeToParcel(parcelObtain, 0);
        C21737719vY.LIZ(parcelObtain, binderC21739119vm);
        try {
            this.a.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
