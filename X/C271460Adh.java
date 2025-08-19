package X;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.paramtransfer.RoomParamsConsumeStage;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveRoomMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0Adh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C271460Adh {
    public static boolean LJ() {
        String currentUserIdStr;
        Room currentRoom;
        if (TTLiveSDKContext.getHostService() != null && ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ() != null) {
            currentUserIdStr = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().getCurrentUserIdStr();
        } else {
            currentUserIdStr = "0";
        }
        if (UserIdCompat.CC.isValidUid(currentUserIdStr) && (currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom()) != null && currentRoom.getOwner() != null && UserIdCompat.CC.compareEqual(currentRoom.getOwner().getIdStr(), currentUserIdStr)) {
            return true;
        }
        return false;
    }

    public static void LIZ(Bundle bundle) {
        String pullStreamData = RoomBundleUtilsKt.getPullStreamData(bundle);
        String pullShareStreamUrl = RoomBundleUtilsKt.getPullShareStreamUrl(bundle);
        String string = bundle.getString("live.intent.extra.PULL_DEFAULT_RESOLUTION");
        String string2 = bundle.getString("live.intent.extra.PULL_STREAM_URL");
        String string3 = bundle.getString("live.intent.extra.PULL_SDK_PARAMS");
        if (!TextUtils.isEmpty(pullShareStreamUrl)) {
            pullStreamData = pullShareStreamUrl;
        }
        if ((!TextUtils.isEmpty(pullStreamData) && !TextUtils.isEmpty(string)) || (!TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3))) {
            bundle.putBoolean("live.intent.extra.EXTRA_LIVE_HAS_STREAM_ADDR", true);
        }
    }

    public static boolean LIZIZ(C1161304Zk c1161304Zk) {
        String currentUserIdStr;
        Room currentRoom;
        if (TTLiveSDKContext.getHostService() != null && ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ() != null) {
            currentUserIdStr = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().getCurrentUserIdStr();
        } else {
            currentUserIdStr = "0";
        }
        if (!UserIdCompat.CC.isValidUid(currentUserIdStr) || (currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom()) == null || currentRoom.getOwner() == null || !UserIdCompat.CC.compareEqual(currentRoom.getOwner().getIdStr(), currentUserIdStr)) {
            return false;
        }
        if (currentRoom.getLiveRoomMode() == LiveRoomMode.Acquaintance.getValue()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(c1161304Zk.LJIIJJI, R.string.__res_0x7f11a4aa, 0));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(c1161304Zk.LJIIJJI, R.string.__res_0x7f11a4a1, 0));
        }
        ILivePlatformPlayer iLivePlatformPlayerFindRoomPlayer = LivePlatformPlayerManager.findRoomPlayer(currentRoom.getId(), false);
        if (iLivePlatformPlayerFindRoomPlayer != null && iLivePlatformPlayerFindRoomPlayer.player() != null) {
            iLivePlatformPlayerFindRoomPlayer.player().stopAndRelease(null);
        }
        C271660Ae1.LIZ(c1161304Zk, String.valueOf(currentUserIdStr), currentRoom.getId(), "user_is_broadcasting");
        return true;
    }

    public static void LIZJ(C1161304Zk c1161304Zk) {
        boolean z;
        Bundle enterLiveExtra;
        Activity activity = c1161304Zk.LJIIJJI;
        if (activity != null && activity.getWindow() != null) {
            c1161304Zk.LJIIJJI.getWindow().setSoftInputMode(48);
            int iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation = c1161304Zk.LJIILJJIL.getInt("live.intent.extra.SCREEN_ORIENTATION", OrientationUtils.LIZIZ());
            if (PadConfigUtils.LIZJ()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(c1161304Zk.LJIIJJI, iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation);
            }
            Bundle bundle = c1161304Zk.LJIILJJIL;
            if (bundle != null && c1161304Zk.LJIIJJI != null && (enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle)) != null && (enterLiveExtra.getInt("live.intent.extra.ITEM_TYPE", -1) == 14 || enterLiveExtra.getInt("live.intent.extra.ITEM_TYPE", -1) == 15)) {
                iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(c1161304Zk.LJIIJJI);
            }
            C271890AeO c271890AeO = (C271890AeO) c1161304Zk.LIZIZ("RoomSessionTaskConst_live_room_container_data");
            c271890AeO.LJIJI = OrientationUtils.LJ(iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation);
            try {
                LiveVerticalViewPager liveVerticalViewPager = ((C271670Ae2) c1161304Zk.LIZIZ("RoomSessionTaskConst_live_room_inner_feed_data")).LJ;
                if (liveVerticalViewPager != null) {
                    if (!c271890AeO.LJIJI) {
                        z = true;
                    } else {
                        z = false;
                    }
                    liveVerticalViewPager.setIsPortrait(z);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.h.ses11", "setRequestedOrientation", "java/lang/Exception", ProfileManager.VERSION);
            }
            ((InterfaceC272500AfN) c1161304Zk.LIZ(InterfaceC272500AfN.class)).IR0();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(c1161304Zk.LJIIJJI.getWindow(), 128);
            new C280640AsV((FragmentActivity) c1161304Zk.LJIIJJI);
        }
    }

    public static void LJII(Bundle bundle, InterfaceC275220Ajl interfaceC275220Ajl) {
        Fragment fragment;
        Bundle arguments;
        if (interfaceC275220Ajl != null && (fragment = interfaceC275220Ajl.getFragment()) != null && (arguments = fragment.getArguments()) != null && bundle != null) {
            arguments.putInt("live.intent.extra.EXTRA_VR_GYRO_STATUS", bundle.getInt("live.intent.extra.EXTRA_VR_GYRO_STATUS", -1));
        }
    }

    public static boolean LIZLLL(C271670Ae2 c271670Ae2, FragmentActivity fragmentActivity) {
        if (!C273470Agw.LIZ.getValue().booleanValue()) {
            if (!c271670Ae2.LJIIZILJ && fragmentActivity != null && !fragmentActivity.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.INITIALIZED)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void LJFF(Bundle bundle, RoomParamsConsumeStage roomParamsConsumeStage) {
        if (ServiceManager.getService(IRoomModuleService.class) != null && ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getRoomParamsConsumeManager() != null) {
            ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getRoomParamsConsumeManager().notifyConsumeParams(bundle, roomParamsConsumeStage, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.os.Bundle LJI(long r14, android.os.Bundle r16) {
        /*
            Method dump skipped, instructions count: 905
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C271460Adh.LJI(long, android.os.Bundle):android.os.Bundle");
    }
}
