package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.LIVE_PREVIEW_MERGE_CONFIG;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.service.ICurrentInteractionUiAction;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05wY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1557505wY implements ICurrentInteractionUiAction {
    public static final C1557505wY LIZ = new C1557505wY();
    public static String LIZIZ;
    public static InterfaceC1558005wd LIZJ;
    public static boolean LIZLLL;
    public static String LJ;
    public static Boolean LJFF;
    public static String LJI;
    public static Boolean LJII;
    public static String LJIIIIZZ;
    public static String LJIIIZ;

    static {
        Boolean bool = Boolean.FALSE;
        LJFF = bool;
        LJI = "";
        LJII = bool;
    }

    public static void LIZ() {
        LIZIZ = null;
        Boolean bool = Boolean.FALSE;
        LJFF = bool;
        LJI = "";
        LJII = bool;
        LJIIIZ = null;
        LJIIIIZZ = null;
        LIZJ = null;
        LIZLLL = false;
        LJ = null;
        ALogger.i("MergeInteractionUi", "forceOnDestroy");
    }

    @Override // com.bytedance.android.livesdkapi.service.ICurrentInteractionUiAction
    public final void showInteractionAndEnterRoom(String str) {
        InterfaceC1558005wd interfaceC1558005wd;
        Boolean bool = LJII;
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, bool2) && (interfaceC1558005wd = LIZJ) != null) {
            interfaceC1558005wd.t3();
            LJII = bool2;
            LIZIZ(str, LJIIIIZZ, LJIIIZ, "in_room");
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ICurrentInteractionUiAction
    public final void excActionBySetting(String str) {
        if (!Intrinsics.areEqual(LJII, Boolean.TRUE) && LIZJ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("excActionBySetting, roomId=");
            sb.append(str);
            ALogger.i("MergeInteractionUi", StringBuilderCache.release(sb));
            if (LIVE_PREVIEW_MERGE_CONFIG.INSTANCE.getValue().LIZIZ()) {
                LIZIZ(str, LJIIIIZZ, LJIIIZ, "out_room");
                RxBus.LIZJ().LIZ(new LiveEvent(72));
            } else {
                showInteractionAndEnterRoom(str);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ICurrentInteractionUiAction
    public final void showInteractionMask(String str) {
        boolean z;
        if (Intrinsics.areEqual(LJFF, Boolean.TRUE) && LIZJ != null && Intrinsics.areEqual(str, LIZIZ) && Intrinsics.areEqual(LJII, Boolean.FALSE)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float fLIZ = LIVE_PREVIEW_MERGE_CONFIG.INSTANCE.getValue().LIZ();
            InterfaceC1558005wd interfaceC1558005wd = LIZJ;
            if (interfaceC1558005wd != null) {
                interfaceC1558005wd.ie(fLIZ);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showInteractionAlpha, showRoomId=");
            sb.append(str);
            sb.append(", alpha=");
            sb.append(fLIZ);
            ALogger.i("MergeInteractionUi", StringBuilderCache.release(sb));
            return;
        }
        LIZLLL = true;
        LJ = str;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("showInteractionAlpha, isWaitingShowRoomId=");
        sb2.append(LJ);
        ALogger.i("MergeInteractionUi", StringBuilderCache.release(sb2));
    }

    public static void LIZIZ(String str, String str2, String str3, String str4) {
        Map<String, String> map;
        String strValueOf;
        String strValueOf2;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        HashMap map2 = new HashMap();
        if (filter != null && (map = filter.getMap()) != null) {
            String strValueOf3 = "";
            if (!map.containsKey("enter_from_merge")) {
                strValueOf = "";
            } else {
                strValueOf = String.valueOf(filter.getMap().get("enter_from_merge"));
            }
            if (!map.containsKey("enter_method")) {
                strValueOf2 = "";
            } else {
                strValueOf2 = String.valueOf(filter.getMap().get("enter_method"));
            }
            if (map.containsKey("action_type")) {
                strValueOf3 = String.valueOf(filter.getMap().get("action_type"));
            }
            map2.put("enter_from_merge", strValueOf);
            if (str != null) {
                map2.put("room_id", str);
            }
            map2.put("enter_method", strValueOf2);
            map2.put("action_type", strValueOf3);
            if (str2 != null) {
                map2.put("anchor_id", str2);
            }
            if (str3 != null) {
                map2.put("user_id", str3);
            }
            map2.put("quit_type", str4);
            C2359291HGy.LIZLLL().sendLog("livesdk_live_quit", map2, C274780Aj3.class, IRoom.class);
        }
    }

    public final void LIZJ(String str, String str2, String str3, String str4, InterfaceC1558005wd interfaceC1558005wd) {
        LJFF = Boolean.TRUE;
        LJI = str;
        LIZIZ = str2;
        LJIIIIZZ = str3;
        LJIIIZ = str4;
        LIZJ = interfaceC1558005wd;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateCurrentInteractionRoomId, isFromMergePreview=");
        sb.append(LJFF);
        sb.append(", bussinessKey=");
        sb.append(LJI);
        sb.append(", isWaitingShowHandler=");
        sb.append(LIZLLL);
        ALogger.i("MergeInteractionUi", StringBuilderCache.release(sb));
        if (LIZLLL) {
            showInteractionMask(LJ);
            LIZLLL = false;
        }
    }
}
