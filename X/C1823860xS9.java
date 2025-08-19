package X;

import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.business.newlivecore.XrCallingCoreImpl;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.data.VideoSuperResolutionMode;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xS9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1823860xS9 extends IRTCEngineEventHandler {
    public final XrCallingCoreImpl a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public final Map<String, RemoteStreamKey> i;
    public final Map<String, Boolean> j;

    public final void onForeground() {
        XrRtcLogger.LIZ.LJI("XrRTCSuperResolutionStrategy", "onForeground");
        this.c = true;
        LJIILL("onForeground");
    }

    public final void onScreenOff() {
        XrRtcLogger.LIZ.LJI("XrRTCSuperResolutionStrategy", "onScreenOff");
        this.d = false;
        LJIILL("onScreenOff");
    }

    public final void onScreenOn() {
        XrRtcLogger.LIZ.LJI("XrRTCSuperResolutionStrategy", "onScreenOn");
        this.d = true;
        LJIILL("onScreenOn");
    }

    public C1823860xS9(XrCallingCoreImpl rtcCore) {
        Intrinsics.checkNotNullParameter(rtcCore, "rtcCore");
        this.a = rtcCore;
        this.i = new LinkedHashMap();
        this.j = new LinkedHashMap();
    }

    public final void onBackground(boolean z) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBackground, enableBackgroundWindow = ");
        sb.append(z);
        xrRtcLogger.LJI("XrRTCSuperResolutionStrategy", StringBuilderCache.release(sb));
        this.c = false;
        LJIILL("onBackground");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.ArrayList] */
    public final void LJIILL(String str) {
        boolean z;
        C0P0B c0p0b;
        ?? EmptyList;
        VideoSuperResolutionMode videoSuperResolutionMode;
        int remoteVideoSuperResolution;
        List<ServerRoomParticipant> listLJIILL;
        if (!this.b) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("optSuperResolution failed!, enable = false,from->");
            sb.append(str);
            xrRtcLogger.LJI("XrRTCSuperResolutionStrategy", StringBuilderCache.release(sb));
            return;
        }
        if (!this.h && this.c && this.d && !this.e && !this.g && !this.f) {
            z = true;
        } else {
            z = false;
        }
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("optSuperResolution,calculate->state:");
        sb2.append(z);
        sb2.append(",from->");
        sb2.append(str);
        sb2.append(" isMulti:");
        sb2.append(this.h);
        sb2.append(" isForeground:");
        sb2.append(this.c);
        sb2.append(" isScreenOn:");
        sb2.append(this.d);
        sb2.append(" isFloatWindow:");
        sb2.append(this.e);
        sb2.append(" isCoPlayWatch:");
        sb2.append(this.g);
        sb2.append(" isRemoteSmall:");
        sb2.append(this.f);
        xrRtcLogger2.LJI("XrRTCSuperResolutionStrategy", StringBuilderCache.release(sb2));
        C1824140xSb c1824140xSb = this.a.f7374m;
        if (c1824140xSb != null && (c0p0b = c1824140xSb.LIZ) != null) {
            XRLiveCoreController.a.getClass();
            XrRoomInfo xrRoomInfo = XRLiveCoreController.e;
            if (xrRoomInfo != null && (listLJIILL = xrRoomInfo.LJIILL()) != null) {
                EmptyList = new ArrayList();
                Iterator it = listLJIILL.iterator();
                while (it.hasNext()) {
                    EmptyList.add(String.valueOf(((ServerRoomParticipant) it.next()).getUserId()));
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Map<String, RemoteStreamKey> map = this.i;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                if (EmptyList.contains(entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("optSuperResolution,start: state = ");
            sb3.append(z);
            sb3.append(",from->");
            sb3.append(str);
            sb3.append(",listSize->");
            sb3.append(linkedHashMap.size());
            xrRtcLogger3.LJI("XrRTCSuperResolutionStrategy", StringBuilderCache.release(sb3));
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                if (Intrinsics.areEqual(((LinkedHashMap) this.j).get(entry2.getKey()), Boolean.TRUE) != z) {
                    if (z) {
                        videoSuperResolutionMode = VideoSuperResolutionMode.SCALE_15X;
                    } else {
                        videoSuperResolutionMode = VideoSuperResolutionMode.OFF;
                    }
                    RemoteStreamKey remoteStreamKey = (RemoteStreamKey) entry2.getValue();
                    if (c0p0b.LIZ != null) {
                        remoteVideoSuperResolution = c0p0b.LIZ.setRemoteVideoSuperResolution(remoteStreamKey, videoSuperResolutionMode);
                        if (remoteVideoSuperResolution == 0) {
                        }
                        XrRtcLogger xrRtcLogger4 = XrRtcLogger.LIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("optSuperResolution,superResolutionState->");
                        sb4.append(z);
                        sb4.append(",result:");
                        sb4.append(remoteVideoSuperResolution);
                        sb4.append(",uid->");
                        sb4.append((String) entry2.getKey());
                        sb4.append(",from->");
                        sb4.append(str);
                        xrRtcLogger4.LJI("XrRTCSuperResolutionStrategy", StringBuilderCache.release(sb4));
                    } else {
                        remoteVideoSuperResolution = 0;
                    }
                    this.j.put(entry2.getKey(), Boolean.valueOf(z));
                    XrRtcLogger xrRtcLogger42 = XrRtcLogger.LIZ;
                    StringBuilder sb42 = StringBuilderCache.get();
                    sb42.append("optSuperResolution,superResolutionState->");
                    sb42.append(z);
                    sb42.append(",result:");
                    sb42.append(remoteVideoSuperResolution);
                    sb42.append(",uid->");
                    sb42.append((String) entry2.getKey());
                    sb42.append(",from->");
                    sb42.append(str);
                    xrRtcLogger42.LJI("XrRTCSuperResolutionStrategy", StringBuilderCache.release(sb42));
                }
            }
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("optSuperResolution failed!, rtcEngine = null,from->");
        sb5.append(str);
        xrRtcLogger2.LJI("XrRTCSuperResolutionStrategy", StringBuilderCache.release(sb5));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstRemoteVideoFrameDecoded(RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
        String str;
        String str2;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFirstRemoteVideoFrameDecoded, remoteUid = ");
        if (remoteStreamKey != null) {
            str = remoteStreamKey.userId;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", frameInfo = ");
        sb.append(videoFrameInfo);
        xrRtcLogger.LJI("XrRTCSuperResolutionStrategy", StringBuilderCache.release(sb));
        if (remoteStreamKey != null && (str2 = remoteStreamKey.userId) != null) {
            this.i.put(str2, remoteStreamKey);
            LJIILL("onFirstRemoteVideoFrameDecoded");
        }
    }
}
