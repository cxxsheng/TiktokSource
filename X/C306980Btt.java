package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Btt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C306980Btt {
    public final Map<Integer, Long> LIZ = new LinkedHashMap();
    public boolean LIZIZ = C0C7H.LJIIJ().LJIIL();
    public final C306990Btu LIZJ = new InterfaceC1698806eF() { // from class: X.0Btu
        @Override // X.InterfaceC1698806eF
        public final void onChanged(Object obj) {
            if (!C307660Buz.LIZLLL()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("linkPlayerState onChanged: ");
                sb.append(obj);
                ALogger.i("DynamicBizLogHelper", StringBuilderCache.release(sb));
                if (!this.a.LIZIZ && C0C7H.LJIIJ().LJIIL()) {
                    C306980Btt c306980Btt = this.a;
                    c306980Btt.LIZIZ = true;
                    ALogger.i("DynamicBizLogHelper", "onStartMultiLink");
                    if (!c306980Btt.LIZ.isEmpty()) {
                        c306980Btt.LIZIZ(null);
                    }
                }
                if (this.a.LIZIZ && !C0C7H.LJIIJ().LJIIL()) {
                    C306980Btt c306980Btt2 = this.a;
                    c306980Btt2.LIZIZ = false;
                    ALogger.i("DynamicBizLogHelper", "onStartMultiLink");
                    if (!c306980Btt2.LIZ.isEmpty()) {
                        c306980Btt2.LIZJ(null);
                    }
                }
            }
        }
    };

    public final void LIZ(Integer num) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logAudiencePlaymodeRoomWatchDuration, playModes: ");
        sb.append(((LinkedHashMap) this.LIZ).keySet());
        ALogger.i("DynamicBizLogHelper", StringBuilderCache.release(sb));
        HashMap map = new HashMap();
        C308540BwP.LIZIZ(map, true);
        if (num != null) {
            Long l = (Long) ((LinkedHashMap) this.LIZ).get(num);
            if (l != null) {
                long jLongValue = l.longValue();
                map.put("play_mode", C297540Bef.LJIIIZ(num.intValue()));
                map.put("duration", String.valueOf((System.currentTimeMillis() - jLongValue) / 1000));
                MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_watch_duration", map, IRoom.class, C274780Aj3.class);
                return;
            }
            return;
        }
        Set setKeySet = ((LinkedHashMap) this.LIZ).keySet();
        if (setKeySet == null) {
            return;
        }
        for (Object obj : setKeySet) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            int iIntValue = ((Number) obj).intValue();
            map.put("play_mode", C297540Bef.LJIIIZ(iIntValue));
            Long l2 = (Long) ((LinkedHashMap) this.LIZ).get(Integer.valueOf(iIntValue));
            if (l2 != null) {
                map.put("duration", String.valueOf((System.currentTimeMillis() - l2.longValue()) / 1000));
                MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_watch_duration", map, IRoom.class, C274780Aj3.class);
            }
        }
    }

    public final void LIZIZ(Integer num) {
        boolean z;
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ;
        C310440BzT value;
        InterfaceC1162204Zt<Set<Integer>> interfaceC1162204ZtBl1;
        Set<Integer> value2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logAudiencePlaymodeRoomlink, playModes: ");
        sb.append(((LinkedHashMap) this.LIZ).keySet());
        ALogger.i("DynamicBizLogHelper", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LLFF(linkedHashMap);
        if (LinkPanelUtilKt.LIZJ() != 16 || ((interfaceC1702406epLJIJ = C309360Bxj.LJFF().LJIJ()) != null && (value = interfaceC1702406epLJIJ.getValue()) != null && (interfaceC1162204ZtBl1 = value.bl1()) != null && (value2 = interfaceC1162204ZtBl1.getValue()) != null && value2.contains(16))) {
            z = false;
        } else {
            z = true;
        }
        if (num != null) {
            if (z) {
                linkedHashMap.put("play_mode", "link_room");
            } else {
                linkedHashMap.put("play_mode", C297540Bef.LJIIIZ(num.intValue()));
            }
            MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_link", linkedHashMap, IRoom.class, C274780Aj3.class);
            return;
        }
        if (z) {
            linkedHashMap.put("play_mode", "link_room");
            MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_link", linkedHashMap, IRoom.class, C274780Aj3.class);
            return;
        }
        Set setKeySet = ((LinkedHashMap) this.LIZ).keySet();
        if (setKeySet == null) {
            return;
        }
        for (Object obj : setKeySet) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            linkedHashMap.put("play_mode", C297540Bef.LJIIIZ(((Number) obj).intValue()));
            MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_link", linkedHashMap, IRoom.class, C274780Aj3.class);
        }
    }

    public final void LIZJ(Integer num) {
        boolean z;
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ;
        C310440BzT value;
        InterfaceC1162204Zt<Set<Integer>> interfaceC1162204ZtBl1;
        Set<Integer> value2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logAudiencePlaymodeRoomlinkDuration, playModes: ");
        sb.append(((LinkedHashMap) this.LIZ).keySet());
        ALogger.i("DynamicBizLogHelper", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LLFF(linkedHashMap);
        if (LinkPanelUtilKt.LIZJ() != 16 || ((interfaceC1702406epLJIJ = C309360Bxj.LJFF().LJIJ()) != null && (value = interfaceC1702406epLJIJ.getValue()) != null && (interfaceC1162204ZtBl1 = value.bl1()) != null && (value2 = interfaceC1162204ZtBl1.getValue()) != null && value2.contains(16))) {
            z = false;
        } else {
            z = true;
        }
        if (num != null) {
            if (z) {
                linkedHashMap.put("play_mode", "link_room");
            } else {
                linkedHashMap.put("play_mode", C297540Bef.LJIIIZ(num.intValue()));
            }
            MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_link_duration", linkedHashMap, IRoom.class, C274780Aj3.class);
            return;
        }
        if (z) {
            linkedHashMap.put("play_mode", "link_room");
            MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_link_duration", linkedHashMap, IRoom.class, C274780Aj3.class);
            return;
        }
        Set setKeySet = ((LinkedHashMap) this.LIZ).keySet();
        if (setKeySet == null) {
            return;
        }
        for (Object obj : setKeySet) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            linkedHashMap.put("play_mode", C297540Bef.LJIIIZ(((Number) obj).intValue()));
            MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_link_duration", linkedHashMap, IRoom.class, C274780Aj3.class);
        }
    }
}
