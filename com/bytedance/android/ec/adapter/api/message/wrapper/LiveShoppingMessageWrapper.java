package com.bytedance.android.ec.adapter.api.message.wrapper;

import com.bytedance.android.ec.adapter.api.message.ILiveShoppingMessage;
import com.bytedance.android.ec.adapter.api.message.model.TraceTimeMetric;
import com.bytedance.android.ec.adapter.api.message.model.UpdatedCartInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LiveShoppingMessageWrapper implements IWrapperMessage, ILiveShoppingMessage {
    public final ILiveShoppingMessage message;

    @Override // com.bytedance.android.ec.adapter.api.message.ILiveShoppingMessage
    public String getCommerceAuthorityChangeToast() {
        return this.message.getCommerceAuthorityChangeToast();
    }

    @Override // com.bytedance.android.ec.adapter.api.message.ILiveShoppingMessage
    public String getEcomNotice() {
        return this.message.getEcomNotice();
    }

    @Override // com.bytedance.android.ec.adapter.api.message.ILiveShoppingMessage
    public long getMessageId() {
        return this.message.getMessageId();
    }

    @Override // com.bytedance.android.ec.adapter.api.message.ILiveShoppingMessage
    public int getMsgType() {
        return this.message.getMsgType();
    }

    @Override // com.bytedance.android.ec.adapter.api.message.ILiveShoppingMessage
    public List<String> getSecTargetUid() {
        return this.message.getSecTargetUid();
    }

    @Override // com.bytedance.android.ec.adapter.api.message.ILiveShoppingMessage
    public List<String> getTargetUid() {
        return this.message.getTargetUid();
    }

    @Override // com.bytedance.android.ec.adapter.api.message.ILiveShoppingMessage
    public TraceTimeMetric getTraceTimeMetric() {
        return this.message.getTraceTimeMetric();
    }

    @Override // com.bytedance.android.ec.adapter.api.message.ILiveShoppingMessage
    public int getUpdateType() {
        return this.message.getUpdateType();
    }

    @Override // com.bytedance.android.ec.adapter.api.message.ILiveShoppingMessage
    public UpdatedCartInfo getUpdatedCartInfo() {
        return this.message.getUpdatedCartInfo();
    }

    @Override // com.bytedance.android.ec.adapter.api.message.ILiveShoppingMessage
    public int getMessageType() {
        return getMsgType();
    }

    public final String toJsonString() {
        try {
            String json = new Gson().toJson(this.message);
            Intrinsics.checkNotNull(json);
            return json;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.ada.api.mes.wr.liv642", "tjstr", "java/lang/Exception", ProfileManager.VERSION);
            return toString();
        }
    }

    public LiveShoppingMessageWrapper(ILiveShoppingMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.message = message;
    }
}
