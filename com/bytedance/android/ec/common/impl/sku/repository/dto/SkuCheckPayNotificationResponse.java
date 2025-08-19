package com.bytedance.android.ec.common.impl.sku.repository.dto;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.response.ECCheckPayNotification;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes53.dex */
public final class SkuCheckPayNotificationResponse extends CommerceBaseResponse {

    @SerializedName("notification")
    public ECCheckPayNotification notification;

    @SerializedName("notifications")
    public List<ECCheckPayNotification> notifications;

    public final ECCheckPayNotification getNotification() {
        return this.notification;
    }

    public final List<ECCheckPayNotification> getNotifications() {
        return this.notifications;
    }

    public final void setNotification(ECCheckPayNotification eCCheckPayNotification) {
        this.notification = eCCheckPayNotification;
    }

    public final void setNotifications(List<ECCheckPayNotification> list) {
        this.notifications = list;
    }
}
