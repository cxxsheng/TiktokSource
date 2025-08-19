package com.bytedance.android.livesdk.chatroom.room;

import X.C0ZNJ;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.livepullstream.api.apm.APMEvent;
import com.bytedance.android.live.livepullstream.api.apm.EnterRoomErrorResult;
import com.bytedance.android.live.network.response.EnterRoomInfoResult;
import com.bytedance.android.livesdk.feedback.view.model.InsertItemInfo;
import com.bytedance.android.livesdk.feedback.view.model.RemoveItemInfo;
import com.bytedance.ies.sdk.widgets.NextLiveData;

/* loaded from: classes16.dex */
public final class LiveZygoteEventHub extends C0ZNJ {
    public final MutableLiveData<EnterRoomErrorResult> LJJIJL = new MutableLiveData<>();
    public final NextLiveData<EnterRoomInfoResult> LJJIJLIJ = new NextLiveData<>();
    public final MutableLiveData<APMEvent> LJJIL = new MutableLiveData<>();
    public final NextLiveData<InsertItemInfo> LJJIZ = new NextLiveData<>();
    public final NextLiveData<RemoveItemInfo> LJJJ = new NextLiveData<>();

    public final MutableLiveData<APMEvent> getApmEvent() {
        return this.LJJIL;
    }

    public final MutableLiveData<EnterRoomErrorResult> getEnterFailed() {
        return this.LJJIJL;
    }

    public final NextLiveData<EnterRoomInfoResult> getEnterRoomInfo() {
        return this.LJJIJLIJ;
    }

    public final NextLiveData<InsertItemInfo> getInsertFeedItem() {
        return this.LJJIZ;
    }

    public final NextLiveData<RemoveItemInfo> getRemoveFeedItem() {
        return this.LJJJ;
    }
}
