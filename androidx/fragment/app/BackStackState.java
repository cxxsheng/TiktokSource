package androidx.fragment.app;

import X.C1E9B;
import X.C2280761E8x;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.BackStackState;
import java.util.ArrayList;

/* loaded from: classes46.dex */
public final class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = new Parcelable.Creator<BackStackState>() { // from class: X.1E9M
        @Override // android.os.Parcelable.Creator
        public final BackStackState[] newArray(int i) {
            return new BackStackState[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BackStackState createFromParcel(Parcel parcel) {
            return new BackStackState(parcel);
        }
    };
    public final int[] a;
    public final ArrayList<String> b;
    public final int[] c;
    public final int[] d;
    public final int e;
    public final String f;
    public final int g;
    public final int h;
    public final CharSequence i;
    public final int j;
    public final CharSequence k;
    public final ArrayList<String> l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList<String> f5092m;
    public final boolean n;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public BackStackState(Parcel parcel) {
        boolean z;
        this.a = parcel.createIntArray();
        this.b = parcel.createStringArrayList();
        this.c = parcel.createIntArray();
        this.d = parcel.createIntArray();
        this.e = parcel.readInt();
        this.f = parcel.readString();
        this.g = parcel.readInt();
        this.h = parcel.readInt();
        this.i = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.j = parcel.readInt();
        this.k = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.l = parcel.createStringArrayList();
        this.f5092m = parcel.createStringArrayList();
        if (parcel.readInt() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
    }

    public BackStackState(C2280761E8x c2280761E8x) {
        String str;
        int size = c2280761E8x.mOps.size();
        this.a = new int[size * 5];
        if (c2280761E8x.mAddToBackStack) {
            this.b = new ArrayList<>(size);
            this.c = new int[size];
            this.d = new int[size];
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                C1E9B c1e9b = c2280761E8x.mOps.get(i2);
                int i3 = i + 1;
                this.a[i] = c1e9b.LIZ;
                ArrayList<String> arrayList = this.b;
                Fragment fragment = c1e9b.LIZIZ;
                if (fragment != null) {
                    str = fragment.mWho;
                } else {
                    str = null;
                }
                arrayList.add(str);
                int[] iArr = this.a;
                int i4 = i3 + 1;
                iArr[i3] = c1e9b.LIZJ;
                int i5 = i4 + 1;
                iArr[i4] = c1e9b.LIZLLL;
                int i6 = i5 + 1;
                iArr[i5] = c1e9b.LJ;
                i = i6 + 1;
                iArr[i6] = c1e9b.LJFF;
                this.c[i2] = c1e9b.LJI.ordinal();
                this.d[i2] = c1e9b.LJII.ordinal();
            }
            this.e = c2280761E8x.mTransition;
            this.f = c2280761E8x.mName;
            this.g = c2280761E8x.LIZJ;
            this.h = c2280761E8x.mBreadCrumbTitleRes;
            this.i = c2280761E8x.mBreadCrumbTitleText;
            this.j = c2280761E8x.mBreadCrumbShortTitleRes;
            this.k = c2280761E8x.mBreadCrumbShortTitleText;
            this.l = c2280761E8x.mSharedElementSourceNames;
            this.f5092m = c2280761E8x.mSharedElementTargetNames;
            this.n = c2280761E8x.mReorderingAllowed;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.a);
        parcel.writeStringList(this.b);
        parcel.writeIntArray(this.c);
        parcel.writeIntArray(this.d);
        parcel.writeInt(this.e);
        parcel.writeString(this.f);
        parcel.writeInt(this.g);
        parcel.writeInt(this.h);
        TextUtils.writeToParcel(this.i, parcel, 0);
        parcel.writeInt(this.j);
        TextUtils.writeToParcel(this.k, parcel, 0);
        parcel.writeStringList(this.l);
        parcel.writeStringList(this.f5092m);
        parcel.writeInt(this.n ? 1 : 0);
    }
}
