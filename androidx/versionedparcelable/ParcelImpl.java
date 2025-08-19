package androidx.versionedparcelable;

import X.C1783490wP2;
import X.InterfaceC1789180wYD;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;

/* loaded from: classes30.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new Parcelable.Creator<ParcelImpl>() { // from class: X.0wYC
        @Override // android.os.Parcelable.Creator
        public final ParcelImpl[] newArray(int i) {
            return new ParcelImpl[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ParcelImpl createFromParcel(Parcel parcel) {
            return new ParcelImpl(parcel);
        }
    };
    public final InterfaceC1789180wYD a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public ParcelImpl(Parcel parcel) {
        this.a = new C1783490wP2(parcel).LJIIL();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) throws Throwable {
        new C1783490wP2(parcel).LJIJJLI(this.a);
    }
}
