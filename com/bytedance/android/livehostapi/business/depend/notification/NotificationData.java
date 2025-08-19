package com.bytedance.android.livehostapi.business.depend.notification;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class NotificationData {
    public final String anchorNickname;
    public final String channelId;
    public final PendingIntent contentIntent;
    public final boolean isPlaying;
    public final PendingIntent pauseCancelNotificationActionIntent;
    public final PendingIntent playActionIntent;
    public final Bitmap roomCover;
    public final String roomTitle;

    public final String getAnchorNickname() {
        return this.anchorNickname;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final PendingIntent getContentIntent() {
        return this.contentIntent;
    }

    public final PendingIntent getPauseCancelNotificationActionIntent() {
        return this.pauseCancelNotificationActionIntent;
    }

    public final PendingIntent getPlayActionIntent() {
        return this.playActionIntent;
    }

    public final Bitmap getRoomCover() {
        return this.roomCover;
    }

    public final String getRoomTitle() {
        return this.roomTitle;
    }

    public final boolean isPlaying() {
        return this.isPlaying;
    }

    public NotificationData(Bitmap bitmap, String str, String str2, boolean z, PendingIntent contentIntent, PendingIntent pendingIntent, String channelId, PendingIntent pendingIntent2) {
        Intrinsics.checkNotNullParameter(contentIntent, "contentIntent");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        this.roomCover = bitmap;
        this.roomTitle = str;
        this.anchorNickname = str2;
        this.isPlaying = z;
        this.contentIntent = contentIntent;
        this.playActionIntent = pendingIntent;
        this.channelId = channelId;
        this.pauseCancelNotificationActionIntent = pendingIntent2;
    }
}
