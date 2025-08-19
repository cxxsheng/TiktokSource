package com.bytedance.android.live.soloktv.view;

import X.C1109340erh;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.live.soloktv.view.SegmentSelectResult;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SegmentSelectResult implements Parcelable {
    public static final C1109340erh CREATOR = new Parcelable.Creator<SegmentSelectResult>() { // from class: X.0erh
        @Override // android.os.Parcelable.Creator
        public final SegmentSelectResult[] newArray(int i) {
            return new SegmentSelectResult[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SegmentSelectResult createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SegmentSelectResult(parcel);
        }
    };

    @SerializedName("start_index")
    public final int a;

    @SerializedName("end_index")
    public final int b;

    @SerializedName("start_time")
    public final long c;

    @SerializedName("end_time")
    public final long d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int LIZ() {
        return this.b;
    }

    public final long LIZIZ() {
        return this.d;
    }

    public final int LIZJ() {
        return this.a;
    }

    public final long LIZLLL() {
        return this.c;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SegmentSelectResult(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readLong());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeLong(this.c);
        parcel.writeLong(this.d);
    }

    public SegmentSelectResult(int i, int i2, long j, long j2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
    }
}
