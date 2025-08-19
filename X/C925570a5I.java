package X;

import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0a5I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925570a5I {
    public static boolean LIZ;

    /* JADX WARN: Removed duplicated region for block: B:28:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap LIZ(com.bytedance.android.livesdkapi.depend.model.live.Room r7) {
        /*
            r0 = 4
            kotlin.Pair[] r3 = new kotlin.Pair[r0]
            com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData r0 = r7.paidLiveData
            r6 = 1
            r5 = 0
            if (r0 == 0) goto L67
            int r0 = r0.paidType
            if (r0 != r6) goto L67
            r0 = 1
        Le:
            java.lang.String r4 = "1"
            java.lang.String r2 = "0"
            if (r0 == 0) goto L65
            r1 = r4
        L15:
            java.lang.String r0 = "is_paidlive"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r3[r5] = r0
            boolean r0 = r7.isPaidSubscribeRoom()
            if (r0 == r6) goto L24
            r4 = r2
        L24:
            java.lang.String r0 = "is_member_live"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r4)
            r3[r6] = r0
            com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData r2 = r7.paidLiveData
            if (r2 == 0) goto L62
            int r1 = r2.viewRight
            r0 = 9
            if (r1 != r0) goto L5b
            java.lang.String r1 = "vmember"
        L38:
            java.lang.String r0 = "watch_paidlive_status"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 2
            r3[r0] = r1
            com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData r0 = r7.paidLiveData
            if (r0 == 0) goto L4b
            java.lang.String r1 = r0.getSubscribeRoomWatchStatus()
            if (r1 != 0) goto L4d
        L4b:
            java.lang.String r1 = ""
        L4d:
            java.lang.String r0 = "watch_member_live_status"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 3
            r3[r0] = r1
            java.util.HashMap r0 = kotlin.collections.MapsKt.hashMapOf(r3)
            return r0
        L5b:
            int r0 = r2.viewRight
            if (r0 != 0) goto L62
            java.lang.String r1 = "try"
            goto L38
        L62:
            java.lang.String r1 = "regular"
            goto L38
        L65:
            r1 = r2
            goto L15
        L67:
            r0 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C925570a5I.LIZ(com.bytedance.android.livesdkapi.depend.model.live.Room):java.util.HashMap");
    }

    public static void LIZJ(String str, HashMap map) {
        String str2;
        if (LIZ) {
            str2 = "dark";
        } else {
            str2 = "light";
        }
        map.put("vs_app_theme", str2);
        Lazy lazy = ServiceCache.LIZ;
        InterfaceC925580a5J interfaceC925580a5J = (InterfaceC925580a5J) ServiceCache.LIZIZ(InterfaceC925580a5J.class);
        if (interfaceC925580a5J != null) {
            interfaceC925580a5J.sendEvent(str, map);
        }
    }

    @JvmStatic
    public static final void LIZIZ(int i, int i2, long j, String str, boolean z) {
        String str2;
        HashMap map = new HashMap();
        map.put("pageCount", String.valueOf(i));
        if (z) {
            str2 = "success";
        } else {
            str2 = "fail";
        }
        map.put("load_result", str2);
        map.put("cost_time", String.valueOf(j));
        map.put("error_code", "");
        map.put("cursor", String.valueOf(i2));
        if (str == null) {
            str = "";
        }
        map.put(PushMessageHelper.ERROR_MESSAGE, str);
        LIZJ("vs_video_profile_loadmore_result", map);
    }
}
