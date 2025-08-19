package com.byted.cast.linkcommon.cybergarage.upnp.event;

import java.net.URL;

/* loaded from: classes43.dex */
public class Subscriber {
    public String SID;
    public int deliveryPort;
    public int dlnaCustomizeVersion;
    public long notifyCount;
    public long subscriptionTime;
    public long timeOut;
    public String ifAddr = "";
    public String deliveryURL = "";
    public String deliveryHost = "";
    public String deliveryPath = "";

    public String getDeliveryHost() {
        return this.deliveryHost;
    }

    public String getDeliveryPath() {
        return this.deliveryPath;
    }

    public int getDeliveryPort() {
        return this.deliveryPort;
    }

    public String getDeliveryURL() {
        return this.deliveryURL;
    }

    public int getDlnaCustomizeVersion() {
        return this.dlnaCustomizeVersion;
    }

    public String getInterfaceAddress() {
        return this.ifAddr;
    }

    public long getNotifyCount() {
        return this.notifyCount;
    }

    public String getSID() {
        return this.SID;
    }

    public long getSubscriptionTime() {
        return this.subscriptionTime;
    }

    public long getTimeOut() {
        return this.timeOut;
    }

    public boolean isSupportEncrypt() {
        if (this.dlnaCustomizeVersion >= 3) {
            return true;
        }
        return false;
    }

    public void renew() {
        setSubscriptionTime(System.currentTimeMillis());
        setNotifyCount(0);
    }

    public Subscriber() {
        renew();
    }

    public void incrementNotifyCount() {
        long j = this.notifyCount;
        if (j == Long.MAX_VALUE) {
            this.notifyCount = 1L;
        } else {
            this.notifyCount = j + 1;
        }
    }

    public boolean isExpired() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.timeOut == -1 || getSubscriptionTime() + (getTimeOut() * 1000) >= jCurrentTimeMillis) {
            return false;
        }
        return true;
    }

    public void setDlnaCustomizeVersion(int i) {
        this.dlnaCustomizeVersion = i;
    }

    public void setInterfaceAddress(String str) {
        this.ifAddr = str;
    }

    public void setNotifyCount(int i) {
        this.notifyCount = i;
    }

    public void setSID(String str) {
        this.SID = str;
    }

    public void setSubscriptionTime(long j) {
        this.subscriptionTime = j;
    }

    public void setTimeOut(long j) {
        this.timeOut = j;
    }

    public void setDeliveryURL(String str) {
        this.deliveryURL = str;
        try {
            URL url = new URL(str);
            this.deliveryHost = url.getHost();
            this.deliveryPath = url.getPath();
            this.deliveryPort = url.getPort();
        } catch (Exception unused) {
        }
    }
}
