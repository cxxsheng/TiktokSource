package com.bytedance.android.livesdk.landscapeslide;

import X.C0ZKL;
import X.C1138404Qp;
import X.C279790Ar8;
import X.C279800Ar9;
import X.C279810ArA;
import X.C286110B3e;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LiveGameNewTagAbUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.platformplayer.api.ILandSlideService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LandSlideService implements ILandSlideService {
    @Override // com.bytedance.android.live.platformplayer.api.ILandSlideService
    public boolean enableLand2Land() {
        return C286110B3e.LIZ();
    }

    @Override // com.bytedance.android.live.platformplayer.api.ILandSlideService
    public boolean isSlideAble() {
        C279790Ar8.h.getClass();
        return C1138404Qp.LIZIZ();
    }

    @Override // com.bytedance.android.live.platformplayer.api.ILandSlideService
    public long getSelectedRoomId() {
        C279790Ar8.h.getClass();
        C279790Ar8 c279790Ar8LIZ = C1138404Qp.LIZ();
        if (c279790Ar8LIZ != null) {
            return c279790Ar8LIZ.g;
        }
        return -1L;
    }

    @Override // com.bytedance.android.live.platformplayer.api.ILandSlideService
    public void showToast(C0ZKL roomSession) {
        String currentUserIdStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        String str = C279800Ar9.d;
        if (C286110B3e.LIZ()) {
            ToastUtil.centerToast(R.string.__res_0x7f11a816, 0);
            long jLJJJI = roomSession.LJJJI();
            String str2 = roomSession.LJIILJJIL;
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
            } else {
                currentUserIdStr = null;
            }
            MiddlewareLiveLogger.inst().sendLog("livesdk_portrait_toast_show", MapsKt__MapsKt.hashMapOf(TuplesKt.to("is_support_landscape", "0"), TuplesKt.to("pre_room_orientation", ProfileManager.VERSION), TuplesKt.to("user_id", String.valueOf(currentUserIdStr)), TuplesKt.to("anchor_id", String.valueOf(str2)), TuplesKt.to("room_id", String.valueOf(jLJJJI))), new Object[0]);
        }
    }

    @Override // com.bytedance.android.live.platformplayer.api.ILandSlideService
    public boolean checkIsNotSupportLandFromDrawer(C0ZKL session) {
        Intrinsics.checkNotNullParameter(session, "session");
        String str = C279800Ar9.d;
        C279800Ar9 c279800Ar9LIZ = C279810ArA.LIZ();
        if (c279800Ar9LIZ != null) {
            if (c279800Ar9LIZ.b) {
                ALogger.d("LiveLandJumpContext", "has check");
            } else {
                if (session.LJJJI() != c279800Ar9LIZ.c) {
                    ALogger.d("LiveLandJumpContext", "not room match");
                    return false;
                }
                if (!session.LJIIJ && OrientationUtils.LJ(session.LJII())) {
                    ALogger.i("LiveLandJumpContext", "w < h , show toast");
                    c279800Ar9LIZ.b = true;
                    return true;
                }
                Room roomLJJJ = session.LJJJ();
                if (roomLJJJ != null && roomLJJJ.getRoomAuthStatus() != null && !roomLJJJ.getRoomAuthStatus().isEnableSwitchLandscape() && !roomLJJJ.isPaidRoom()) {
                    ALogger.i("LiveLandJumpContext", "not enable switch");
                    c279800Ar9LIZ.b = true;
                    return true;
                }
                if (!LiveGameNewTagAbUtil.isGameRoom(session.LJJJ()) && !session.LJJIFFI().getBoolean("live.intent.extra.is_game_live", false)) {
                    ALogger.i("LiveLandJumpContext", "is not game live");
                    c279800Ar9LIZ.b = true;
                    return true;
                }
                c279800Ar9LIZ.b = true;
                return false;
            }
        }
        return false;
    }
}
