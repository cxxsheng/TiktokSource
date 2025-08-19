package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0siM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641710siM {
    public static final C1641710siM LIZ = new C1641710siM();

    public static void LIZJ(final String str, final Map map) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AnchorInteractGiftLogUtils_sendPanelLog");
        transmitHandler.post(new Runnable() { // from class: X.0sXN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str2 = str;
                Map<String, String> map2 = map;
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map2);
                C20936016pX c20936016pX = new C20936016pX();
                c20936016pX.LIZIZ(LogCommon.LIVE_SHARE_LOG);
                c20936016pX.LIZIZ(LogCommon.ROOM);
                c20936016pX.LIZIZ(LogCommon.RECOMMEND_SOURCE_LOG);
                C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
                new C20924216nd(c1611370rvQYP0);
                ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL(str2, c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        });
    }

    public static void LIZLLL(final String str, final Map map) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AnchorInteractGiftLogUtils_sendPanelLogFilterNotRoom");
        transmitHandler.post(new Runnable() { // from class: X.0sXO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str2 = str;
                Map<String, String> map2 = map;
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map2);
                C20936016pX c20936016pX = new C20936016pX();
                c20936016pX.LIZIZ(LogCommon.LIVE_SHARE_LOG);
                c20936016pX.LIZIZ(LogCommon.RECOMMEND_SOURCE_LOG);
                C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
                new C20924216nd(c1611370rvQYP0);
                ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL(str2, c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        });
    }

    public static void LIZ(int i, int i2, String request_page, String clickType) {
        String str;
        IRoom room;
        Intrinsics.checkNotNullParameter(request_page, "request_page");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (i2 == 1) {
            str = "live_take_page";
        } else {
            str = "live";
        }
        linkedHashMap.put("event_page", str);
        linkedHashMap.put("gift_cnt", String.valueOf(i));
        linkedHashMap.put("request_page", request_page);
        linkedHashMap.put("click_type", clickType);
        InterfaceC1642330sjM interfaceC1642330sjMLJIIIZ = GiftUtilsKt.LJIIIZ();
        if (interfaceC1642330sjMLJIIIZ != null && (room = interfaceC1642330sjMLJIIIZ.k6()) != null) {
            linkedHashMap.put("anchor_id", room.getAnchorId());
            linkedHashMap.put("room_id", String.valueOf(room.getRoomId()));
            LIZ.getClass();
            LIZJ("livesdk_interactive_gift_panel_click", linkedHashMap);
            return;
        }
        linkedHashMap.put("live_type", "video_live");
        linkedHashMap.put("anchor_id", ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId());
        LIZ.getClass();
        LIZLLL("livesdk_interactive_gift_panel_click", linkedHashMap);
    }

    public static void LIZIZ(int i, int i2, long j, String request_page) {
        String str;
        IRoom room;
        Intrinsics.checkNotNullParameter(request_page, "request_page");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i3 = (i2 / 4) + 1;
        int i4 = (i2 % 4) + 1;
        if (i == 1) {
            str = "live_take_page";
        } else {
            str = "live";
        }
        linkedHashMap.put("event_page", str);
        linkedHashMap.put("request_page", request_page);
        linkedHashMap.put("gift_id", String.valueOf(j));
        linkedHashMap.put("row_location", String.valueOf(i3));
        linkedHashMap.put("column_location", String.valueOf(i4));
        InterfaceC1642330sjM interfaceC1642330sjMLJIIIZ = GiftUtilsKt.LJIIIZ();
        if (interfaceC1642330sjMLJIIIZ != null && (room = interfaceC1642330sjMLJIIIZ.k6()) != null) {
            linkedHashMap.put("anchor_id", room.getAnchorId());
            linkedHashMap.put("room_id", String.valueOf(room.getRoomId()));
            LIZ.getClass();
            LIZJ("livesdk_interactive_gift_panel_gift_remove_click", linkedHashMap);
            return;
        }
        linkedHashMap.put("live_type", "video_live");
        linkedHashMap.put("anchor_id", ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId());
        LIZ.getClass();
        LIZLLL("livesdk_interactive_gift_panel_gift_remove_click", linkedHashMap);
    }
}
