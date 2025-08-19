package bytedance.io;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import bytedance.io.BdMediaItem;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes5.dex */
public class BdMediaItem implements Parcelable {
    public static final Parcelable.Creator<BdMediaItem> CREATOR = new Parcelable.Creator<BdMediaItem>() { // from class: X.0Ffk
        @Override // android.os.Parcelable.Creator
        public final BdMediaItem[] newArray(int i) {
            return new BdMediaItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BdMediaItem createFromParcel(Parcel parcel) {
            return new BdMediaItem(parcel);
        }
    };
    public long a;
    public String b;
    public long c;
    public long d;
    public String e;
    public long f;
    public long g;
    public int h;
    public int i;
    public int j;
    public Uri k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public long f5104m;
    public int n;
    public String o;
    public String p;
    public String q;
    public String r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public final long f5105t;
    public final String u;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public BdMediaItem() {
    }

    public long getDateAdded() {
        return this.d;
    }

    public String getRelativePath() {
        return this.l;
    }

    public Uri getUri() {
        return this.k;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdMediaItem{id=");
        sb.append(this.a);
        sb.append(", name='");
        sb.append(this.b);
        sb.append('\'');
        sb.append(", modify=");
        sb.append(this.c);
        sb.append(", dateAdded=");
        sb.append(this.d);
        sb.append(", mimeType='");
        sb.append(this.e);
        sb.append('\'');
        sb.append(", duration=");
        sb.append(this.f);
        sb.append(", fileSize=");
        sb.append(this.g);
        sb.append(", width=");
        sb.append(this.h);
        sb.append(", height=");
        sb.append(this.i);
        sb.append(", musicType=");
        sb.append(this.j);
        sb.append(", uri=");
        sb.append(this.k);
        sb.append(", relativePath='");
        sb.append(this.l);
        sb.append('\'');
        sb.append(", dateToken=");
        sb.append(this.f5104m);
        sb.append(", orientation=");
        sb.append(this.n);
        sb.append(", resolution='");
        sb.append(this.o);
        sb.append('\'');
        sb.append(", album='");
        sb.append(this.p);
        sb.append('\'');
        sb.append(", artist='");
        sb.append(this.q);
        sb.append('\'');
        sb.append(", title='");
        sb.append(this.r);
        sb.append('\'');
        sb.append(", albumId=");
        sb.append(this.s);
        sb.append(", bucketId=");
        sb.append(this.f5105t);
        sb.append(", bucketName=");
        sb.append(this.u);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public BdMediaItem(Parcel parcel) {
        this.a = parcel.readLong();
        this.b = parcel.readString();
        this.c = parcel.readLong();
        this.d = parcel.readLong();
        this.e = parcel.readString();
        this.f = parcel.readLong();
        this.g = parcel.readLong();
        this.h = parcel.readInt();
        this.i = parcel.readInt();
        this.j = parcel.readInt();
        this.k = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.l = parcel.readString();
        this.f5104m = parcel.readLong();
        this.n = parcel.readInt();
        this.o = parcel.readString();
        this.p = parcel.readString();
        this.q = parcel.readString();
        this.r = parcel.readString();
        this.s = parcel.readLong();
        this.f5105t = parcel.readLong();
        this.u = parcel.readString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.a);
        parcel.writeString(this.b);
        parcel.writeLong(this.c);
        parcel.writeLong(this.d);
        parcel.writeString(this.e);
        parcel.writeLong(this.f);
        parcel.writeLong(this.g);
        parcel.writeInt(this.h);
        parcel.writeInt(this.i);
        parcel.writeInt(this.j);
        parcel.writeParcelable(this.k, i);
        parcel.writeString(this.l);
        parcel.writeLong(this.f5104m);
        parcel.writeInt(this.n);
        parcel.writeString(this.o);
        parcel.writeString(this.p);
        parcel.writeString(this.q);
        parcel.writeString(this.r);
        parcel.writeLong(this.s);
        parcel.writeLong(this.f5105t);
        parcel.writeString(this.u);
    }
}
