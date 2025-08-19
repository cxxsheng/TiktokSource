package com.bytedance.android.ec.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.ec.model.BuyNowSourcePageContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class BuyNowSourcePageContext implements Parcelable {
    public static final Parcelable.Creator<BuyNowSourcePageContext> CREATOR = new Parcelable.Creator<BuyNowSourcePageContext>() { // from class: X.0zyF
        @Override // android.os.Parcelable.Creator
        public final BuyNowSourcePageContext[] newArray(int i) {
            return new BuyNowSourcePageContext[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BuyNowSourcePageContext createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BuyNowSourcePageContext(parcel.readString());
        }
    };
    public final String type;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.type);
    }

    public final String getType() {
        return this.type;
    }

    public BuyNowSourcePageContext() {
        this(null);
    }

    public BuyNowSourcePageContext(String str) {
        this.type = str;
    }
}
