package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yQz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1861580yQz {
    public static final C1861580yQz LIZ = new C1861580yQz();

    public static void LIZ(final String reason, final String requestTab, final String showType, final boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(requestTab, "requestTab");
        Intrinsics.checkNotNullParameter(showType, "showType");
        ImTask.callInBackground("GlobalPlaneMobUtils_mobMessageSkylightRequest", new Callable() { // from class: X.0bLn
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                linkedHashMap.put("is_skylight_show", str);
                linkedHashMap.put("skylight_not_show_reason", reason);
                linkedHashMap.put("request_tab", C1863320yTn.LIZIZ(requestTab));
                linkedHashMap.put("show_type", showType);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("message_skylight_request", linkedHashMap, "com.ss.android.ugc.aweme.im.utils.GlobalPlaneMobUtils", "com.ss.android.ugc.aweme.im.utils.GlobalPlaneMobUtils$mobMessageSkylightRequest$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        });
    }

    public final void LIZIZ(String enterFrom, String chatCellCnt, String closeType, String duration, String noticeList) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(chatCellCnt, "chatCellCnt");
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(noticeList, "noticeList");
        LIZJ(this, enterFrom, "close", chatCellCnt, noticeList, null, null, closeType, duration, null, 304);
    }

    public static void LIZJ(C1861580yQz c1861580yQz, final String enterFrom, final String eventType, final String chatCellCnt, final String noticeList, String str, String str2, String str3, String str4, String str5, int i) {
        final String duration = str4;
        final String closeType = str3;
        final String previousTab = str2;
        final String showType = str;
        final String skylightProcessDuration = "";
        if ((i & 16) != 0) {
            showType = "";
        }
        if ((i & 32) != 0) {
            previousTab = "";
        }
        if ((i & 64) != 0) {
            closeType = "";
        }
        if ((i & 128) != 0) {
            duration = "";
        }
        if ((i & 256) == 0) {
            skylightProcessDuration = str5;
        }
        c1861580yQz.getClass();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(chatCellCnt, "chatCellCnt");
        Intrinsics.checkNotNullParameter(noticeList, "noticeList");
        Intrinsics.checkNotNullParameter(showType, "showType");
        Intrinsics.checkNotNullParameter(previousTab, "previousTab");
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(skylightProcessDuration, "skylightProcessDuration");
        ImTask.callInBackground("GlobalPlaneMobUtils_mobTopWindowEvent", new Callable() { // from class: X.0yUV
            @Override // java.util.concurrent.Callable
            public final Object call() {
                new C1854550yFe();
                String strLIZIZ = C1863320yTn.LIZIZ(enterFrom);
                String str6 = eventType;
                String str7 = showType;
                String str8 = previousTab;
                String str9 = closeType;
                String str10 = chatCellCnt;
                C1863750yUU c1863750yUU = new C1863750yUU(strLIZIZ, str6, str7, str8, str9, str10, str10, noticeList, duration, skylightProcessDuration);
                HashMap map = new HashMap();
                map.put("enter_from", c1863750yUU.LIZ);
                map.put("event_type", c1863750yUU.LIZIZ);
                if (!TextUtils.isEmpty(c1863750yUU.LIZJ)) {
                    map.put("show_type", c1863750yUU.LIZJ);
                }
                if (!TextUtils.isEmpty(c1863750yUU.LIZLLL)) {
                    map.put("previous_tab", c1863750yUU.LIZLLL);
                }
                if (!TextUtils.isEmpty(c1863750yUU.LJ)) {
                    map.put("close_type", c1863750yUU.LJ);
                }
                map.put("chat_cell_cnt", c1863750yUU.LJFF);
                map.put("notice_type", c1863750yUU.LJI);
                map.put("message_show_cnt", c1863750yUU.LJII);
                map.put("notice_list", c1863750yUU.LJIIIIZZ);
                if (!TextUtils.isEmpty(c1863750yUU.LJIIIZ)) {
                    map.put("duration", c1863750yUU.LJIIIZ);
                }
                if (!TextUtils.isEmpty(c1863750yUU.LJIIJ)) {
                    map.put("skylight_process_duration", c1863750yUU.LJIIJ);
                }
                C1866710yZG.LJFF("message_skylight_event", map);
                return Unit.INSTANCE;
            }
        });
    }
}
