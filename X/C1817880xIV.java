package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.fusion.kefu.XrKefuBulletCache;
import com.bytedance.android.xr.group.room.RoomUpdateReason;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.jsb.XrtcJsbServiceImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService;
import com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0xIV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1817880xIV implements InterfaceC1816800xGl, InterfaceC1813980xCD, InterfaceC1823580xRh {
    public static final Map<String, AwemeCallExtraParam.CustomerCallParams> d = new LinkedHashMap();
    public String a;
    public String b;
    public long c;

    @Override // X.InterfaceC1816800xGl
    public final void LIZIZ(String str, Integer num, RoomUpdateReason roomUpdateReason) {
    }

    @Override // X.InterfaceC1823580xRh
    @Deprecated(message = "这一套还不成熟，不保证业务逻辑的正确性，慎用！")
    public final void LJIIIIZZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    public final void LIZLLL(String roomId) throws JSONException {
        IXrtcJsbService iXrtcJsbServiceLIZ;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXrtcJsbService.class, false);
        if (serviceFromMap != null) {
            iXrtcJsbServiceLIZ = (IXrtcJsbService) serviceFromMap;
        } else {
            iXrtcJsbServiceLIZ = XrtcJsbServiceImpl.LIZ();
        }
        int iLJIIIZ = iXrtcJsbServiceLIZ.LJIIIZ(roomId);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("route", iLJIIIZ);
        String str = this.a;
        if (str == null) {
            str = "";
        }
        jSONObject.put("room_id", str);
        LJII(new DefaultXReadableMapImpl(jSONObject), "im.onKefuCallAudioRouteChanged");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        LIZJ("im.onKefuCallAudioRouteChanged", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    public static void LJII(DefaultXReadableMapImpl defaultXReadableMapImpl, String str) {
        EventCenter.enqueueEvent(new Event(str, System.currentTimeMillis(), defaultXReadableMapImpl));
    }

    public static void LIZJ(String str, String str2) {
        XrRtcLogger.LIZ.LJI("XrKefuCallMonitor", O.C("func invoke:  funcName->", str, " msg->", str2));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_name", str);
        eventMapBuilderNewBuilder.appendParam("msg", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("xrtc_kefu_jsb_event_send", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.business.helper.XrKefuCallV2Monitor", "com.bytedance.android.xr.business.helper.XrKefuCallV2Monitor", "logSendJsbEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // X.InterfaceC1816800xGl
    public final void LIZ(int i, String roomId) throws JSONException {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("kefu_state", i);
        String str = this.a;
        if (str == null) {
            str = "";
        }
        jSONObject.put("room_id", str);
        LJII(new DefaultXReadableMapImpl(jSONObject), "im.onKefuCallKefuStateChanged");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        LIZJ("im.onKefuCallKefuStateChanged", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    @Override // X.InterfaceC1813980xCD
    public final void LJ(RoomState fromState, RoomState toState, Object obj) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        if (toState != RoomState.ACCEPTED && toState != RoomState.ONTHECALL) {
            RoomState.Companion.getClass();
            if (C1814930xDk.LIZIZ(toState)) {
                this.c = 0L;
                Map<String, AwemeCallExtraParam.CustomerCallParams> map = d;
                TypeIntrinsics.asMutableMap(map).remove(this.a);
                XrKefuBulletCache.LIZIZ();
                return;
            }
            return;
        }
        this.c = System.currentTimeMillis();
    }

    @Override // X.InterfaceC1823580xRh
    public final void LJIIZILJ(int i, Boolean bool, String source, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // X.InterfaceC1823580xRh
    public final void LJIL(int i, Boolean bool, String source, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!z) {
            LJI(0, 0, 0, true);
        }
    }

    public static void LJI(int i, int i2, int i3, boolean z) throws JSONException {
        String str;
        if (z) {
            str = "im.onLocalAudioPropertiesReport";
        } else {
            str = "im.onRemoteAudioPropertiesReport";
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(": linearVolume->");
        sb.append(i);
        sb.append(",noLinearVolume->");
        sb.append(i2);
        sb.append(",vad->");
        sb.append(i3);
        xrRtcLogger.LIZJ("XrKefuCallMonitor", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("linearVolume", i);
        jSONObject.put("nonlinearVolume", i2);
        jSONObject.put("vad", i3);
        LJII(new DefaultXReadableMapImpl(jSONObject), str);
    }

    @Override // X.InterfaceC1813980xCD
    public final void LJFF(XrRoomInfo roomInfo, RoomState fromState, RoomState toState, Object obj) throws JSONException {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        String strLJIIZILJ = roomInfo.LJIIZILJ();
        if (strLJIIZILJ == null) {
            return;
        }
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        int iLJ = ((IXrtcJsbService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(IXrtcJsbService.class))).LJ(strLJIIZILJ);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("room_state", iLJ);
        String str = this.a;
        if (str == null) {
            str = "";
        }
        jSONObject.put("room_id", str);
        LJII(new DefaultXReadableMapImpl(jSONObject), "im.onKefuCallRoomStateChanged");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        LIZJ("im.onKefuCallRoomStateChanged", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }
}
