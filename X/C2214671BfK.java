package X;

import android.os.Parcel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BfK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214671BfK {
    public static void LIZ(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        while (true) {
            int i = parcel.readInt();
            if (i == 1) {
                parcel.readInt();
            } else if (i == 2) {
                parcel.readString();
            } else if (i == 3) {
                parcel.readByteArray(new byte[parcel.readInt()]);
            } else if (i == 100) {
                return;
            }
        }
    }
}
