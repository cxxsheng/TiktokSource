package com.byted.cast.common;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class CommandExecuteStatus {
    public String description;
    public String exception;
    public boolean isUpnpError;
    public String localAddrHost;
    public int playErrorCode;

    public String getDescription() {
        return this.description;
    }

    public String getException() {
        return this.exception;
    }

    public String getLocalAddrHost() {
        return this.localAddrHost;
    }

    public int getPlayErrorCode() {
        return this.playErrorCode;
    }

    public boolean isUpnpError() {
        return this.isUpnpError;
    }

    public CommandExecuteStatus() {
        setDescription("");
        setException("");
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommandExecuteStatus{playErrorCode='");
        sb.append(this.playErrorCode);
        sb.append('\'');
        sb.append(", description='");
        sb.append(this.description);
        sb.append('\'');
        sb.append(", exception='");
        sb.append(this.exception);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setException(String str) {
        this.exception = str;
    }

    public void setLocalAddrHost(String str) {
        this.localAddrHost = str;
    }

    public void setPlayErrorCode(int i) {
        this.playErrorCode = i;
    }

    public void setUpnpError(boolean z) {
        this.isUpnpError = z;
    }

    public CommandExecuteStatus(int i, String str, String str2) {
        setPlayErrorCode(i);
        setDescription(str);
        setException(str2);
    }
}
