package com.amap.api.location;

import com.amap.api.location.AMapLocationClientOption;
import com.loc.fv;

/* loaded from: classes41.dex */
public class AMapLocationQualityReport implements Cloneable {
    public boolean b;
    public int d;
    public long f;
    public boolean g;
    public int c = 2;
    public String e = "UNKNOWN";
    public AMapLocationClientOption.AMapLocationMode a = AMapLocationClientOption.AMapLocationMode.Hight_Accuracy;

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public AMapLocationQualityReport m185clone() {
        AMapLocationQualityReport aMapLocationQualityReport = new AMapLocationQualityReport();
        try {
            super.clone();
        } catch (Throwable unused) {
        }
        try {
            aMapLocationQualityReport.setGpsStatus(this.c);
            aMapLocationQualityReport.setGPSSatellites(this.d);
            aMapLocationQualityReport.setWifiAble(this.b);
            aMapLocationQualityReport.setNetUseTime(this.f);
            aMapLocationQualityReport.setNetworkType(this.e);
            aMapLocationQualityReport.setLocationMode(this.a);
            aMapLocationQualityReport.setInstallHighDangerMockApp(this.g);
            return aMapLocationQualityReport;
        } catch (Throwable th) {
            fv.a(th, "AMapLocationQualityReport", "clone");
            return aMapLocationQualityReport;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getAdviseMessage() {
        /*
            r5 = this;
            java.lang.StringBuffer r2 = new java.lang.StringBuffer
            r2.<init>()
            com.amap.api.location.AMapLocationClientOption$AMapLocationMode r4 = r5.a
            com.amap.api.location.AMapLocationClientOption$AMapLocationMode r0 = com.amap.api.location.AMapLocationClientOption.AMapLocationMode.Battery_Saving
            if (r4 == r0) goto L20
            int r3 = r5.c
            r1 = 4
            if (r3 == 0) goto L59
            r0 = 1
            if (r3 == r0) goto L56
            r0 = 2
            if (r3 == r0) goto L53
            r0 = 3
            if (r3 == r0) goto L50
            if (r3 != r1) goto L20
            java.lang.String r0 = "您的设置禁用了GPS定位权限，开启GPS定位权限有助于提高定位的精确度\n"
        L1d:
            r2.append(r0)
        L20:
            com.amap.api.location.AMapLocationClientOption$AMapLocationMode r1 = r5.a
            com.amap.api.location.AMapLocationClientOption$AMapLocationMode r0 = com.amap.api.location.AMapLocationClientOption.AMapLocationMode.Device_Sensors
            if (r1 == r0) goto L3e
            java.lang.String r1 = "DISCONNECTED"
            java.lang.String r0 = r5.e
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L43
            java.lang.String r0 = "您的设备未连接到网络，无法进行网络定位\n"
        L32:
            r2.append(r0)
        L35:
            boolean r0 = r5.b
            if (r0 != 0) goto L3e
            java.lang.String r0 = "您的设备WIFI开关已关闭，打开WIFI开关有助于提高定位的成功率\n"
            r2.append(r0)
        L3e:
            java.lang.String r0 = r2.toString()
            return r0
        L43:
            java.lang.String r1 = "2G"
            java.lang.String r0 = r5.e
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L35
            java.lang.String r0 = "您的设备网络状态不太好，网络定位可能会有延迟\n"
            goto L32
        L50:
            java.lang.String r0 = "您的设备当前设置的定位模式不包含GPS定位，选择包含GPS模式的定位模式有助于提高定位的精确度\n"
            goto L1d
        L53:
            java.lang.String r0 = "您的设备关闭了GPS定位功能，开启GPS定位功能有助于提高定位的精确度\n"
            goto L1d
        L56:
            java.lang.String r0 = "您的设备没有GPS模块或者GPS模块异常，无法进行GPS定位\n"
            goto L1d
        L59:
            com.amap.api.location.AMapLocationClientOption$AMapLocationMode r0 = com.amap.api.location.AMapLocationClientOption.AMapLocationMode.Device_Sensors
            if (r4 != r0) goto L20
            int r0 = r5.d
            if (r0 >= r1) goto L20
            java.lang.String r0 = "当前GPS信号弱，位置更新可能会延迟\n"
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.location.AMapLocationQualityReport.getAdviseMessage():java.lang.String");
    }

    public int getGPSSatellites() {
        return this.d;
    }

    public int getGPSStatus() {
        return this.c;
    }

    public long getNetUseTime() {
        return this.f;
    }

    public String getNetworkType() {
        return this.e;
    }

    public boolean isInstalledHighDangerMockApp() {
        return this.g;
    }

    public boolean isWifiAble() {
        return this.b;
    }

    public void setGPSSatellites(int i) {
        this.d = i;
    }

    public void setGpsStatus(int i) {
        this.c = i;
    }

    public void setInstallHighDangerMockApp(boolean z) {
        this.g = z;
    }

    public void setLocationMode(AMapLocationClientOption.AMapLocationMode aMapLocationMode) {
        this.a = aMapLocationMode;
    }

    public void setNetUseTime(long j) {
        this.f = j;
    }

    public void setNetworkType(String str) {
        this.e = str;
    }

    public void setWifiAble(boolean z) {
        this.b = z;
    }
}
