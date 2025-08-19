package com.byted.dlna.source.bean;

import com.byted.cast.common.CommandExecuteStatus;
import com.byted.cast.linkcommon.cybergarage.upnp.UPnPStatus;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class SetAvTransportURIInfo {
    public boolean isSuccess;
    public CommandExecuteStatus mCommandExecuteStatus;
    public UPnPStatus mHttpStatus;
    public UPnPStatus mUpnpStatus;

    public CommandExecuteStatus getCommandExecuteStatus() {
        return this.mCommandExecuteStatus;
    }

    public UPnPStatus getHttpStatus() {
        return this.mHttpStatus;
    }

    public UPnPStatus getUpnpStatus() {
        return this.mUpnpStatus;
    }

    public boolean isSuccess() {
        return this.isSuccess;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SetAvTransportURIInfo{isSuccess='");
        sb.append(this.isSuccess);
        sb.append('\'');
        sb.append(", mCommandExecuteStatus='");
        sb.append(this.mCommandExecuteStatus);
        sb.append('\'');
        sb.append(", mHttpStatus='");
        sb.append(this.mHttpStatus);
        sb.append('\'');
        sb.append(", mUpnpStatus='");
        sb.append(this.mUpnpStatus);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setCommandExecuteStatus(CommandExecuteStatus commandExecuteStatus) {
        this.mCommandExecuteStatus = commandExecuteStatus;
    }

    public void setHttpStatus(UPnPStatus uPnPStatus) {
        this.mHttpStatus = uPnPStatus;
    }

    public void setSuccess(boolean z) {
        this.isSuccess = z;
    }

    public void setUpnpStatus(UPnPStatus uPnPStatus) {
        this.mUpnpStatus = uPnPStatus;
    }
}
