package com.bytedance.android.livesdk.interactivity.api;

import X.C1147504Uc;
import X.C1744506lc;
import X.C1744606ld;
import X.InterfaceC1678106au;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdk.interactivity.roomnotice.view.RoomNoticeDialog;
import com.bytedance.android.livesdk.interactivity.roomnotice.view.RoomNoticeLandscapeDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class RoomNoticeService implements IRoomNoticeService {
    @Override // com.bytedance.android.livesdk.interactivity.api.IRoomNoticeService
    public String getNoticeLengthTip(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('/');
        sb.append(C1147504Uc.LIZ());
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IRoomNoticeService
    public void openRoomNoticeDialog(FragmentActivity fragmentActivity, String str, String str2, InterfaceC1678106au<String> interfaceC1678106au) {
        C1744506lc c1744506lc = RoomNoticeDialog.Companion;
        Intrinsics.checkNotNull(fragmentActivity);
        c1744506lc.getClass();
        C1744506lc.LIZ(fragmentActivity, str, str2);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IRoomNoticeService
    public void openLandscapeRoomNoticeDialog(FragmentActivity activity, Room room, String str, String str2) {
        C1744606ld c1744606ld = RoomNoticeLandscapeDialog.Companion;
        Intrinsics.checkNotNull(activity);
        Intrinsics.checkNotNull(room);
        c1744606ld.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(room, "room");
        RoomNoticeLandscapeDialog roomNoticeLandscapeDialog = new RoomNoticeLandscapeDialog();
        roomNoticeLandscapeDialog.setRoom(room);
        roomNoticeLandscapeDialog.show(activity.getSupportFragmentManager(), "RoomNoticeLandscapeDialog");
    }
}
