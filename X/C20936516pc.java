package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.livesdk.link.model.IMultiChannelData;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridgeKt;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfoKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16pc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20936516pc extends BaseMonitor {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIZILJ(JSONObject jSONObject) throws JSONException {
        long channelId;
        C20991216yR c20991216yRLJLJLJ;
        C0PA4 c0pa4;
        MutableLiveData mutableLiveDataCg;
        AbstractC20956016sl abstractC20956016sl;
        InterfaceC20938316pu interfaceC20938316puLIZIZ = C20936616pd.LIZIZ();
        if (interfaceC20938316puLIZIZ != null) {
            channelId = interfaceC20938316puLIZIZ.getChannelId();
        } else {
            channelId = 0;
        }
        BaseMonitor.LJIILIIL(jSONObject, "channel_id", channelId);
        InterfaceC20920216mz interfaceC20920216mzLIZ = C20936616pd.LIZ();
        if (interfaceC20920216mzLIZ != null && (mutableLiveDataCg = interfaceC20920216mzLIZ.Cg()) != null && (abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue()) != null) {
            BaseMonitor.LJIILJJIL(jSONObject, "connect_state", abstractC20956016sl.toString());
        }
        IRoom room = ((C17O1) C658270Pl8.LIZ(C17O1.class)).getRoom();
        if (room != null) {
            BaseMonitor.LJIILJJIL(jSONObject, "room_id", room.getIdStr());
            BaseMonitor.LJIILJJIL(jSONObject, "anchor_id", room.getAnchorId());
        }
        InterfaceC20862716di interfaceC20862716diLIZJ = C20936616pd.LIZJ();
        if (interfaceC20862716diLIZJ != null && (c20991216yRLJLJLJ = interfaceC20862716diLIZJ.LJLJLJ()) != null) {
            BaseMonitor.LJIILJJIL(jSONObject, "rtc_users", c20991216yRLJLJLJ.LJJIFFI().toString());
            if (!c20991216yRLJLJLJ.LJJ().isEmpty()) {
                List<C20993716yq> listLJJ = c20991216yRLJLJLJ.LJJ();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJ, 10));
                for (C20993716yq c20993716yq : listLJJ) {
                    Object obj = c20993716yq.LIZ;
                    String roomId = null;
                    if (obj instanceof InterfaceC406280Fpf) {
                        if (!(obj instanceof C0PA4)) {
                            obj = null;
                        }
                        c0pa4 = (C0PA4) obj;
                    } else {
                        Object objLJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJ(Reflection.getOrCreateKotlinClass(C0PA4.class), c20993716yq.LIZIZ);
                        if (!(objLJ instanceof C0PA4)) {
                            objLJ = null;
                        }
                        c0pa4 = (C0PA4) objLJ;
                    }
                    if (c0pa4 != null) {
                        roomId = c0pa4.getRoomId();
                    }
                    arrayList.add(roomId);
                }
                BaseMonitor.LJIILJJIL(jSONObject, "forward_rooms", arrayList.toString());
            }
        }
    }

    public static void LJIJ(long j, String reqSrc, String str, long j2, IMultiChannelData iMultiChannelData, Throwable th, int i) throws JSONException {
        String simpleString;
        String strSimpleString;
        IMultiChannelInfoBridge multiChannel;
        IMultiChannelInfoBridge multiChannel2;
        InterfaceC20862716di interfaceC20862716diLIZJ;
        C20991216yR c20991216yRLJLJLJ;
        List listSorted;
        Set<Long> setKeySet;
        C0PA4 c0pa4;
        String roomId;
        int errorCode;
        ApiServerException apiServerException;
        String errorMsg;
        ApiException apiException;
        IPreRtcInfo preRtcInfo;
        IMultiChannelInfoBridge multiChannel3;
        Throwable th2 = th;
        if ((i & 16) != 0) {
            iMultiChannelData = null;
        }
        if ((i & 32) != 0) {
            th2 = null;
        }
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        if (!C20936616pd.LJFF().LIZ("linkmic/get_cross_room_rtc_info/")) {
            JSONObject jSONObject = new JSONObject();
            LiveTracingMonitorKt.EventModule eventModule = LiveTracingMonitorKt.EventModule.MULTI_LINKER;
            BaseMonitor.LJIILIIL(jSONObject, "duration", j2);
            BaseMonitor.LJIILIIL(jSONObject, "req_channel_id", j);
            BaseMonitor.LJIILJJIL(jSONObject, "req_src", reqSrc);
            BaseMonitor.LJIILJJIL(jSONObject, "error_msg", str);
            if (iMultiChannelData != null && (multiChannel3 = iMultiChannelData.getMultiChannel()) != null) {
                simpleString = IMultiChannelInfoBridgeKt.toSimpleString(multiChannel3);
            } else {
                simpleString = null;
            }
            BaseMonitor.LJIILJJIL(jSONObject, "resp_multi_channel_info", simpleString);
            if (iMultiChannelData != null && (preRtcInfo = iMultiChannelData.getPreRtcInfo()) != null) {
                strSimpleString = IPreRtcInfoKt.simpleString(preRtcInfo);
            } else {
                strSimpleString = null;
            }
            BaseMonitor.LJIILJJIL(jSONObject, "resp_pre_rtc_info", strSimpleString);
            LJIIZILJ(jSONObject);
            String str2 = "";
            if (th2 != null) {
                HashMap map = new HashMap();
                map.put("server_api_name", "linkmic/get_cross_room_rtc_info/");
                map.put("android_event_key", "get_cross_room_rtc_info_failed");
                BaseMonitor.LJIILJJIL(jSONObject, "exception_info", th2.toString());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get_cross_room_rtc_info_failed");
                sb.append(": ");
                sb.append(jSONObject);
                C21223317um.LIZJ(4, "ttlive_anchor_link_multi_channel", StringBuilderCache.release(sb), null);
                boolean z = th2 instanceof ApiServerException;
                if (z && (apiException = (ApiException) th2) != null) {
                    errorCode = apiException.getErrorCode();
                } else {
                    errorCode = -1;
                }
                if (z && (apiServerException = (ApiServerException) th2) != null && (errorMsg = apiServerException.getErrorMsg()) != null) {
                    str2 = errorMsg;
                }
                C20936616pd.LJFF().LJ("get_cross_room_rtc_info_failed", eventModule, errorCode, str2, map, jSONObject);
                return;
            }
            HashMap map2 = new HashMap();
            map2.put("server_api_name", "linkmic/get_cross_room_rtc_info/");
            map2.put("android_event_key", "get_cross_room_rtc_info_success");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("get_cross_room_rtc_info_success");
            sb2.append(": ");
            sb2.append(jSONObject);
            C21223317um.LJ("ttlive_anchor_link_multi_channel", StringBuilderCache.release(sb2), null);
            C20936616pd.LJFF().LJ("get_cross_room_rtc_info_success", eventModule, jSONObject.optInt("error_code"), jSONObject.optString("error_msg"), map2, jSONObject);
            if (iMultiChannelData == null || (multiChannel = iMultiChannelData.getMultiChannel()) == null || !multiChannel.getUseMultiChannel() || (multiChannel2 = iMultiChannelData.getMultiChannel()) == null || (interfaceC20862716diLIZJ = C20936616pd.LIZJ()) == null || (c20991216yRLJLJLJ = interfaceC20862716diLIZJ.LJLJLJ()) == null) {
                return;
            }
            List<C20993716yq> listLJJ = c20991216yRLJLJLJ.LJJ();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJ, 10));
            for (C20993716yq c20993716yq : listLJJ) {
                Object obj = c20993716yq.LIZ;
                if (obj instanceof InterfaceC406280Fpf) {
                    if (!(obj instanceof C0PA4)) {
                        obj = null;
                    }
                    c0pa4 = (C0PA4) obj;
                } else {
                    Object objLJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJ(Reflection.getOrCreateKotlinClass(C0PA4.class), c20993716yq.LIZIZ);
                    if (!(objLJ instanceof C0PA4)) {
                        objLJ = null;
                    }
                    c0pa4 = (C0PA4) objLJ;
                }
                if (c0pa4 == null || (roomId = c0pa4.getRoomId()) == null) {
                    roomId = "";
                }
                arrayList.add(roomId);
            }
            List listSorted2 = CollectionsKt___CollectionsKt.sorted(arrayList);
            Map<Long, String> channelMap = multiChannel2.getChannelMap();
            if (channelMap != null && (setKeySet = channelMap.keySet()) != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setKeySet, 10));
                Iterator<T> it = setKeySet.iterator();
                while (it.hasNext()) {
                    arrayList2.add(String.valueOf(((Number) it.next()).longValue()));
                }
                listSorted = CollectionsKt___CollectionsKt.sorted(arrayList2);
            } else {
                listSorted = null;
            }
            if (!Intrinsics.areEqual(listSorted2, listSorted)) {
                JSONObject jSONObject2 = new JSONObject();
                BaseMonitor.LJIILJJIL(jSONObject2, "req_src", reqSrc);
                BaseMonitor.LJIILJJIL(jSONObject2, "error_msg", str);
                BaseMonitor.LJIILJJIL(jSONObject2, "new_forward", String.valueOf(listSorted));
                LJIIZILJ(jSONObject2);
                LiveTracingMonitorKt.EventModule eventModule2 = LiveTracingMonitorKt.EventModule.MULTI_LINKER;
                HashMap map3 = new HashMap();
                map3.put("android_event_key", "forward_list_corrected");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("forward_list_corrected");
                sb3.append(": ");
                sb3.append(jSONObject2);
                C21223317um.LJ("ttlive_anchor_link_multi_channel", StringBuilderCache.release(sb3), null);
                C20936616pd.LJFF().LJ("forward_list_corrected", eventModule2, jSONObject2.optInt("error_code"), jSONObject2.optString("error_msg"), map3, jSONObject2);
                return;
            }
            C21223317um.LIZLLL("ttlive_anchor_link_multi_channel", "forwardList is consistent with local data");
        }
    }
}
