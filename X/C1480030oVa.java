package X;

import android.content.Context;
import android.os.MessageQueue;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livehostapi.foundation.depend.PluginType;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LIVE_OPT_LOAD_LIVECORE_SO;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0oVa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1480030oVa {
    public static final String[] LIZJ = {"yuv", "NailSLAM_jni", "ttffmpeg", "c++_shared", "AGFX", "bytenn", "audioeffect", "byteaudio", "gaia_lib", "effect"};
    public final Context LIZ;
    public final C1480040oVb LIZIZ;

    public static void LIZIZ() {
        IHostPlugin iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class);
        for (String str : LIZJ) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start load library: ");
                sb.append(str);
                ALogger.d("LoadLiveSourceTask", StringBuilderCache.release(sb));
                if (LIVE_OPT_LOAD_LIVECORE_SO.INSTANCE.getValue().booleanValue()) {
                    Intrinsics.checkNotNull(iHostPlugin);
                    iHostPlugin.loadLibraryV2(2, C1621630sBy.LJI(), "", str, null);
                } else {
                    Intrinsics.checkNotNull(iHostPlugin);
                    iHostPlugin.loadLibrary(2, C1621630sBy.LJI(), "", str, null);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.ent12.loa16", "lohoslibhs", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("load library ");
                sb2.append(str);
                sb2.append(" fail: ");
                sb2.append(th.getMessage());
                ALogger.e("LoadLiveSourceTask", StringBuilderCache.release(sb2));
            }
        }
    }

    public static void LIZJ() {
        InterfaceC1162204Zt<Room> room;
        Room value;
        InterfaceC1162304Zu interfaceC1162304Zu;
        C04YG c04yg = RoomContext.R9;
        String secUid = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL.F4.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[100])) != null) {
            interfaceC1162304Zu.setValue(Boolean.FALSE);
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value = room.getValue()) != null && !value.isVsRoom() && !value.isMergeVSRoom()) {
            IGiftServiceExternal iGiftServiceExternal = (IGiftServiceExternal) ServiceManager.LJIIJ(IGiftServiceExternal.class);
            long id = value.getId();
            if (value.getOwner() != null) {
                User owner = value.getOwner();
                if (owner != null) {
                    secUid = owner.getSecUid();
                }
            } else {
                secUid = "";
            }
            iGiftServiceExternal.syncGiftList(null, id, 2, false, secUid);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0oVb] */
    public C1480030oVa(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = new MessageQueue.IdleHandler() { // from class: X.0oVb
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                final C1480030oVa c1480030oVa = this.LIZ;
                c1480030oVa.getClass();
                PluginType pluginType = PluginType.Camera;
                if (pluginType.isInstalled()) {
                    ALogger.d("LoadLiveSourceTask", "has installed camera");
                    C1480030oVa.LIZIZ();
                    C1480030oVa.LIZJ();
                    return false;
                }
                pluginType.checkInstall(c1480030oVa.LIZ, "gift", new InterfaceC2270621DnN() { // from class: X.0oVc
                    @Override // X.InterfaceC2270621DnN
                    public final void onCancel(String str) {
                        ALogger.d("LoadLiveSourceTask", "install camera cancel");
                        c1480030oVa.getClass();
                        C1480030oVa.LIZ(0, "ttlive_download_camera_plugin_fail");
                    }

                    @Override // X.InterfaceC2270621DnN
                    public final void onSuccess(String str) {
                        ALogger.d("LoadLiveSourceTask", "install camera success");
                        c1480030oVa.getClass();
                        C1480030oVa.LIZ(1, "ttlive_download_camera_plugin_success");
                        c1480030oVa.getClass();
                        C1480030oVa.LIZIZ();
                        c1480030oVa.getClass();
                        C1480030oVa.LIZJ();
                    }
                }, false);
                return false;
            }
        };
    }

    public static void LIZ(int i, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("plugin", "camera");
            C936910aNa.LJIIJJI(str, i, null, jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.ent12.loa16", "dowmo", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
