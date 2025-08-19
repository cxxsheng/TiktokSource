package X;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07R6, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07R6 {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(FragmentActivity fragmentActivity, Room room) {
        String currentUserIdStr;
        String serverDeviceId;
        Long lValueOf;
        boolean z;
        String str;
        String idStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        HashMap map = new HashMap();
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        String str2 = "";
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "";
        }
        map.put("user_id", currentUserIdStr);
        IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
        if (iHostContext == null || (serverDeviceId = iHostContext.getServerDeviceId()) == null) {
            serverDeviceId = "";
        }
        map.put("device_id", serverDeviceId);
        if (room != null && (idStr = room.getIdStr()) != null) {
            str2 = idStr;
        }
        map.put("room_id", str2);
        String streamIdStr = null;
        if (room != null) {
            lValueOf = Long.valueOf(room.getLiveRoomMode());
        } else {
            lValueOf = null;
        }
        map.put("room_type", lValueOf);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stream-");
        if (room != null) {
            streamIdStr = room.getStreamIdStr();
        }
        sb.append(streamIdStr);
        map.put("stream_name", StringBuilderCache.release(sb));
        Object systemService = fragmentActivity.getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        Iterator it = ArrayIteratorKt.iterator(((AudioManager) systemService).getDevices(2));
        while (it.hasNext()) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) it.next();
            if (audioDeviceInfo.getType() == 3 || audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 7) {
                z = true;
                break;
            }
        }
        z = false;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("headset", str);
        map.put("feed_stream", "0");
        Object systemService2 = fragmentActivity.getSystemService("audio");
        Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService2;
        map.put("volume_level", String.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3) / GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(audioManager, 3)));
        return map;
    }

    public static void LIZIZ(Context context, Room room) {
        ILivePlayerClient iLivePlayerClientCurPlayer;
        IPlayerLogger iPlayerLoggerLogger;
        Intrinsics.checkNotNullParameter(context, "context");
        if (room != null && (iLivePlayerClientCurPlayer = LivePlatformPlayerManager.curPlayer(room.getRoomId(), false)) != null && (iPlayerLoggerLogger = iLivePlayerClientCurPlayer.logger()) != null) {
            iPlayerLoggerLogger.feedbackException("mixed_audio", "", null);
        }
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
        if (fragmentActivityLIZIZ != null) {
            String strLIZ = C07FU.LIZ.getValue().LIZ();
            if (strLIZ != null && strLIZ.length() != 0) {
                try {
                    Uri.Builder builderBuildUpon = Uri.parse(strLIZ).buildUpon();
                    for (Map.Entry entry : ((HashMap) LIZ(fragmentActivityLIZIZ, room)).entrySet()) {
                        String str = (String) entry.getKey();
                        Object value = entry.getValue();
                        if (value != null) {
                            builderBuildUpon.appendQueryParameter(str, value.toString());
                        }
                    }
                    Uri uriBuild = builderBuildUpon.build();
                    Intrinsics.checkNotNullExpressionValue(uriBuild, "let(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("the final schema is ");
                    sb.append(uriBuild);
                    ALogger.d("AudioFeedbackAction", StringBuilderCache.release(sb));
                    HybridDialog hybridDialogShowHybridDialog = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).showHybridDialog(fragmentActivityLIZIZ, uriBuild, null);
                    if (hybridDialogShowHybridDialog != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("the audioFeedback dialog is ");
                        sb2.append(hybridDialogShowHybridDialog);
                        ALogger.d("AudioFeedbackAction", StringBuilderCache.release(sb2));
                        return;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.dis1.uti.aud69", "sfeecar", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("parse audio feedback dialog schema fail.the uri is ");
                    sb3.append(strLIZ);
                    ALogger.e("AudioFeedbackAction", StringBuilderCache.release(sb3), e);
                    return;
                }
            } else {
                ALogger.d("AudioFeedbackAction", "the audio feedback dialog schema is null or empty");
                return;
            }
        }
        ALogger.d("AudioFeedbackAction", "the context is null");
    }
}
