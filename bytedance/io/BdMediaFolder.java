package bytedance.io;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import bytedance.io.BdMediaFolder;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class BdMediaFolder implements Parcelable {
    public static final Parcelable.Creator<BdMediaFolder> CREATOR = new Parcelable.Creator<BdMediaFolder>() { // from class: X.0FfR
        @Override // android.os.Parcelable.Creator
        public final BdMediaFolder[] newArray(int i) {
            return new BdMediaFolder[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BdMediaFolder createFromParcel(Parcel parcel) {
            return new BdMediaFolder(parcel);
        }
    };
    public final long a;
    public final String b;
    public final Uri c;
    public final String d;
    public final long e;
    public final int f;
    public final boolean g;
    public final ArrayList<BdMediaItem> h;
    public final ArrayList<BdMediaItem> i;
    public final ArrayList<BdMediaItem> j;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public BdMediaFolder() {
        this.a = -1L;
        this.h = new ArrayList<>();
        this.i = new ArrayList<>();
        this.j = new ArrayList<>();
    }

    public BdMediaFolder(Parcel parcel) {
        boolean z;
        this.a = -1L;
        this.h = new ArrayList<>();
        this.i = new ArrayList<>();
        this.j = new ArrayList<>();
        this.a = parcel.readLong();
        this.b = parcel.readString();
        this.c = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.d = parcel.readString();
        this.e = parcel.readLong();
        this.f = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.g = z;
        Parcelable.Creator<BdMediaItem> creator = BdMediaItem.CREATOR;
        this.h = parcel.createTypedArrayList(creator);
        this.i = parcel.createTypedArrayList(creator);
        this.j = parcel.createTypedArrayList(creator);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.a);
        parcel.writeString(this.b);
        parcel.writeParcelable(this.c, i);
        parcel.writeString(this.d);
        parcel.writeLong(this.e);
        parcel.writeInt(this.f);
        parcel.writeByte(this.g ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.h);
        parcel.writeTypedList(this.i);
        parcel.writeTypedList(this.j);
    }
}
