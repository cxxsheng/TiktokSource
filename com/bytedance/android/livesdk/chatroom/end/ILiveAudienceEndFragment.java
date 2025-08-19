package com.bytedance.android.livesdk.chatroom.end;

import android.os.Bundle;
import android.view.View;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.functions.Function0;

/* loaded from: classes23.dex */
public interface ILiveAudienceEndFragment {
    View backToMainView();

    boolean fragmentIsVisible();

    Room getCurRoom();

    View getView();

    void hT(int i);

    void onHideFragment();

    void onHideInteractionFragment();

    void onShowFragment();

    void setData(Room room, Function0<Boolean> function0, String str, Bundle bundle);

    void setDataCenter(DataCenter dataCenter);

    void setMicRoomNotLoyalUser(boolean z);

    void setUserVisibleHint(boolean z);
}
