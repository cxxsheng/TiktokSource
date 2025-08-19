package X;

import android.os.Parcel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0voL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1760740voL {
    public static final boolean LIZ(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "<this>");
        if (parcel.readInt() != 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZIZ(Parcel parcel, Boolean bool) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(parcel, "<this>");
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            iBooleanValue = bool.booleanValue();
        }
        parcel.writeInt(iBooleanValue);
    }
}
