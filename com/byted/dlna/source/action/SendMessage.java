package com.byted.dlna.source.action;

import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.upnp.Action;
import com.byted.cast.linkcommon.cybergarage.upnp.Device;
import com.byted.cast.linkcommon.cybergarage.upnp.Service;
import com.byted.cast.linkcommon.security.SecurityUtil;

/* loaded from: classes43.dex */
public class SendMessage extends CustomizedServiceAction {
    public static final String TAG = "SendMessage";
    public ContextManager.CastContext mCastContext;
    public String mCommand;
    public CastLogger mLogger;
    public String mMessage;
    public CastMonitor mMonitor;

    @Override // com.byted.dlna.source.action.BaseAction
    public String execute(Service service) {
        Action action;
        if (service == null || (action = service.getAction("SendMessage")) == null) {
            return null;
        }
        if (this.device.isSupportEncrypt(this.mCastContext)) {
            action.setArgumentValue("InstanceID", "0");
            action.setArgumentValue("Encrypt", 1);
            action.setArgumentValue("Message", SecurityUtil.encode(this.mMessage, "AES/GCM/NoPadding"));
            if (action.postControlAction()) {
                return SecurityUtil.decode(action.getArgumentValue("Response"), "AES/GCM/NoPadding");
            }
            return "";
        }
        action.setArgumentValue("InstanceID", "0");
        action.setArgumentValue("Message", this.mMessage);
        if (action.postControlAction()) {
            return action.getArgumentValue("Response");
        }
        return "";
    }

    public SendMessage(Device device, ContextManager.CastContext castContext, String str, String str2) {
        super(device);
        this.mCastContext = castContext;
        this.mMessage = str;
        this.mCommand = str2;
    }
}
