package X;

import android.os.IInterface;
import android.os.Parcel;

/* renamed from: X.19vY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21737719vY {
    public static final /* synthetic */ int LIZ = 0;

    static {
        C21737719vY.class.getClassLoader();
    }

    public static void LIZ(Parcel parcel, IInterface iInterface) {
        if (iInterface == null) {
            parcel.writeStrongBinder(null);
        } else {
            parcel.writeStrongBinder(iInterface.asBinder());
        }
    }
}
