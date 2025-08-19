package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.broadcast.LiveBroadcastShellFragment;
import com.bytedance.android.livesdk.config.setting.AnchorPerformanceConfig;
import com.bytedance.android.livesdkapi.depend.model.live.AnchorData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0nj1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class RunnableC1449920nj1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ LiveBroadcastShellFragment a;
    public final /* synthetic */ C1448520ngl b;
    public final /* synthetic */ Ref.ObjectRef<String> c;

    public RunnableC1449920nj1(LiveBroadcastShellFragment liveBroadcastShellFragment, C1448520ngl c1448520ngl, Ref.ObjectRef<String> objectRef) {
        this.a = liveBroadcastShellFragment;
        this.b = c1448520ngl;
        this.c = objectRef;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FragmentActivity activity;
        Room room;
        StreamUrl streamUrl;
        LiveCoreSDKData liveCoreSDKData;
        LiveCoreSDKData.PushData pushData;
        String frameScale;
        String idStr;
        String strName;
        StreamUrlExtra streamUrlExtra;
        String pushSdkParams;
        StreamUrl streamUrl2;
        InterfaceC639450Ovs liveStream;
        StreamUrl streamUrl3;
        AnchorData anchorData;
        AnchorData anchorData2;
        String frameScale2;
        StreamUrlExtra streamUrlExtra2;
        InterfaceC1450140njN interfaceC1450140njNRL;
        Map<String, View> mapZA;
        View view;
        IPerformanceManager iPerformanceManager;
        long roomId;
        LiveBroadcastShellFragment liveBroadcastShellFragment = this.a;
        liveBroadcastShellFragment.M = true;
        if (this.b.LIZ) {
            liveBroadcastShellFragment.G = true;
            if (AnchorPerformanceConfig.open() && (iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)) != null) {
                Room room2 = this.b.LIZIZ;
                if (room2 != null) {
                    roomId = room2.getRoomId();
                } else {
                    roomId = 0;
                }
                iPerformanceManager.startMkStallMonitorForAnchor(roomId, this.a.w);
            }
            ALogger.i("LiveBroadcastFunctionBridge", "room has created.");
            LiveBroadcastShellFragment liveBroadcastShellFragment2 = this.a;
            if (liveBroadcastShellFragment2.w) {
                liveBroadcastShellFragment2.AV();
                LiveBroadcastShellFragment liveBroadcastShellFragment3 = this.a;
                if (!liveBroadcastShellFragment3.x) {
                    liveBroadcastShellFragment3.zV();
                }
                InterfaceC1450170njQ interfaceC1450170njQ = this.a.e;
                if (interfaceC1450170njQ != null && (interfaceC1450140njNRL = interfaceC1450170njQ.rL()) != null && (mapZA = interfaceC1450140njNRL.zA()) != null && (view = mapZA.get("PREVIEW_SURFACE_VIEW")) != null) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.topMargin = 0;
                        marginLayoutParams.leftMargin = 0;
                        marginLayoutParams.rightMargin = 0;
                        marginLayoutParams.bottomMargin = 0;
                    }
                    layoutParams.width = -1;
                    layoutParams.height = -1;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                }
                LiveBroadcastShellFragment liveBroadcastShellFragment4 = this.a;
                Room room3 = this.b.LIZIZ;
                liveBroadcastShellFragment4.j = room3;
                if (room3 != null && (anchorData2 = room3.anchorData) != null && (frameScale2 = anchorData2.getFrameScale()) != null) {
                    LiveBroadcastShellFragment liveBroadcastShellFragment5 = this.a;
                    Room room4 = liveBroadcastShellFragment5.j;
                    if (room4 != null && (streamUrlExtra2 = room4.getStreamUrlExtra()) != null) {
                        streamUrlExtra2.setRatio(liveBroadcastShellFragment5.vV(frameScale2));
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("frameScale:");
                    sb.append(frameScale2);
                    ALogger.i("LiveBroadcastFunctionBridge", StringBuilderCache.release(sb));
                }
                LiveBroadcastShellFragment liveBroadcastShellFragment6 = this.a;
                liveBroadcastShellFragment6.getClass();
                String pushSdkParams2 = null;
                C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_REAL_START_IN_ROOM, null, null, null);
                c944660aa5LIZJ.LJIILIIL(0);
                Room room5 = liveBroadcastShellFragment6.j;
                if (room5 == null || (anchorData = room5.anchorData) == null || (frameScale = anchorData.getFrameScale()) == null) {
                    frameScale = "";
                }
                c944660aa5LIZJ.LJIIIIZZ(frameScale, "frame_scale");
                Room room6 = liveBroadcastShellFragment6.j;
                if (room6 == null || (idStr = room6.getIdStr()) == null) {
                    idStr = "";
                }
                c944660aa5LIZJ.LJIIIIZZ(idStr, "room_id");
                LiveMode liveMode = liveBroadcastShellFragment6.p;
                if (liveMode == null || (strName = liveMode.name()) == null) {
                    strName = "";
                }
                c944660aa5LIZJ.LJIIIIZZ(strName, "live_mode");
                c944660aa5LIZJ.LIZ().LIZ();
                LiveBroadcastShellFragment liveBroadcastShellFragment7 = this.a;
                liveBroadcastShellFragment7.z = false;
                if (liveBroadcastShellFragment7.uV()) {
                    ALogger.i("LiveBroadcastFunctionBridge", "updateSdkParams with room data.");
                    InterfaceC1450170njQ interfaceC1450170njQ2 = this.a.e;
                    if (interfaceC1450170njQ2 != null && (liveStream = interfaceC1450170njQ2.getLiveStream()) != null) {
                        Room room7 = this.a.j;
                        if (room7 != null && (streamUrl3 = room7.getStreamUrl()) != null) {
                            pushSdkParams2 = streamUrl3.getPushSdkParams();
                        }
                        liveStream.updateSdkParams(pushSdkParams2);
                    }
                } else {
                    Room room8 = this.a.j;
                    if ((room8 != null && (streamUrlExtra = room8.getStreamUrlExtra()) != null) || (streamUrlExtra = this.a.v) != null) {
                        LiveBroadcastShellFragment liveBroadcastShellFragment8 = this.a;
                        Room room9 = liveBroadcastShellFragment8.j;
                        if (room9 == null || (streamUrl2 = room9.getStreamUrl()) == null || (pushSdkParams = streamUrl2.getPushSdkParams()) == null) {
                            pushSdkParams = "";
                        }
                        liveBroadcastShellFragment8.BV(streamUrlExtra, pushSdkParams, "rebuild_liveCore");
                    }
                }
            }
            if (!this.a.w && ((room = this.b.LIZIZ) == null || (streamUrl = room.getStreamUrl()) == null || (liveCoreSDKData = streamUrl.getLiveCoreSDKData()) == null || (pushData = liveCoreSDKData.pushData) == null || !pushData.preSchedule)) {
                ALogger.e("create_duration", "preSchedule != true");
                LiveBroadcastShellFragment liveBroadcastShellFragment9 = this.a;
                StreamUrlExtra streamUrlExtra3 = liveBroadcastShellFragment9.v;
                if (streamUrlExtra3 != null) {
                    liveBroadcastShellFragment9.BV(streamUrlExtra3, this.c.element, "");
                }
            }
            this.a.ll();
        } else if (!liveBroadcastShellFragment.w && (activity = liveBroadcastShellFragment.getActivity()) != null) {
            activity.finish();
        }
        this.a.l = false;
    }
}
