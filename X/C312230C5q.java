package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.user.api.IUserServiceV2;
import com.bytedance.android.live.user.api.UserSetting;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkInitResult;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiRtcInfo;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdk.chatroom.viewmodule.IWidget;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdkapi.depend.model.live.LinkerDetail;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Single;
import java.util.Map;

/* renamed from: X.0C5q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C312230C5q extends WidgetPresenter<InterfaceC312240C5r> {
    public final Room c;
    public final boolean d;

    public final void LJJJJL() {
        Map<String, Long> map;
        LinkInitResult linkInitResult;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        Single<IUser> singleUpdateCurrentUser;
        Single<? extends IBaseUser> singleUpdateCurrentUser2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("room linkMap=");
        Room room = this.c;
        LinkerDetail linkerDetail = null;
        if (room != null) {
            map = room.linkMap;
        } else {
            map = null;
        }
        sb.append(map);
        sb.append(' ');
        Room room2 = this.c;
        if (room2 != null) {
            linkerDetail = room2.linkerDetail;
        }
        sb.append(linkerDetail);
        ALogger.i("ttlive_link", StringBuilderCache.release(sb));
        Room room3 = this.c;
        if (room3 != null && (linkInitResult = room3.linkInitResult) != null) {
            int i = room3.linkMicScene;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("attach initResult=");
            sb2.append(linkInitResult.linkMicId);
            sb2.append(" accessToken=");
            sb2.append(linkInitResult.accessToken);
            sb2.append(" initScene=");
            sb2.append(i);
            ALogger.e("ttlive_link", StringBuilderCache.release(sb2));
            if (!TextUtils.isEmpty(linkInitResult.accessToken)) {
                if (linkInitResult.linkMicId > 0 || !TextUtils.isEmpty(linkInitResult.linkMicIdStr)) {
                    this.mDataCenter.lambda$put$1("data_voice_chat_room_shoot_way", "direct_shoot");
                    C0C58 c0c58LJIIL = C0C58.LJIIL();
                    if (TextUtils.isEmpty(linkInitResult.linkMicIdStr)) {
                        c0c58LJIIL.LJFF = String.valueOf(linkInitResult.linkMicId);
                        c0c58LJIIL.LJ = String.valueOf(linkInitResult.linkMicId);
                    } else {
                        String str = linkInitResult.linkMicIdStr;
                        c0c58LJIIL.LJ = str;
                        c0c58LJIIL.LJFF = str;
                    }
                    c0c58LJIIL.LJIIIZ = linkInitResult.vendor;
                    c0c58LJIIL.LJIIJ = linkInitResult.rtcExtInfo;
                    c0c58LJIIL.LJIIL = linkInitResult.liveCoreExtInfo;
                    MultiLiveCoreInfo multiLiveCoreInfo = linkInitResult.multiLiveCoreInfo;
                    if (multiLiveCoreInfo != null) {
                        c0c58LJIIL.LJIIZILJ = multiLiveCoreInfo;
                    }
                    MultiRtcInfo multiRtcInfo = linkInitResult.multiRtcInfo;
                    if (multiRtcInfo != null) {
                        c0c58LJIIL.LJIILIIL = multiRtcInfo;
                    }
                    C0C58.LJIIL().LJJIIZ = linkInitResult.isSupportVideo;
                    C0C7H.LJIIJ().LJIILL(2);
                    if (UserSetting.LIZIZ()) {
                        IUserServiceV2 iUserServiceV2 = (IUserServiceV2) ServiceManager.getService(IUserServiceV2.class);
                        if (iUserServiceV2 != null && (singleUpdateCurrentUser2 = iUserServiceV2.updateCurrentUser(this.mDataCenter, "MediaLinkControlPresenter")) != null) {
                            singleUpdateCurrentUser2.subscribe(new LiveEmptyObserver());
                        }
                    } else {
                        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (singleUpdateCurrentUser = interfaceC1485280oe3User.updateCurrentUser()) != null) {
                            singleUpdateCurrentUser.subscribe(new LiveEmptyObserver());
                        }
                    }
                    this.mDataCenter.lambda$put$1("data_room_shoot_way_exact", "live_take_page");
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    public final /* bridge */ /* synthetic */ void attachView(IWidget iWidget) {
        LJJJJL();
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final /* bridge */ /* synthetic */ void attachView(InterfaceC1530705sE interfaceC1530705sE) {
        LJJJJL();
    }

    public C312230C5q(Room room, boolean z) {
        this.c = room;
        this.d = z;
    }
}
