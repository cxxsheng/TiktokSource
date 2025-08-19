package com.bd.im.model.live;

import X.C0AYP;
import android.os.Parcel;
import android.os.Parcelable;
import com.bd.im.model.live.ImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ImageModel implements Parcelable {
    public static final C0AYP CREATOR = new Parcelable.Creator<ImageModel>() { // from class: X.0AYP
        @Override // android.os.Parcelable.Creator
        public final ImageModel[] newArray(int i) {
            return new ImageModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ImageModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ImageModel(parcel);
        }
    };

    @SerializedName("uri")
    public String a;

    @SerializedName("url_list")
    public List<String> b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public ImageModel() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImageModel(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.a = parcel.readString();
        this.b = parcel.createStringArrayList();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.a);
        parcel.writeStringList(this.b);
    }
}
