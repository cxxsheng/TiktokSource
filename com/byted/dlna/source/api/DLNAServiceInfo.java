package com.byted.dlna.source.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes43.dex */
public class DLNAServiceInfo implements Parcelable {
    public static final Parcelable.Creator<DLNAServiceInfo> CREATOR = new Parcelable.Creator<DLNAServiceInfo>() { // from class: com.byted.dlna.source.api.DLNAServiceInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DLNAServiceInfo[] newArray(int i) {
            return new DLNAServiceInfo[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DLNAServiceInfo createFromParcel(Parcel parcel) {
            return new DLNAServiceInfo(parcel);
        }
    };
    public String applicationUrl;
    public String connectId;
    public String data;
    public Map<String, String> deviceParams;
    public String ip;
    public String manufacture;
    public String name;
    public int port;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DLNAServiceInfo() {
    }

    public Map<String, String> getDeviceMap() {
        HashMap map = new HashMap();
        map.put("friendly_name", this.name);
        map.put("dlna_ip", this.ip);
        map.put("dlna_port", String.valueOf(this.port));
        map.put("dlna_manufacture", this.manufacture);
        Map<String, String> map2 = this.deviceParams;
        if (map2 != null) {
            map.putAll(map2);
        }
        return map;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DLNAServiceInfo{name='");
        sb.append(this.name);
        sb.append('\'');
        sb.append(", ip='");
        sb.append(this.ip);
        sb.append('\'');
        sb.append(", port=");
        sb.append(this.port);
        sb.append(", manufacture=");
        sb.append(this.manufacture);
        sb.append(", deviceParams=");
        sb.append(this.deviceParams);
        sb.append(", data=");
        sb.append(this.data);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public DLNAServiceInfo(Parcel parcel) {
        this.name = parcel.readString();
        this.ip = parcel.readString();
        this.port = parcel.readInt();
        this.manufacture = parcel.readString();
        this.deviceParams = parcel.readHashMap(HashMap.class.getClassLoader());
        this.data = parcel.readString();
    }

    public void updateDeviceParams(String str, String str2) {
        if (this.deviceParams == null) {
            this.deviceParams = new HashMap();
        }
        this.deviceParams.put(str, str2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeString(this.ip);
        parcel.writeInt(this.port);
        parcel.writeString(this.manufacture);
        parcel.writeMap(this.deviceParams);
        parcel.writeString(this.data);
    }
}
