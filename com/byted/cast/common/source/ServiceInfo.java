package com.byted.cast.common.source;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.byted.cast.common.bean.DeviceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes43.dex */
public class ServiceInfo implements Parcelable {
    public static final Parcelable.Creator<ServiceInfo> CREATOR = new Parcelable.Creator<ServiceInfo>() { // from class: com.byted.cast.common.source.ServiceInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ServiceInfo[] newArray(int i) {
            return new ServiceInfo[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ServiceInfo createFromParcel(Parcel parcel) {
            return new ServiceInfo(parcel);
        }
    };
    public int audioSource;
    public boolean bdlinkEnabled;
    public int bitrate;
    public Map browseLeLinkExtras;
    public boolean bytelinkEnabled;
    public String castId;
    public String connectID;
    public String data;
    public int detectFailCount;
    public String deviceID;
    public Map<String, String> deviceParams;
    public String dialServerUrl;
    public int features;
    public int firewall;
    public int fps;
    public int height;
    public String ip;
    public boolean isSupportDetect;
    public boolean isSupportPing;
    public boolean isSupportPlayList;
    public int landscape;
    public final ServiceInfoOrigin mOriginFrom;
    public String mPrivateChannel;
    public String manufacture;
    public int micScale;
    public String name;
    public int port;
    public int portInvite;
    public int portMirror;
    public String protocols;
    public String rtc_appId;
    public String rtc_roomId;
    public String rtc_token;
    public String rtc_userId;
    public int serverMode;
    public String serviceIdentifierUDN;
    public int sinkPC;
    public Object smartViewService;
    public String types;
    public int width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getDetectFailCount() {
        return this.detectFailCount;
    }

    public ServiceInfoOrigin getOriginFrom() {
        return this.mOriginFrom;
    }

    public String getPrivateChannel() {
        return this.mPrivateChannel;
    }

    public boolean isSupportDetect() {
        return this.isSupportDetect;
    }

    public boolean isSupportPing() {
        return this.isSupportPing;
    }

    public ServiceInfo deepCopy() {
        ServiceInfo serviceInfo = new ServiceInfo();
        Map<String, String> map = this.deviceParams;
        if (map != null) {
            serviceInfo.deviceParams.putAll(map);
        }
        serviceInfo.browseLeLinkExtras = this.browseLeLinkExtras;
        serviceInfo.connectID = this.connectID;
        serviceInfo.name = this.name;
        serviceInfo.ip = this.ip;
        serviceInfo.serviceIdentifierUDN = this.serviceIdentifierUDN;
        serviceInfo.manufacture = this.manufacture;
        serviceInfo.port = this.port;
        serviceInfo.data = this.data;
        serviceInfo.bdlinkEnabled = this.bdlinkEnabled;
        serviceInfo.portMirror = this.portMirror;
        serviceInfo.portInvite = this.portInvite;
        serviceInfo.width = this.width;
        serviceInfo.height = this.height;
        serviceInfo.fps = this.fps;
        serviceInfo.features = this.features;
        serviceInfo.deviceID = this.deviceID;
        serviceInfo.bytelinkEnabled = this.bytelinkEnabled;
        serviceInfo.types = this.types;
        serviceInfo.protocols = this.protocols;
        serviceInfo.isSupportPlayList = this.isSupportPlayList;
        serviceInfo.castId = this.castId;
        serviceInfo.isSupportPing = this.isSupportPing;
        serviceInfo.isSupportDetect = this.isSupportDetect;
        serviceInfo.dialServerUrl = this.dialServerUrl;
        serviceInfo.smartViewService = this.smartViewService;
        serviceInfo.bitrate = this.bitrate;
        serviceInfo.micScale = this.micScale;
        serviceInfo.audioSource = this.audioSource;
        serviceInfo.serverMode = this.serverMode;
        serviceInfo.landscape = this.landscape;
        serviceInfo.sinkPC = this.sinkPC;
        return serviceInfo;
    }

    public String toString() {
        String str = this.ip;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServiceInfo{name='");
        sb.append(this.name);
        sb.append('\'');
        sb.append(",serviceIdentifierUDN=");
        sb.append(this.serviceIdentifierUDN);
        sb.append('\'');
        sb.append(", ip='");
        sb.append(str);
        sb.append('\'');
        sb.append(", port=");
        sb.append(this.port);
        sb.append(", bdlinkEnabled=");
        sb.append(this.bdlinkEnabled);
        sb.append(", deviceParams=");
        sb.append(this.deviceParams);
        sb.append(", portMirror=");
        sb.append(this.portMirror);
        sb.append(", portInvite=");
        sb.append(this.portInvite);
        sb.append(", bytelinkEnabled=");
        sb.append(this.bytelinkEnabled);
        sb.append(", types='");
        sb.append(this.types);
        sb.append('\'');
        sb.append(", protocols='");
        sb.append(this.protocols);
        sb.append('\'');
        sb.append(", data='");
        sb.append(this.data);
        sb.append('\'');
        sb.append(", connectID='");
        sb.append(this.connectID);
        sb.append('\'');
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", fps=");
        sb.append(this.fps);
        sb.append(", deviceID=");
        sb.append(this.deviceID);
        sb.append(", features=");
        sb.append(this.features);
        sb.append(", firewall=");
        sb.append(this.firewall);
        sb.append(", manufacture=");
        sb.append(this.manufacture);
        sb.append(", dialServerUrl=");
        sb.append(this.dialServerUrl);
        sb.append(", isSupportPlayList=");
        sb.append(this.isSupportPlayList);
        sb.append(", castId=");
        sb.append(this.castId);
        sb.append(", rtc_appId=");
        sb.append(this.rtc_appId);
        sb.append(", rtc_token=");
        sb.append(this.rtc_token);
        sb.append(", rtc_roomId=");
        sb.append(this.rtc_roomId);
        sb.append(", rtc_userId=");
        sb.append(this.rtc_userId);
        sb.append(", isSupportDetect='");
        sb.append(this.isSupportDetect);
        sb.append('\'');
        sb.append(", detectFailCount='");
        sb.append(this.detectFailCount);
        sb.append('\'');
        sb.append(", originFrom='");
        sb.append(this.mOriginFrom);
        sb.append('\'');
        sb.append(", smartViewService='");
        sb.append(this.smartViewService);
        sb.append('\'');
        sb.append(", bitrate='");
        sb.append(this.bitrate);
        sb.append('\'');
        sb.append(", micScale='");
        sb.append(this.micScale);
        sb.append('\'');
        sb.append(", audioSource='");
        sb.append(this.audioSource);
        sb.append('\'');
        sb.append(", serverMode='");
        sb.append(this.serverMode);
        sb.append('\'');
        sb.append(", landscape='");
        sb.append(this.landscape);
        sb.append('\'');
        sb.append(", sinkPC='");
        sb.append(this.sinkPC);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public ServiceInfo() {
        this.deviceParams = new HashMap();
        this.connectID = "";
        this.data = "";
        this.bdlinkEnabled = true;
        this.portMirror = 0;
        this.portInvite = 0;
        this.bytelinkEnabled = true;
        this.firewall = 0;
        this.protocols = "";
        this.isSupportPlayList = false;
        this.mOriginFrom = new ServiceInfoOrigin();
    }

    public void setDetectFailCount(int i) {
        this.detectFailCount = i;
    }

    public void setPrivateChannel(String str) {
        this.mPrivateChannel = str;
    }

    public void setSupportDetect(boolean z) {
        this.isSupportDetect = z;
    }

    public void setSupportPing(boolean z) {
        this.isSupportPing = z;
    }

    public void appendDlnaDeviceInfo(DeviceInfo deviceInfo) {
        if (deviceInfo == null) {
            return;
        }
        if (TextUtils.isEmpty(this.protocols)) {
            this.protocols = "BDDLNA,";
        } else if (!this.protocols.contains("BDDLNA")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BDDLNA,");
            sb.append(this.protocols);
            this.protocols = StringBuilderCache.release(sb);
        }
        if (!TextUtils.isEmpty(deviceInfo.data)) {
            this.data = deviceInfo.data;
        }
    }

    public void appendBdlinkDeviceInfo(DeviceInfo deviceInfo) {
        if (deviceInfo == null) {
            return;
        }
        setSupportDetect(true);
        setSupportPing(deviceInfo.supportPing());
        if (TextUtils.isEmpty(this.protocols)) {
            this.protocols = "BDLink,";
        } else if (!this.protocols.contains("BDLink")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BDLink,");
            sb.append(this.protocols);
            this.protocols = StringBuilderCache.release(sb);
        }
        this.data = deviceInfo.data;
        if (!TextUtils.isEmpty(deviceInfo.version)) {
            this.deviceParams.put("com.ss.cast:sink-bdlink", deviceInfo.version);
        }
        this.deviceParams.put("source_bdlink_has_device_info", String.valueOf(true));
    }

    public void append(ServiceInfo serviceInfo) {
        this.name = serviceInfo.name;
        this.ip = serviceInfo.ip;
        this.connectID = serviceInfo.connectID;
        int i = serviceInfo.port;
        if (i != -1) {
            this.port = i;
        }
        int i2 = serviceInfo.portMirror;
        if (i2 != -1) {
            this.portMirror = i2;
        }
        this.types = serviceInfo.types;
        this.protocols = serviceInfo.protocols;
        this.data = serviceInfo.data;
        if (TextUtils.equals(serviceInfo.types, "ByteLink")) {
            this.width = serviceInfo.width;
            this.height = serviceInfo.height;
            this.fps = serviceInfo.fps;
            this.firewall = serviceInfo.firewall;
            this.features = serviceInfo.features;
            this.deviceID = serviceInfo.deviceID;
            this.portInvite = serviceInfo.portInvite;
            this.bitrate = serviceInfo.bitrate;
            this.micScale = serviceInfo.micScale;
            this.audioSource = serviceInfo.audioSource;
            this.serverMode = serviceInfo.serverMode;
            this.landscape = serviceInfo.landscape;
            this.sinkPC = serviceInfo.sinkPC;
        }
        if (TextUtils.equals(serviceInfo.types, "ChromeCast")) {
            this.connectID = serviceInfo.connectID;
        }
        if (TextUtils.equals(serviceInfo.types, "BDDLNA")) {
            this.manufacture = serviceInfo.manufacture;
        }
        this.isSupportPlayList = serviceInfo.isSupportPlayList;
        this.castId = serviceInfo.castId;
        this.smartViewService = serviceInfo.smartViewService;
    }

    public ServiceInfo(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        this.deviceParams = new HashMap();
        this.connectID = "";
        this.data = "";
        this.bdlinkEnabled = true;
        this.portMirror = 0;
        this.portInvite = 0;
        this.bytelinkEnabled = true;
        this.firewall = 0;
        this.protocols = "";
        this.isSupportPlayList = false;
        this.mOriginFrom = new ServiceInfoOrigin();
        this.connectID = parcel.readString();
        this.serviceIdentifierUDN = parcel.readString();
        this.name = parcel.readString();
        this.ip = parcel.readString();
        this.manufacture = parcel.readString();
        this.port = parcel.readInt();
        this.data = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.bdlinkEnabled = z;
        this.portMirror = parcel.readInt();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.fps = parcel.readInt();
        this.features = parcel.readInt();
        this.deviceID = parcel.readString();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.bytelinkEnabled = z2;
        this.firewall = parcel.readInt();
        this.types = parcel.readString();
        this.protocols = parcel.readString();
        this.rtc_appId = parcel.readString();
        this.rtc_token = parcel.readString();
        this.rtc_roomId = parcel.readString();
        this.rtc_userId = parcel.readString();
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.isSupportPlayList = z3;
        this.castId = parcel.readString();
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.isSupportDetect = z4;
        this.isSupportPing = parcel.readByte() != 0;
        this.detectFailCount = parcel.readInt();
        this.mPrivateChannel = parcel.readString();
        this.portInvite = parcel.readInt();
        this.bitrate = parcel.readInt();
        this.micScale = parcel.readInt();
        this.audioSource = parcel.readInt();
        this.serverMode = parcel.readInt();
        this.landscape = parcel.readInt();
        this.sinkPC = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.connectID);
        parcel.writeString(this.serviceIdentifierUDN);
        parcel.writeString(this.name);
        parcel.writeString(this.ip);
        parcel.writeString(this.manufacture);
        parcel.writeInt(this.port);
        parcel.writeString(this.data);
        parcel.writeByte(this.bdlinkEnabled ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.portMirror);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeInt(this.fps);
        parcel.writeInt(this.features);
        parcel.writeString(this.deviceID);
        parcel.writeByte(this.bytelinkEnabled ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.firewall);
        parcel.writeString(this.types);
        parcel.writeString(this.protocols);
        parcel.writeString(this.rtc_appId);
        parcel.writeString(this.rtc_token);
        parcel.writeString(this.rtc_roomId);
        parcel.writeString(this.rtc_userId);
        parcel.writeByte(this.isSupportPlayList ? (byte) 1 : (byte) 0);
        parcel.writeString(this.castId);
        parcel.writeByte(this.isSupportDetect ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isSupportPing ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.detectFailCount);
        parcel.writeString(this.mPrivateChannel);
        parcel.writeInt(this.portInvite);
        parcel.writeInt(this.bitrate);
        parcel.writeInt(this.micScale);
        parcel.writeInt(this.audioSource);
        parcel.writeInt(this.serverMode);
        parcel.writeInt(this.landscape);
        parcel.writeInt(this.sinkPC);
    }

    public ServiceInfo(String str, String str2, int i, int i2, String str3, String str4) {
        this.deviceParams = new HashMap();
        this.connectID = "";
        this.data = "";
        this.bdlinkEnabled = true;
        this.portMirror = 0;
        this.portInvite = 0;
        this.bytelinkEnabled = true;
        this.firewall = 0;
        this.protocols = "";
        this.isSupportPlayList = false;
        this.mOriginFrom = new ServiceInfoOrigin();
        this.name = str;
        this.ip = str2;
        this.port = i;
        this.portMirror = i2;
        this.types = str3;
        this.protocols = str4;
    }

    public ServiceInfo(String str, String str2, int i, String str3, int i2, int i3, int i4, int i5) {
        this(str, str2, i, str3, i2, i3, i4, i5, 0);
    }

    public ServiceInfo(String str, String str2, int i, String str3, int i2, int i3, int i4, int i5, int i6) {
        this.deviceParams = new HashMap();
        this.connectID = "";
        this.data = "";
        this.bdlinkEnabled = true;
        this.portMirror = 0;
        this.portInvite = 0;
        this.bytelinkEnabled = true;
        this.firewall = 0;
        this.protocols = "";
        this.isSupportPlayList = false;
        this.mOriginFrom = new ServiceInfoOrigin();
        this.name = str;
        this.ip = str2;
        this.port = i;
        this.data = str3;
        this.portMirror = i2;
        this.width = i3;
        this.height = i4;
        this.fps = i5;
        this.firewall = i6;
    }

    public ServiceInfo(String str, String str2, int i, String str3, int i2, int i3, int i4, int i5, int i6, String str4) {
        this.deviceParams = new HashMap();
        this.connectID = "";
        this.data = "";
        this.bdlinkEnabled = true;
        this.portMirror = 0;
        this.portInvite = 0;
        this.bytelinkEnabled = true;
        this.firewall = 0;
        this.protocols = "";
        this.isSupportPlayList = false;
        this.mOriginFrom = new ServiceInfoOrigin();
        this.name = str;
        this.ip = str2;
        this.port = i;
        this.data = str3;
        this.portMirror = i2;
        this.width = i3;
        this.height = i4;
        this.fps = i5;
        this.deviceID = str4;
        this.firewall = i6;
    }

    public ServiceInfo(String str, String str2, int i, String str3, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.deviceParams = new HashMap();
        this.connectID = "";
        this.data = "";
        this.bdlinkEnabled = true;
        this.portMirror = 0;
        this.portInvite = 0;
        this.bytelinkEnabled = true;
        this.firewall = 0;
        this.protocols = "";
        this.isSupportPlayList = false;
        this.mOriginFrom = new ServiceInfoOrigin();
        this.name = str;
        this.ip = str2;
        this.port = i;
        this.data = str3;
        this.portMirror = i2;
        this.portInvite = i3;
        this.width = i4;
        this.height = i5;
        this.fps = i6;
        this.firewall = i7;
    }
}
