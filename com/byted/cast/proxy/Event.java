package com.byted.cast.proxy;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public class Event {
    public String appId;
    public long costTime;
    public String packageName;
    public String proxyUrlType;
    public boolean success;
    public String urlEncryptType;
    public String castProtocol = "castproxy";
    public long timestamp = System.currentTimeMillis();

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Event{appId='");
        sb.append(this.appId);
        sb.append('\'');
        sb.append(", packageName='");
        sb.append(this.packageName);
        sb.append('\'');
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        sb.append(", costTime=");
        sb.append(this.costTime);
        sb.append(", success=");
        sb.append(this.success);
        sb.append(", proxyUrlType=");
        sb.append(this.proxyUrlType);
        sb.append(", urlEncryptType=");
        sb.append(this.urlEncryptType);
        sb.append(", castProtocol=");
        sb.append(this.castProtocol);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public Event(Context context, String str) {
        this.appId = str;
        this.packageName = context.getPackageName();
    }

    public Event(Context context, String str, long j, boolean z) {
        this.appId = str;
        this.packageName = context.getPackageName();
        this.costTime = j;
        this.success = z;
    }

    public Event(Context context, String str, String str2, boolean z) {
        String str3;
        this.appId = str;
        this.packageName = context.getPackageName();
        this.proxyUrlType = str2;
        if (z) {
            str3 = "encrypted";
        } else {
            str3 = "unencrypted";
        }
        this.urlEncryptType = str3;
    }

    public Event(Context context, String str, long j, String str2, boolean z, boolean z2) {
        String str3;
        this.appId = str;
        this.packageName = context.getPackageName();
        this.costTime = j;
        this.proxyUrlType = str2;
        this.success = z2;
        if (z) {
            str3 = "encrypted";
        } else {
            str3 = "unencrypted";
        }
        this.urlEncryptType = str3;
    }
}
