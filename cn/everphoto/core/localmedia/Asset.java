package cn.everphoto.core.localmedia;

import X.C1876470yp0;
import X.InterfaceC1876480yp1;
import com.ss.android.vesdk.VEUtils;
import java.io.Serializable;

/* loaded from: classes32.dex */
public class Asset implements Comparable<Asset>, Cloneable, Serializable {
    public long creationTime;
    public String fileName;
    public int height;
    public double latitude;
    public String localId;
    public String location;
    public double longitude;
    public int mimeIndex;
    public String mimeType;
    public long modifiedTime;
    public Integer orientation;
    public String relativePath;
    public String resourcePath;
    public long size;
    public long takenTime;
    public int type;
    public int videoDuration;
    public int width;

    public long getCreationTime() {
        return this.creationTime;
    }

    public String getFileName() {
        return this.fileName;
    }

    public int getHeight() {
        return this.height;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public String getLocalId() {
        return this.localId;
    }

    public String getLocation() {
        return this.location;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public long getModifiedTime() {
        return this.modifiedTime;
    }

    public String getRelativePath() {
        return this.relativePath;
    }

    public String getResourcePath() {
        return this.resourcePath;
    }

    public long getSize() {
        return this.size;
    }

    public long getTakenTime() {
        return this.takenTime;
    }

    public int getType() {
        return this.type;
    }

    public int getVideoDuration() {
        return this.videoDuration;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isImage() {
        if (this.type == 1) {
            return true;
        }
        return false;
    }

    public long getDisplayTime() {
        long j = this.takenTime;
        if (j > 0) {
            return j;
        }
        return this.creationTime;
    }

    public int hashCode() {
        return getLocalId().hashCode();
    }

    public boolean isGif() {
        if (this.mimeIndex == 2) {
            return true;
        }
        return false;
    }

    public boolean isVideo() {
        if (this.type == 3) {
            return true;
        }
        return false;
    }

    public int getOrientation() {
        VEUtils.VEVideoFileInfo videoFileInfo;
        if (this.orientation == null) {
            if (isVideo() && (videoFileInfo = VEUtils.getVideoFileInfo(this.resourcePath)) != null) {
                this.orientation = Integer.valueOf(videoFileInfo.rotation);
            }
            if (this.orientation == null) {
                this.orientation = 0;
            }
        }
        return this.orientation.intValue();
    }

    public void setFileName(String str) {
        this.fileName = str;
    }

    public void setLatitude(double d) {
        this.latitude = d;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    public void setLongitude(double d) {
        this.longitude = d;
    }

    public void setRelativePath(String str) {
        this.relativePath = str;
    }

    public void setTakenTime(long j) {
        this.takenTime = j;
    }

    public static Asset fromPath(String str) {
        InterfaceC1876480yp1 interfaceC1876480yp1 = C1876470yp0.LIZ;
        if (interfaceC1876480yp1 != null) {
            return interfaceC1876480yp1.LIZ(str);
        }
        throw new IllegalArgumentException("mediasource == null");
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        return getLocalId().equals(((Asset) obj).getLocalId());
    }

    @Override // java.lang.Comparable
    public int compareTo(Asset asset) {
        if (asset == null) {
            return -1;
        }
        if (this == asset || this.localId.equals(asset.localId)) {
            return 0;
        }
        long displayTime = asset.getDisplayTime();
        long displayTime2 = getDisplayTime();
        if (displayTime2 > displayTime) {
            return -1;
        }
        if (displayTime2 < displayTime) {
            return 1;
        }
        return Integer.compare(hashCode(), asset.hashCode());
    }

    public Asset(String str, String str2, int i, long j, long j2, long j3, long j4, int i2, Integer num, String str3, int i3, int i4, int i5, String str4) {
        this.localId = str;
        this.resourcePath = str2;
        this.type = i;
        this.takenTime = j2;
        this.creationTime = j3;
        this.modifiedTime = j4;
        this.videoDuration = i2;
        this.orientation = num;
        this.width = i4;
        this.height = i5;
        this.mimeType = str3;
        this.mimeIndex = i3;
        this.size = j;
        this.location = str4;
    }
}
