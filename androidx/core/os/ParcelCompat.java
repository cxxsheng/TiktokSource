package androidx.core.os;

import android.os.Parcel;

/* loaded from: classes.dex */
public final class ParcelCompat {
    public static void writeBoolean(Parcel parcel, boolean z) {
        parcel.writeInt(z ? 1 : 0);
    }
}
