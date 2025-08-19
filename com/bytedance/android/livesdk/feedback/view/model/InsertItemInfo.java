package com.bytedance.android.livesdk.feedback.view.model;

import android.os.Bundle;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;

/* loaded from: classes23.dex */
public final class InsertItemInfo {
    public final FeedItem LIZ;
    public final Room LIZIZ;
    public final Bundle LIZJ;
    public final Long LIZLLL;

    public final FeedItem getFeedItem() {
        return this.LIZ;
    }

    public final Long getIndexRoomId() {
        return this.LIZLLL;
    }

    public final Bundle getRomArgs() {
        return this.LIZJ;
    }

    public final Room getRoom() {
        return this.LIZIZ;
    }

    public InsertItemInfo(FeedItem feedItem, Room room, Bundle bundle, Long l) {
        this.LIZ = feedItem;
        this.LIZIZ = room;
        this.LIZJ = bundle;
        this.LIZLLL = l;
    }
}
