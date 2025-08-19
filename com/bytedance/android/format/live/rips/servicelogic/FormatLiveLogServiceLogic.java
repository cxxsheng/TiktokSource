package com.bytedance.android.format.live.rips.servicelogic;

import X.C21287318Ce;
import X.C2277911Dz8;
import X.C2277931DzA;
import X.C2277981DzF;
import X.C2278361Dzr;
import X.C2359291HGy;
import X.C928610aAC;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC1728110uxi;
import com.bytedance.android.format.live.model.FormatLiveMonitorData;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.utils.FormatUtil;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class FormatLiveLogServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final Boolean c;
    public final ReadOnlyProperty d;
    public final C928610aAC e;

    public final FormatLiveServiceLogic LJIILLIIL() {
        return (FormatLiveServiceLogic) this.d.getValue(this, f[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveLogServiceLogic.class, "formatLiveServiceLogic", "getFormatLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveLogServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = C21287318Ce.LIZ.getValue();
        this.d = getInjectionAware().LJIIIZ(this, FormatLiveServiceLogic.class, null);
        this.e = C928610aAC.LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(java.util.Map<java.lang.String, java.lang.String> r5) {
        /*
            r4 = this;
            com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic r0 = r4.LJIILLIIL()
            X.1DzA r0 = r0.c
            r3 = 0
            if (r0 == 0) goto L6b
            X.06eo r0 = r0.Ll1()
            if (r0 == 0) goto L6b
            java.lang.Object r2 = r0.getValue()
            X.1Dz8 r2 = (X.C2277911Dz8) r2
            if (r2 == 0) goto L6c
            long r0 = r2.LIZJ
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L1d:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "enter_total_duration"
            r5.put(r0, r1)
            if (r2 == 0) goto L2c
            java.lang.String r1 = r2.LIZ
            if (r1 != 0) goto L2e
        L2c:
            java.lang.String r1 = ""
        L2e:
            java.lang.String r0 = "source"
            r5.put(r0, r1)
            if (r2 == 0) goto L69
            long r0 = r2.LJ
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L3b:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "client_duration"
            r5.put(r0, r1)
            if (r2 == 0) goto L67
            long r0 = r2.LJFF
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L4c:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "enter_request_duration"
            r5.put(r0, r1)
            if (r2 == 0) goto L5d
            long r0 = r2.LJI
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
        L5d:
            java.lang.String r1 = java.lang.String.valueOf(r3)
            java.lang.String r0 = "play_detail_request_duration"
            r5.put(r0, r1)
            return
        L67:
            r0 = r3
            goto L4c
        L69:
            r0 = r3
            goto L3b
        L6b:
            r2 = r3
        L6c:
            r0 = r3
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic.LJIJJLI(java.util.Map):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIJJ(Map<String, String> map) {
        Object value;
        String value2;
        String value3;
        String value4;
        String value5;
        Long lValueOf;
        String value6;
        String value7;
        Integer value8;
        Integer value9;
        Integer value10;
        Object value11;
        Long value12;
        String value13;
        Long value14;
        Long value15;
        String str;
        InterfaceC1162304Zu interfaceC1162304Zu;
        Map map2;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
        FormatLiveRoom value16;
        FormatLiveRoom.AvatarInfo avatarInfo;
        InterfaceC1702306eo<Integer> interfaceC1702306eoBl1;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtIl1;
        InterfaceC1162204Zt<String> interfaceC1162204ZtSl1;
        String value17;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtDl1;
        InterfaceC1162204Zt<String> interfaceC1162204ZtEl1;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtWl1;
        InterfaceC1702506eq interfaceC1702506eq;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtKl1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        InterfaceC1702406ep<Integer> interfaceC1702406epGl1;
        InterfaceC1702306eo<String> interfaceC1702306eoUl1;
        InterfaceC1162204Zt<String> interfaceC1162204ZtFl1;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl12;
        FormatLiveRoom value18;
        FormatLiveRoom.AvatarInfo avatarInfo2;
        InterfaceC1702306eo<String> interfaceC1702306eoJl1;
        InterfaceC1702306eo<String> interfaceC1702306eoZl1;
        InterfaceC1702306eo<String> interfaceC1702306eoNl1;
        InterfaceC1702306eo<String> interfaceC1702306eoMl1;
        InterfaceC1702506eq interfaceC1702506eq2;
        C2277931DzA c2277931DzA = LJIILLIIL().c;
        String str2 = "";
        if (c2277931DzA == null || (interfaceC1702506eq2 = (InterfaceC1702506eq) c2277931DzA.e.LIZ(c2277931DzA, C2277931DzA.L1[3])) == null || (value = interfaceC1702506eq2.getValue()) == null) {
            value = "";
        }
        map.put("avatar_live_session_id", value);
        if (c2277931DzA == null || (interfaceC1702306eoMl1 = c2277931DzA.ml1()) == null || (value2 = interfaceC1702306eoMl1.getValue()) == null) {
            value2 = "";
        }
        map.put("enter_from", value2);
        if (c2277931DzA == null || (interfaceC1702306eoNl1 = c2277931DzA.nl1()) == null || (value3 = interfaceC1702306eoNl1.getValue()) == null) {
            value3 = "";
        }
        map.put("enter_method", value3);
        if (c2277931DzA == null || (interfaceC1702306eoZl1 = c2277931DzA.zl1()) == null || (value4 = interfaceC1702306eoZl1.getValue()) == null) {
            value4 = "";
        }
        map.put("play_id", value4);
        if (c2277931DzA == null || (interfaceC1702306eoJl1 = c2277931DzA.jl1()) == null || (value5 = interfaceC1702306eoJl1.getValue()) == null) {
            value5 = "";
        }
        map.put("request_id", value5);
        Integer value19 = null;
        if (c2277931DzA != null && (interfaceC1162704ZyPl12 = c2277931DzA.pl1()) != null && (value18 = interfaceC1162704ZyPl12.getValue()) != null && (avatarInfo2 = value18.getAvatarInfo()) != null) {
            lValueOf = Long.valueOf(avatarInfo2.getAvatarUid());
        } else {
            lValueOf = null;
        }
        map.put("format_owner_id", String.valueOf(lValueOf));
        if (c2277931DzA == null || (interfaceC1162204ZtFl1 = c2277931DzA.Fl1()) == null || (value6 = interfaceC1162204ZtFl1.getValue()) == null) {
            value6 = "";
        }
        map.put("room_id", value6);
        if (c2277931DzA == null || (interfaceC1702306eoUl1 = c2277931DzA.ul1()) == null || (value7 = interfaceC1702306eoUl1.getValue()) == null) {
            value7 = "";
        }
        map.put("item_id", value7);
        if (c2277931DzA != null && (interfaceC1702406epGl1 = c2277931DzA.Gl1()) != null) {
            value8 = interfaceC1702406epGl1.getValue();
        } else {
            value8 = null;
        }
        map.put("room_type", String.valueOf(value8));
        TransmitHandler transmitHandler = FormatUtil.LIZ;
        if (c2277931DzA != null && (interfaceC1162204ZtAl1 = c2277931DzA.Al1()) != null) {
            value9 = interfaceC1162204ZtAl1.getValue();
        } else {
            value9 = null;
        }
        map.put("play_type", FormatUtil.LJI(value9));
        C2277981DzF c2277981DzF = FormatLivePlayInfo.TaskType.Companion;
        if (c2277931DzA != null && (interfaceC1162204ZtKl1 = c2277931DzA.Kl1()) != null) {
            value10 = interfaceC1162204ZtKl1.getValue();
        } else {
            value10 = null;
        }
        c2277981DzF.getClass();
        map.put("task_type", C2277981DzF.LIZ(value10));
        if (c2277931DzA == null || (interfaceC1702506eq = (InterfaceC1702506eq) c2277931DzA.l.LIZ(c2277931DzA, C2277931DzA.L1[10])) == null || (value11 = interfaceC1702506eq.getValue()) == null) {
            value11 = "";
        }
        map.put("avatar_recmd_extra", value11);
        if (c2277931DzA != null && (interfaceC1162204ZtWl1 = c2277931DzA.wl1()) != null) {
            value12 = interfaceC1162204ZtWl1.getValue();
        } else {
            value12 = null;
        }
        map.put("room_size", String.valueOf(value12));
        if (c2277931DzA != null && (interfaceC1162204ZtEl1 = c2277931DzA.el1()) != null) {
            value13 = interfaceC1162204ZtEl1.getValue();
        } else {
            value13 = null;
        }
        map.put("slice_index", String.valueOf(C2278361Dzr.LJIIIIZZ(value13)));
        if (c2277931DzA != null && (interfaceC1162204ZtDl1 = c2277931DzA.Dl1()) != null) {
            value14 = interfaceC1162204ZtDl1.getValue();
        } else {
            value14 = null;
        }
        map.put("rec_index", String.valueOf(value14));
        if (c2277931DzA != null && (interfaceC1162204ZtSl1 = c2277931DzA.sl1()) != null && (value17 = interfaceC1162204ZtSl1.getValue()) != null) {
            str2 = value17;
        }
        map.put("inner_request_id", str2);
        if (c2277931DzA != null && (interfaceC1162204ZtIl1 = c2277931DzA.Il1()) != null) {
            value15 = interfaceC1162204ZtIl1.getValue();
        } else {
            value15 = null;
        }
        map.put("slice_item_id", String.valueOf(value15));
        if (c2277931DzA != null && (interfaceC1702306eoBl1 = c2277931DzA.Bl1()) != null) {
            value19 = interfaceC1702306eoBl1.getValue();
        }
        map.put("preview_type", String.valueOf(value19));
        if (c2277931DzA != null && (interfaceC1162704ZyPl1 = c2277931DzA.pl1()) != null && (value16 = interfaceC1162704ZyPl1.getValue()) != null && (avatarInfo = value16.getAvatarInfo()) != null && avatarInfo.isFormatOpened()) {
            str = "open";
        } else {
            str = "private";
        }
        map.put("avatar_status", str);
        if (c2277931DzA != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c2277931DzA.A.LIZ(c2277931DzA, C2277931DzA.L1[25])) != null && (map2 = (Map) interfaceC1162304Zu.getValue()) != null) {
            map.putAll(map2);
        }
    }

    public final void LJIIZILJ(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (map == null) {
            map = new LinkedHashMap<>();
        }
        LJIJJ(map);
        C2359291HGy.LIZLLL().sendLogNoPrefix(eventName, map, new Object[0]);
    }

    public final void LJIJ(String eventName, Map<String, String> map) {
        InterfaceC1702306eo<C2277911Dz8> interfaceC1702306eoLl1;
        C2277911Dz8 value;
        Map<String, String> linkedHashMap = map;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C2277931DzA c2277931DzA = LJIILLIIL().c;
        if (c2277931DzA != null && (interfaceC1702306eoLl1 = c2277931DzA.Ll1()) != null && (value = interfaceC1702306eoLl1.getValue()) != null && value.LIZIZ && value.LJII.contains(eventName)) {
            return;
        }
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        LJIJJ(linkedHashMap);
        LJIJJLI(linkedHashMap);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, linkedHashMap, "com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic", "com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic", "logTech", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI(java.lang.String r5, java.util.Map<java.lang.String, java.lang.String> r6) {
        /*
            r4 = this;
            java.lang.String r0 = "eventName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r2 = r5.hashCode()
            r0 = 1014734276(0x3c7b9dc4, float:0.0153574385)
            r1 = 0
            java.lang.String r3 = ""
            if (r2 == r0) goto L37
            r0 = 1129394649(0x435131d9, float:209.19472)
            if (r2 == r0) goto L2c
            r0 = 1188507549(0x46d72f9d, float:27543.807)
            if (r2 != r0) goto L64
            java.lang.String r0 = "format_live_tech_request_common_success"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L64
            com.bytedance.android.format.live.model.FormatLiveMonitorData r0 = com.bytedance.android.format.live.model.FormatLiveMonitorData.API_REQUEST_SUCCESS
        L25:
            r4.LJIJ(r5, r6)
            r4.LJIL(r0, r6, r1, r3)
            return
        L2c:
            java.lang.String r0 = "format_live_tech_request_common"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L64
            com.bytedance.android.format.live.model.FormatLiveMonitorData r0 = com.bytedance.android.format.live.model.FormatLiveMonitorData.API_REQUEST
            goto L25
        L37:
            java.lang.String r0 = "format_live_tech_request_common_fail"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L64
            r2 = r6
            java.util.LinkedHashMap r2 = (java.util.LinkedHashMap) r2
            java.lang.String r0 = "error_code"
            java.lang.Object r0 = r2.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L56
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
            if (r0 == 0) goto L56
            int r1 = r0.intValue()
        L56:
            java.lang.String r0 = "error_message"
            java.lang.Object r0 = r2.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L61
            r3 = r0
        L61:
            com.bytedance.android.format.live.model.FormatLiveMonitorData r0 = com.bytedance.android.format.live.model.FormatLiveMonitorData.API_REQUEST_FAIL
            goto L25
        L64:
            com.bytedance.android.format.live.model.FormatLiveMonitorData r0 = com.bytedance.android.format.live.model.FormatLiveMonitorData.API_REQUEST
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic.LJIJI(java.lang.String, java.util.Map):void");
    }

    public final void LJIL(FormatLiveMonitorData traceData, Map<String, String> map, int i, String statusMsg) {
        Long lValueOf;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
        FormatLiveRoom value;
        FormatLiveRoom.RtcInfo rtcInfo;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl12;
        FormatLiveRoom value2;
        FormatLiveRoom.AvatarInfo avatarInfo;
        Intrinsics.checkNotNullParameter(traceData, "traceData");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        if (!this.c.booleanValue()) {
            return;
        }
        HashMap map2 = new HashMap();
        LJIJJ(map2);
        LJIJJLI(map2);
        if (map != null) {
            map2.putAll(map);
        }
        C928610aAC c928610aAC = this.e;
        String eventName = traceData.getEventName();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = FormatExtensionKtKt.toJSONObject(map2);
        C2277931DzA c2277931DzA = LJIILLIIL().c;
        String roomId = null;
        if (c2277931DzA != null && (interfaceC1162704ZyPl12 = c2277931DzA.pl1()) != null && (value2 = interfaceC1162704ZyPl12.getValue()) != null && (avatarInfo = value2.getAvatarInfo()) != null) {
            lValueOf = Long.valueOf(avatarInfo.getAvatarUid());
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        C2277931DzA c2277931DzA2 = LJIILLIIL().c;
        if (c2277931DzA2 != null && (interfaceC1162704ZyPl1 = c2277931DzA2.pl1()) != null && (value = interfaceC1162704ZyPl1.getValue()) != null && (rtcInfo = value.getRtcInfo()) != null) {
            roomId = rtcInfo.getRoomId();
        }
        String strValueOf2 = String.valueOf(roomId);
        c928610aAC.getClass();
        C928610aAC.LIZIZ(eventName, i, statusMsg, jSONObject, jSONObject2, jSONObject3, strValueOf, strValueOf2);
    }
}
