package com.amap.api.maps2d;

/* loaded from: classes41.dex */
public class AMapException extends Exception {
    public String a;

    public String getErrorMessage() {
        return this.a;
    }

    public AMapException() {
        this.a = "未知的错误";
    }

    public AMapException(String str) {
        this.a = str;
    }
}
