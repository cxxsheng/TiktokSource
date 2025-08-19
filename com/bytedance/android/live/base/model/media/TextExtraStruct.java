package com.bytedance.android.live.base.model.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.live.base.model.media.TextExtraStruct;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public class TextExtraStruct implements Parcelable {
    public static final Parcelable.Creator<TextExtraStruct> CREATOR = new Parcelable.Creator<TextExtraStruct>() { // from class: X.0FoZ
        @Override // android.os.Parcelable.Creator
        public final TextExtraStruct[] newArray(int i) {
            return new TextExtraStruct[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TextExtraStruct createFromParcel(Parcel parcel) {
            return new TextExtraStruct(parcel);
        }
    };

    @SerializedName("end")
    public int end;
    public transient boolean isAddPosition;

    @SerializedName("start")
    public int start;

    @SerializedName("user_id")
    public long userId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TextExtraStruct() {
    }

    public int getEnd() {
        return this.end;
    }

    public int getStart() {
        return this.start;
    }

    public long getUserId() {
        return this.userId;
    }

    public boolean isAddPosition() {
        return this.isAddPosition;
    }

    public void setAddPosition(boolean z) {
        this.isAddPosition = z;
    }

    public void setEnd(int i) {
        this.end = i;
    }

    public void setStart(int i) {
        this.start = i;
    }

    public void setUserId(long j) {
        this.userId = j;
    }

    public TextExtraStruct(Parcel parcel) {
        this.start = parcel.readInt();
        this.end = parcel.readInt();
        this.userId = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.start);
        parcel.writeInt(this.end);
        parcel.writeLong(this.userId);
    }
}
