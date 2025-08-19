package com.byted.link.sink.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class BDLinkServiceInfo implements Parcelable {
    public static final Parcelable.Creator<BDLinkServiceInfo> CREATOR = new Parcelable.Creator<BDLinkServiceInfo>() { // from class: com.byted.link.sink.api.BDLinkServiceInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BDLinkServiceInfo[] newArray(int i) {
            return new BDLinkServiceInfo[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BDLinkServiceInfo createFromParcel(Parcel parcel) {
            return new BDLinkServiceInfo(parcel);
        }
    };
    public String bdlinkVersion;
    public String data;
    public String ip;
    public String ipv6;
    public String name;
    public int port;
    public String protocols;
    public String types;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BDLinkServiceInfo() {
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServiceInfo{name='");
        sb.append(this.name);
        sb.append('\'');
        sb.append(", ip='");
        sb.append(this.ip);
        sb.append('\'');
        sb.append(", port=");
        sb.append(this.port);
        sb.append(", types='");
        sb.append(this.types);
        sb.append('\'');
        sb.append(", protocols=");
        sb.append(this.protocols);
        sb.append(", bdlinkVersion=");
        sb.append(this.bdlinkVersion);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public BDLinkServiceInfo(Parcel parcel) {
        this.name = parcel.readString();
        this.ip = parcel.readString();
        this.port = parcel.readInt();
        this.types = parcel.readString();
        this.protocols = parcel.readString();
        this.bdlinkVersion = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeString(this.ip);
        parcel.writeInt(this.port);
        parcel.writeString(this.types);
        parcel.writeString(this.protocols);
        parcel.writeString(this.bdlinkVersion);
    }
}
