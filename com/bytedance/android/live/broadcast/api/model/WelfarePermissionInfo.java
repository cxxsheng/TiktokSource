package com.bytedance.android.live.broadcast.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.live.broadcast.api.model.WelfarePermissionInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.user.PermissionData.WelfarePermissionInfo")
/* loaded from: classes25.dex */
public class WelfarePermissionInfo implements Parcelable {
    public static final Parcelable.Creator<WelfarePermissionInfo> CREATOR = new Parcelable.Creator<WelfarePermissionInfo>() { // from class: X.0oGW
        @Override // android.os.Parcelable.Creator
        public final WelfarePermissionInfo[] newArray(int i) {
            return new WelfarePermissionInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final WelfarePermissionInfo createFromParcel(Parcel parcel) {
            return new WelfarePermissionInfo(parcel);
        }
    };

    @SerializedName("available")
    public boolean available;

    @SerializedName("setting_page_url")
    public String settingPageUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public WelfarePermissionInfo() {
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WelfarePermissionInfo{available=");
        sb.append(this.available);
        sb.append(", settingPageUrl='");
        sb.append(this.settingPageUrl);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public WelfarePermissionInfo(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.available = z;
        this.settingPageUrl = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.available ? (byte) 1 : (byte) 0);
        parcel.writeString(this.settingPageUrl);
    }
}
