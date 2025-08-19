package X;

import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CIL, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CIL {
    public static final boolean LIZ;

    static {
        IKtvService iKtvService = (IKtvService) ServiceManager.LJIIJ(IKtvService.class);
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        LIZ = iKtvService.isUserSelectMusic(currentUserIdStr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ() {
        /*
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            boolean r0 = X.C0CIL.LIZ
            if (r0 == 0) goto L4a
            java.lang.String r1 = "1"
        Lb:
            java.lang.String r0 = "is_song_order"
            r5.put(r0, r1)
            X.0C7H r0 = X.C0C7H.LJIIJ()
            T r1 = r0.LIZIZ
            java.lang.Integer r1 = (java.lang.Integer) r1
            r4 = 1
            r2 = 2
            if (r1 == 0) goto L47
            int r0 = r1.intValue()
            if (r0 != r2) goto L3e
            java.lang.String r1 = "link"
        L24:
            java.lang.String r0 = "link_status"
            r5.put(r0, r1)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r3 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r1 = 0
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
            r2[r1] = r0
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            r2[r4] = r0
            java.lang.String r0 = "livesdk_audience_apply_reserve_cancel"
            r3.sendLog(r0, r5, r2)
            return
        L3e:
            int r0 = r1.intValue()
            if (r0 != r4) goto L47
            java.lang.String r1 = "apply"
            goto L24
        L47:
            java.lang.String r1 = "other"
            goto L24
        L4a:
            java.lang.String r1 = "0"
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CIL.LJ():void");
    }

    public static void LIZ(String clickButton, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(clickButton, "clickButton");
        HashMap map = new HashMap();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_auto_confirm", str);
        map.put("trigger_scene", "connection");
        map.put("click_button", clickButton);
        MiddlewareLiveLogger.inst().sendLog("livesdk_mini_window_popup_click", map, IRoom.class, C274780Aj3.class);
    }

    public static void LIZIZ(int i, int i2, String functionType, HashMap map) {
        String str;
        Intrinsics.checkNotNullParameter(functionType, "functionType");
        HashMap map2 = new HashMap();
        if (LIZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map2.put("is_song_order", str);
        map2.put("trigger_scene", "connection");
        map2.put("windows_type", "in");
        map2.put("initial_page", MiPushMessage.KEY_CONTENT);
        if (C0Q6W.LJLJLLL()) {
            map2.put("function_type", functionType);
            map2.put("function_type2", functionType);
        } else {
            TalkRoomLogUtils.LJLIIL(Integer.valueOf(i), Integer.valueOf(i2), map2);
        }
        map2.putAll(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_mini_window_close", map2, IRoom.class, C274780Aj3.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(int r6, int r7, java.lang.String r8, java.util.HashMap r9) {
        /*
            java.lang.String r0 = "functionType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            boolean r0 = X.C0CIL.LIZ
            if (r0 == 0) goto L83
            java.lang.String r1 = "1"
        L10:
            java.lang.String r0 = "is_song_order"
            r4.put(r0, r1)
            X.0C7H r0 = X.C0C7H.LJIIJ()
            T r1 = r0.LIZIZ
            java.lang.Integer r1 = (java.lang.Integer) r1
            r5 = 1
            r2 = 2
            if (r1 == 0) goto L80
            int r0 = r1.intValue()
            if (r0 != r2) goto L77
            java.lang.String r1 = "link"
        L29:
            java.lang.String r0 = "link_status"
            r4.put(r0, r1)
            java.lang.String r1 = "trigger_scene"
            java.lang.String r0 = "connection"
            r4.put(r1, r0)
            java.lang.String r1 = "windows_type"
            java.lang.String r0 = "in"
            r4.put(r1, r0)
            java.lang.String r1 = "initial_page"
            java.lang.String r0 = "content"
            r4.put(r1, r0)
            boolean r0 = X.C0Q6W.LJLJLLL()
            if (r0 == 0) goto L6b
            java.lang.String r0 = "function_type"
            r4.put(r0, r8)
            java.lang.String r0 = "function_type2"
            r4.put(r0, r8)
        L53:
            r4.putAll(r9)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r3 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r1 = 0
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
            r2[r1] = r0
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            r2[r5] = r0
            java.lang.String r0 = "livesdk_mini_window_live_play"
            r3.sendLog(r0, r4, r2)
            return
        L6b:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJLIIL(r1, r0, r4)
            goto L53
        L77:
            int r0 = r1.intValue()
            if (r0 != r5) goto L80
            java.lang.String r1 = "apply"
            goto L29
        L80:
            java.lang.String r1 = "other"
            goto L29
        L83:
            java.lang.String r1 = "0"
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CIL.LIZLLL(int, int, java.lang.String, java.util.HashMap):void");
    }

    public static void LIZJ(int i, int i2, long j, String functionType, HashMap map) {
        String str;
        Intrinsics.checkNotNullParameter(functionType, "functionType");
        HashMap map2 = new HashMap();
        if (LIZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map2.put("is_song_order", str);
        map2.put("trigger_scene", "connection");
        map2.put("windows_type", "in");
        map2.put("initial_page", MiPushMessage.KEY_CONTENT);
        map2.put("duration", String.valueOf(j));
        if (C0Q6W.LJLJLLL()) {
            map2.put("function_type", functionType);
            map2.put("function_type2", functionType);
        } else {
            TalkRoomLogUtils.LJLIIL(Integer.valueOf(i), Integer.valueOf(i2), map2);
        }
        map2.putAll(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_mini_window_live_duration", map2, IRoom.class, C274780Aj3.class);
    }

    public static void LJFF(int i, int i2, String functionType, String returnMethod, HashMap map) {
        String str;
        Intrinsics.checkNotNullParameter(functionType, "functionType");
        Intrinsics.checkNotNullParameter(returnMethod, "returnMethod");
        HashMap map2 = new HashMap();
        if (LIZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map2.put("is_song_order", str);
        map2.put("return_method", returnMethod);
        map2.put("trigger_scene", "connection");
        map2.put("windows_type", "in");
        map2.put("initial_page", MiPushMessage.KEY_CONTENT);
        if (C0Q6W.LJLJLLL()) {
            map2.put("function_type", functionType);
            map2.put("function_type2", functionType);
        } else {
            TalkRoomLogUtils.LJLIIL(Integer.valueOf(i), Integer.valueOf(i2), map2);
        }
        map2.putAll(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_mini_window_return_full", map2, IRoom.class, C274780Aj3.class);
    }
}
