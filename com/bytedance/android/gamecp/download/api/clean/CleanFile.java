package com.bytedance.android.gamecp.download.api.clean;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.gamecp.download.api.clean.CleanFile;

/* loaded from: classes2.dex */
public class CleanFile extends BaseCleanItem {
    public static final Parcelable.Creator<CleanFile> CREATOR = new Parcelable.Creator<CleanFile>() { // from class: X.0Fkp
        @Override // android.os.Parcelable.Creator
        public final CleanFile[] newArray(int i) {
            return new CleanFile[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CleanFile createFromParcel(Parcel parcel) {
            return new CleanFile(parcel);
        }
    };
    public final String e;
    public final String f;
    public final boolean g;
    public final String h;

    @Override // com.bytedance.android.gamecp.download.api.clean.BaseCleanItem, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String LIZ() {
        return this.h;
    }

    public CleanFile() {
        this.h = "clean_file";
    }

    public CleanFile(Parcel parcel) {
        this.h = "clean_file";
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readInt() == 1;
        this.h = parcel.readString();
    }

    @Override // com.bytedance.android.gamecp.download.api.clean.BaseCleanItem, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeInt(this.g ? 1 : 0);
        parcel.writeString(this.h);
    }
}
