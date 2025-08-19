package X;

import com.bytedance.android.live.room.navi.userinfo_p.widget.LiveRoomUserInfoPlatformWidget;
import com.bytedance.android.live.room.navi.userinfo_p.widget.UserInfoElementManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;

/* renamed from: X.0rzD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1613720rzD<T> implements C04YE {
    public final /* synthetic */ LiveRoomUserInfoPlatformWidget a;

    public C1613720rzD(LiveRoomUserInfoPlatformWidget liveRoomUserInfoPlatformWidget) {
        this.a = liveRoomUserInfoPlatformWidget;
    }

    @Override // X.C04YE, io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        IRoom iRoom = (IRoom) obj;
        UserInfoElementManager userInfoElementManager = this.a.a;
        if (userInfoElementManager != null) {
            userInfoElementManager.LJIIIZ(iRoom);
        }
    }
}
