package com.bytedance.android.ec.adapter.api.message;

import X.C2344311Giw;
import com.bytedance.android.ec.adapter.api.message.model.TraceTimeMetric;
import com.bytedance.android.ec.adapter.api.message.model.UpdatedCartInfo;
import java.util.List;

/* loaded from: classes48.dex */
public interface ILiveShoppingMessage {
    public static final C2344311Giw Companion = new Object() { // from class: X.1Giw
    };

    String getCommerceAuthorityChangeToast();

    String getEcomNotice();

    long getMessageId();

    int getMessageType();

    int getMsgType();

    List<String> getSecTargetUid();

    List<String> getTargetUid();

    TraceTimeMetric getTraceTimeMetric();

    int getUpdateType();

    UpdatedCartInfo getUpdatedCartInfo();
}
