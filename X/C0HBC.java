package X;

import android.os.IBinder;
import android.os.Parcel;
import java.util.List;

/* renamed from: X.0HBC, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HBC implements C0HBA {
    public static C0HBA b;
    public final IBinder a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }

    public C0HBC(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override // X.C0HBA
    public final String invoke(String str, String str2, List list) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.ss.android.push_common_lib.ICrossProcessAIDL");
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            parcelObtain.writeList(list);
            if (!this.a.transact(1, parcelObtain, parcelObtain2, 0) && C0HBB.getDefaultImpl() != null) {
                return C0HBB.getDefaultImpl().invoke(str, str2, list);
            }
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
