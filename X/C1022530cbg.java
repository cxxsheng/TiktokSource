package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.touch.addup.MsgReachAddUpAbilityConfigAB;
import com.ss.android.ugc.aweme.notice.NoticeCountServiceImpl;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cbg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022530cbg {
    public static final C1022530cbg LIZ = new C1022530cbg();

    public static Triple LIZ(C1022570cbk unreadDotModel) {
        C1022550cbi c1022550cbi;
        Set<Integer> setLIZ;
        Intrinsics.checkNotNullParameter(unreadDotModel, "unreadDotModel");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        if (Intrinsics.areEqual(unreadDotModel.LIZ, "homepage_notification")) {
            c1022550cbi = (C1022550cbi) MsgReachAddUpAbilityConfigAB.LIZIZ.getValue();
        } else {
            c1022550cbi = null;
        }
        for (Map.Entry<Integer, C1022560cbj> entry : unreadDotModel.LIZJ.entrySet()) {
            if (c1022550cbi != null && (setLIZ = c1022550cbi.LIZ()) != null && setLIZ.contains(entry.getKey())) {
                Integer key = entry.getKey();
                C1022560cbj value = entry.getValue();
                String strLIZIZ = c1022550cbi.LIZIZ();
                if (strLIZIZ == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("degrade_group=");
                    sb.append(c1022550cbi.LIZ());
                    strLIZIZ = StringBuilderCache.release(sb);
                }
                linkedHashMap2.put(key, new C1022540cbh(value, strLIZIZ));
            } else {
                linkedHashMap.put(entry.getKey(), new C1022540cbh(entry.getValue(), "normal_show"));
                atomicInteger.addAndGet(entry.getValue().LIZ);
            }
        }
        LIZIZ(atomicInteger.get(), unreadDotModel.LIZ, "MsgReachTabCountAddUpUtils.calculateTabCount");
        return new Triple(Integer.valueOf(atomicInteger.get()), linkedHashMap, linkedHashMap2);
    }

    public static void LIZIZ(int i, String str, String str2) {
        boolean z;
        if (!Intrinsics.areEqual(str, "homepage_notification")) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            int noticeUnReadCount = NoticeCountServiceImpl.LIZIZ().getNoticeUnReadCount(O.C("MsgReachTabCountAddUpUtils#checkTabCountWithOrigin(", str, ", ", str2, ')'));
            jSONObject.put("tab_id", "homepage_notification");
            jSONObject.put("tab_num", i);
            jSONObject.put("tab_origin_num", noticeUnReadCount);
            if (i == noticeUnReadCount) {
                z = true;
            } else {
                z = false;
            }
            Result.m1866constructorimpl(jSONObject.put("tab_num_same", z));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tou.addup.MsgReachTabCountAddUpUtils", "checkTabCountWithOrigin", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("message_reach_tab_num_result_check", jSONObject, "com.ss.android.ugc.aweme.homepage.touch.addup.MsgReachTabCountAddUpUtils", "com.ss.android.ugc.aweme.homepage.touch.addup.MsgReachTabCountAddUpUtils", "checkTabCountWithOrigin", "(Ljava/lang/String;ILjava/lang/String;)V", "0");
    }
}
