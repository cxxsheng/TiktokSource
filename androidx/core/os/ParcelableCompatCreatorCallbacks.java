package androidx.core.os;

import android.os.Parcel;

/* loaded from: classes46.dex */
public interface ParcelableCompatCreatorCallbacks<T> {
    T createFromParcel(Parcel parcel, ClassLoader classLoader);

    T[] newArray(int i);
}
