package com.bytedance.android.ec.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.ec.model.BuyNowServiceTag;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class BuyNowServiceTag implements Parcelable, Serializable {
    public static final Parcelable.Creator<BuyNowServiceTag> CREATOR = new Parcelable.Creator<BuyNowServiceTag>() { // from class: X.0NyU
        @Override // android.os.Parcelable.Creator
        public final BuyNowServiceTag[] newArray(int i) {
            return new BuyNowServiceTag[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BuyNowServiceTag createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BuyNowServiceTag(parcel.readString(), parcel.readString(), parcel.readString());
        }
    };
    public final String color;
    public String icon;
    public final String text;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.text);
        dest.writeString(this.icon);
        dest.writeString(this.color);
    }

    public final String getColor() {
        return this.color;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getText() {
        return this.text;
    }

    public BuyNowServiceTag() {
        this(null, null, null);
    }

    public final JSONObject asJSONDescription() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("text", this.text);
        jSONObject.put("icon", this.icon);
        jSONObject.put("color", this.color);
        return jSONObject;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public BuyNowServiceTag(String str, String str2, String str3) {
        this.text = str;
        this.icon = str2;
        this.color = str3;
    }
}
