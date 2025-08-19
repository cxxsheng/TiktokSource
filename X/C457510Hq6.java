package X;

import android.content.Intent;
import android.os.Build;
import android.os.Parcel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hq6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457510Hq6 {
    public static final /* synthetic */ int LIZ = 0;

    public static Intent LIZ(String str, Parcel parcel) {
        parcel.setDataPosition(0);
        parcel.enforceInterface(str);
        parcel.readStrongBinder();
        parcel.readString();
        if (Intrinsics.areEqual(str, "android.app.IActivityTaskManager") && Build.VERSION.SDK_INT >= 30) {
            parcel.readString();
        }
        if (Build.VERSION.SDK_INT >= 26 && parcel.readInt() == 0) {
            return null;
        }
        return (Intent) Intent.CREATOR.createFromParcel(parcel);
    }
}
