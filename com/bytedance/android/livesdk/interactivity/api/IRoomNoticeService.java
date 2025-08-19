package com.bytedance.android.livesdk.interactivity.api;

import X.InterfaceC1678106au;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.depend.model.live.Room;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.api.RoomNoticeService")
/* loaded from: classes34.dex */
public interface IRoomNoticeService extends IService {
    String getNoticeLengthTip(int i);

    void openLandscapeRoomNoticeDialog(FragmentActivity fragmentActivity, Room room, String str, String str2);

    void openRoomNoticeDialog(FragmentActivity fragmentActivity, String str, String str2, InterfaceC1678106au<String> interfaceC1678106au);
}
