package com.bytedance.android.livesdk.chatroom.room.core;

import X.AbstractC919550Zva;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;

/* loaded from: classes16.dex */
public interface IPreEnterRoomManager {
    AbstractC919550Zva LIZ(long j);

    IEnterRoomController getCurPreEnterRoomController(long j);

    MutableLiveData<BackendGeneratedData> getFeedViewStoreData();

    MutableLiveData<BackendGeneratedData> getPreEnterRoomBackendData(long j);

    boolean preEnterRoom(long j, Bundle bundle);

    void removeSplitEnterData(long j);

    void resetControllerForSession(long j);

    <T> void setFeedViewStoreData(long j, T t2, Class<T> cls);
}
