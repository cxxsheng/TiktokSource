package com.bytedance.android.ec.adapter.impl.message;

import X.AbstractC2572609vt;
import com.bytedance.android.ec.adapter.api.message.ILiveShoppingMessage;
import com.bytedance.android.ec.adapter.api.message.model.TraceTimeMetric;
import com.bytedance.android.ec.adapter.api.message.model.UpdatedCartInfo;
import com.bytedance.android.livesdkapi.message.ExternalMessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@ProtoMessage("webcast.im.LiveShoppingMessage")
/* loaded from: classes51.dex */
public class LiveShoppingMessage extends AbstractC2572609vt implements ILiveShoppingMessage {

    @SerializedName("commerce_authority_change_toast")
    public String commerceAuthorityChangeToast;

    @SerializedName("ecom_notice")
    public String ecomNotice;

    @SerializedName("msg_type")
    public int msgType;

    @SerializedName("sec_target_uid")
    public List<String> secTargetUid;

    @SerializedName("target_uid")
    public List<Long> targetUid;

    @SerializedName("trace_time_metric")
    public TraceTimeMetric traceTimeMetric;

    @SerializedName("update_type")
    public int updateType;

    @SerializedName("updated_cart_info")
    public UpdatedCartInfo updatedCartInfo;

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public int getIntType() {
        return 1002;
    }

    @Override // com.bytedance.android.ec.adapter.api.message.ILiveShoppingMessage
    public String getCommerceAuthorityChangeToast() {
        return this.commerceAuthorityChangeToast;
    }

    @Override // com.bytedance.android.ec.adapter.api.message.ILiveShoppingMessage
    public String getEcomNotice() {
        return this.ecomNotice;
    }

    @Override // com.bytedance.android.livesdkapi.message.IExternalLiveMessage
    public ExternalMessageType getExternalMessageType() {
        return ExternalMessageType.EXTERNAL_SHOPPING;
    }

    @Override // com.bytedance.android.ec.adapter.api.message.ILiveShoppingMessage
    public int getMessageType() {
        return this.msgType;
    }

    @Override // com.bytedance.android.ec.adapter.api.message.ILiveShoppingMessage
    public int getMsgType() {
        return this.msgType;
    }

    @Override // com.bytedance.android.ec.adapter.api.message.ILiveShoppingMessage
    public List<String> getSecTargetUid() {
        return this.secTargetUid;
    }

    @Override // com.bytedance.android.ec.adapter.api.message.ILiveShoppingMessage
    public TraceTimeMetric getTraceTimeMetric() {
        return this.traceTimeMetric;
    }

    @Override // com.bytedance.android.ec.adapter.api.message.ILiveShoppingMessage
    public int getUpdateType() {
        return this.updateType;
    }

    @Override // com.bytedance.android.ec.adapter.api.message.ILiveShoppingMessage
    public UpdatedCartInfo getUpdatedCartInfo() {
        return this.updatedCartInfo;
    }

    @Override // com.bytedance.android.ec.adapter.api.message.ILiveShoppingMessage
    public List<String> getTargetUid() {
        ArrayList arrayList = new ArrayList();
        Iterator<Long> it = this.targetUid.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toString());
        }
        return arrayList;
    }
}
