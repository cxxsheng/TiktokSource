package androidx.core.os;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.os.ParcelableCompatCreatorCallbacks;

/* loaded from: classes40.dex */
public final class ParcelableCompat {
    public static <T> Parcelable.Creator<T> newCreator(final ParcelableCompatCreatorCallbacks<T> parcelableCompatCreatorCallbacks) {
        return new Parcelable.ClassLoaderCreator<T>(parcelableCompatCreatorCallbacks) { // from class: X.1EKc
            public final ParcelableCompatCreatorCallbacks<T> LIZ;

            {
                this.LIZ = parcelableCompatCreatorCallbacks;
            }

            @Override // android.os.Parcelable.Creator
            public final T createFromParcel(Parcel parcel) {
                return this.LIZ.createFromParcel(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final T[] newArray(int i) {
                return this.LIZ.newArray(i);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final T createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return this.LIZ.createFromParcel(parcel, classLoader);
            }
        };
    }
}
