package X;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.FloatWindowBusinessLine;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Zn8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C914310Zn8 implements ILiveFloatViewService {
    @Override // com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService
    public final void LIZ() {
        ILivePlayerClient iLivePlayerClientLJFF = LJFF();
        if (iLivePlayerClientLJFF != null) {
            iLivePlayerClientLJFF.stop();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService
    public final String getCurResolution() {
        ILivePlayerClient iLivePlayerClientLJFF = LJFF();
        if (iLivePlayerClientLJFF != null) {
            return iLivePlayerClientLJFF.getCurrentResolution();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService
    public final boolean isFloatViewShowing() {
        return ((ILiveVideoFloatWindowService) ServiceManager.LJIIJ(ILiveVideoFloatWindowService.class)).isFloatWindowShowing();
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService
    public final void pauseLiveStream() {
        ILivePlayerClient iLivePlayerClientLJFF = LJFF();
        if (iLivePlayerClientLJFF != null) {
            iLivePlayerClientLJFF.pause();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService
    public final void stopFloatView() {
        ((ILiveVideoFloatWindowService) ServiceManager.LJIIJ(ILiveVideoFloatWindowService.class)).stopShowFloat();
    }

    public static ILivePlayerClient LJFF() {
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Room> room;
        Room value;
        Long lValueOf;
        if (new SettingKey<Boolean>() { // from class: X.080s
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && (lValueOf = Long.valueOf(value.getRoomId())) != null && lValueOf.longValue() != 0) {
            return LivePlatformPlayerManager.curPlayer(lValueOf.longValue(), false);
        }
        return LivePlatformPlayerManager.getCurrentClient();
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService
    public final void LIZIZ() {
        try {
            ILivePlayerClient iLivePlayerClientLJFF = LJFF();
            if (iLivePlayerClientLJFF != null) {
                if (new SettingKey<Boolean>() { // from class: X.080t
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue()) {
                    ALogger.i("LiveFloatViewService", "pullAudioStream ->>> player has been released, need to reStream");
                    LiveRequest liveRequest = iLivePlayerClientLJFF.getLiveRequest();
                    if (liveRequest != null) {
                        ALogger.i("LiveFloatViewService", "liveRequest is valid, do streaming.");
                        iLivePlayerClientLJFF.stream(liveRequest, null);
                    }
                }
                iLivePlayerClientLJFF.resume();
                iLivePlayerClientLJFF.ignoreLossAudioFocus(true);
                if (!Intrinsics.areEqual(iLivePlayerClientLJFF.getCurrentResolution(), "ao") && JSONObjectProtectorUtils.getJSONObject(new JSONObject(iLivePlayerClientLJFF.getPullStreamData()), "data").has("ao")) {
                    ALogger.i("LiveFloatViewService", "switch ao");
                    ILivePlayerClient iLivePlayerClientLJFF2 = LJFF();
                    if (iLivePlayerClientLJFF2 != null) {
                        iLivePlayerClientLJFF2.switchResolution("ao");
                    }
                }
                iLivePlayerClientLJFF.unmute("LiveFloatViewService.pullAudioStream");
            } else {
                iLivePlayerClientLJFF = null;
            }
            Result.m1866constructorimpl(iLivePlayerClientLJFF);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.g.liv196", "pulaustr1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService
    public final void LIZJ(IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener) {
        ((ILiveVideoFloatWindowService) ServiceManager.LJIIJ(ILiveVideoFloatWindowService.class)).removeVideoFloatManagerListener(videoFloatManagerListener);
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService
    public final void LJ(C1018170cUe c1018170cUe) {
        ((ILiveVideoFloatWindowService) ServiceManager.LJIIJ(ILiveVideoFloatWindowService.class)).addVideoFloatManagerListener(c1018170cUe);
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService
    public final void toggleLiveAudio(boolean z) {
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService != null) {
            iLiveVideoFloatWindowService.toggleLiveAudio(z);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService
    public final void setResolution(String resolution) {
        String currentResolution;
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        try {
            ILivePlayerClient iLivePlayerClientLJFF = LJFF();
            if (iLivePlayerClientLJFF != null) {
                iLivePlayerClientLJFF.ignoreLossAudioFocus(false);
            }
            ILivePlayerClient iLivePlayerClientLJFF2 = LJFF();
            if (iLivePlayerClientLJFF2 != null) {
                currentResolution = iLivePlayerClientLJFF2.getCurrentResolution();
            } else {
                currentResolution = null;
            }
            if (resolution.length() != 0 && !Intrinsics.areEqual(currentResolution, resolution)) {
                ILivePlayerClient iLivePlayerClientLJFF3 = LJFF();
                if (iLivePlayerClientLJFF3 != null) {
                    iLivePlayerClientLJFF3.switchResolution(resolution);
                }
                RxBus.LIZJ().LIZ(new LiveEvent(42));
                ILivePlayerClient iLivePlayerClientLJFF4 = LJFF();
                if (iLivePlayerClientLJFF4 != null) {
                    iLivePlayerClientLJFF4.unmute("LiveFloatViewService.setResolution");
                }
                ALogger.i("LiveFloatViewService", "switchResolution ".concat(resolution));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.g.liv196", "seres10", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("LiveFloatViewService", "resetResolutionIfNeed error", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cb A[Catch: all -> 0x00d0, TRY_LEAVE, TryCatch #0 {all -> 0x00d0, blocks: (B:5:0x002b, B:7:0x0033, B:9:0x0039, B:11:0x0041, B:13:0x0047, B:15:0x004d, B:17:0x0053, B:19:0x0059, B:21:0x005f, B:22:0x0063, B:23:0x0067, B:25:0x006d, B:27:0x0073, B:28:0x007c, B:30:0x0082, B:32:0x008d, B:34:0x0091, B:36:0x0097, B:38:0x00a3, B:39:0x00a9, B:43:0x00b9, B:44:0x00bb, B:46:0x00c7, B:48:0x00cb), top: B:59:0x002b }] */
    @Override // com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(android.content.Context r12, long r13, boolean r15, boolean r16, android.widget.RelativeLayout.LayoutParams r17) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C914310Zn8.LIZLLL(android.content.Context, long, boolean, boolean, android.widget.RelativeLayout$LayoutParams):void");
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService
    public final void showFloatViewNow(Context context, Long l, boolean z, boolean z2, HashMap<String, String> map, HashMap<String, String> map2) {
        Activity activityLIZIZ = C1283204tP.LIZIZ(context);
        if (activityLIZIZ == null) {
            ActivityUtil.LIZ.getClass();
            activityLIZIZ = ActivityUtil.LIZLLL();
            if (activityLIZIZ == null) {
                return;
            }
        }
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.LJIIJ(ILiveVideoFloatWindowService.class);
        InnerContextEntity.InnerFloatExtra innerFloatExtra = new InnerContextEntity.InnerFloatExtra();
        innerFloatExtra.setRequestPage("gamecp_game_detail");
        innerFloatExtra.setMobParams(map);
        innerFloatExtra.setMute(z2);
        innerFloatExtra.setFinishOnClick(z);
        innerFloatExtra.setEnterRoomId(l);
        innerFloatExtra.setBusinessLine(FloatWindowBusinessLine.Game);
        innerFloatExtra.setExtParams(map2);
        iLiveVideoFloatWindowService.startShowFloat(activityLIZIZ, innerFloatExtra);
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService2 = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService2 != null) {
            iLiveVideoFloatWindowService2.stopShowFloatInNextLifecycle();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService
    public final void showFloatViewNow(DialogFragment fragment, FrameLayout rootView, Long l, boolean z, boolean z2, HashMap<String, String> map, HashMap<String, String> map2) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.LJIIJ(ILiveVideoFloatWindowService.class);
        InnerContextEntity.InnerFloatExtra innerFloatExtra = new InnerContextEntity.InnerFloatExtra();
        innerFloatExtra.setRequestPage("gamecp_game_detail");
        innerFloatExtra.setMobParams(map);
        innerFloatExtra.setMute(z2);
        innerFloatExtra.setFinishOnClick(z);
        innerFloatExtra.setEnterRoomId(l);
        innerFloatExtra.setBusinessLine(FloatWindowBusinessLine.Game);
        innerFloatExtra.setExtParams(map2);
        iLiveVideoFloatWindowService.startShowFloat(fragment, rootView, innerFloatExtra);
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService2 = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService2 != null) {
            iLiveVideoFloatWindowService2.stopShowFloatInNextLifecycle();
        }
    }
}
