package com.bytedance.android.gamecp.download.api.clean;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.gamecp.download.api.clean.BaseCleanItem;

/* loaded from: classes2.dex */
public class BaseCleanItem implements Parcelable {
    public static final Parcelable.Creator<BaseCleanItem> CREATOR = new Parcelable.Creator<BaseCleanItem>() { // from class: X.0Fkq
        @Override // android.os.Parcelable.Creator
        public final BaseCleanItem[] newArray(int i) {
            return new BaseCleanItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BaseCleanItem createFromParcel(Parcel parcel) {
            return new BaseCleanItem(parcel);
        }
    };
    public final String a;
    public final long b;
    public final String c;
    public final boolean d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BaseCleanItem() {
    }

    public BaseCleanItem(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readLong();
        this.c = parcel.readString();
        this.d = parcel.readInt() == 1;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeLong(this.b);
        parcel.writeString(this.c);
        parcel.writeInt(this.d ? 1 : 0);
    }
}
