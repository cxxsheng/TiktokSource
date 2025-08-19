package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0fEH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1123340fEH extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "directOpenRadarGroup", required = false)
    Boolean getDirectOpenRadarGroup();

    @XBridgeParamField(isGetter = true, keyPath = "enterFromFirst", required = false)
    String getEnterFromFirst();

    @XBridgeParamField(isGetter = true, keyPath = "enterFromSecond", required = false)
    String getEnterFromSecond();

    @XBridgeParamField(isGetter = true, keyPath = "height", required = false)
    Number getHeight();

    @XBridgeParamField(isGetter = true, keyPath = "inviteEnterFrom", required = false)
    String getInviteEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "pitayaCellTailString", required = false)
    String getPitayaCellTailString();

    @XBridgeParamField(isGetter = true, keyPath = "taskGroupId", required = false)
    String getTaskGroupId();

    @XBridgeParamField(isGetter = true, keyPath = "taskId", required = false)
    String getTaskId();

    @XBridgeParamField(isGetter = true, keyPath = "taskToken", required = false)
    String getTaskToken();

    @XBridgeParamField(isGetter = true, keyPath = "isPrivate", required = true)
    boolean isPrivate();
}
