package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.settings.ABIncentiveTechMobSampleSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IncentiveContent;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* renamed from: X.0yGQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855030yGQ implements InterfaceC1723170upk {
    public static final C1855030yGQ LIZ = new C1855030yGQ();

    public static boolean LJI(String str) {
        double dDoubleValue;
        Double d = (Double) ((Map) ABIncentiveTechMobSampleSetting.LIZIZ.getValue()).get(str);
        if (d != null) {
            dDoubleValue = d.doubleValue();
        } else {
            dDoubleValue = 1.0d;
        }
        if (Random.Default.nextDouble(1.0d) <= dDoubleValue) {
            return true;
        }
        return false;
    }

    public static void LIZJ(String scene, Function1 appender) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(appender, "appender");
        if (LJI(scene)) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, scene);
            appender.invoke(c1849320y7D);
            C1866710yZG.LJFF("incentive_chat_error", c1849320y7D.builder());
        }
    }

    public static void LIZIZ(String str, String str2, String location) {
        Intrinsics.checkNotNullParameter(location, "location");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("enter_from", "private_chat");
        if (str == null) {
            str = "";
        }
        c1849320y7DLJI.LJJIFFI("from_user_id", str);
        if (str2 == null) {
            str2 = "";
        }
        c1849320y7DLJI.LJJIFFI("to_user_id", str2);
        c1849320y7DLJI.LJJIFFI("click_location", location);
        mobEvent.onEventV3("invite_chat_cancel_click", c1849320y7DLJI.builder());
    }

    @Override // X.InterfaceC1723170upk
    public final void LIZ(String scene, Map map, Function1 appender, boolean z) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(appender, "appender");
        if (LJI(scene)) {
            C1855040yGR c1855040yGR = new C1855040yGR();
            appender.invoke(c1855040yGR);
            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI((String) entry.getKey(), (String) entry.getValue());
                }
            }
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, scene);
            c1849320y7D.LJIL(z ? 1 : 0, "status");
            Long l = c1855040yGR.LIZ;
            if (l != null) {
                c1849320y7D.LJIJJLI(l.longValue(), "req_duration");
            }
            Integer num = c1855040yGR.LIZLLL;
            if (num != null) {
                c1849320y7D.LJIL(num.intValue(), "biz_error_code");
            }
            Integer num2 = c1855040yGR.LIZIZ;
            if (num2 != null) {
                c1849320y7D.LJIL(num2.intValue(), "task_error_code");
            }
            Long l2 = c1855040yGR.LIZJ;
            if (l2 != null) {
                c1849320y7D.LJIJJLI(l2.longValue(), "process_duration");
            }
            Long l3 = c1855040yGR.LJ;
            if (l3 != null) {
                c1849320y7D.LJIJJLI(l3.longValue(), "fulllink_duration");
            }
            Long l4 = c1855040yGR.LJFF;
            if (l4 != null) {
                c1849320y7D.LJIJJLI(l4.longValue(), "msg_fulllink_duration");
            }
            Long l5 = c1855040yGR.LJI;
            if (l5 != null) {
                c1849320y7D.LJIJJLI(l5.longValue(), "request_process_duration");
            }
            Long l6 = c1855040yGR.LJII;
            if (l6 != null) {
                c1849320y7D.LJIJJLI(l6.longValue(), "coldup_process_duration");
            }
            String str = c1855040yGR.LJIIIZ;
            if (str != null) {
                c1849320y7D.LJJIFFI("enter_from", str);
            }
            String str2 = c1855040yGR.LJIIIIZZ;
            if (str2 != null) {
                c1849320y7D.LJJIFFI("error_msg", str2);
            }
            C1866710yZG.LJFF("incentive_chat_tech", c1849320y7D.builder());
        }
    }

    public static void LJFF(String str, String str2, String str3, String statusCode, boolean z) {
        String str4;
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        if (str == null) {
            str = "";
        }
        c1849320y7DLJI.LJJIFFI("from_user_id", str);
        if (str2 == null) {
            str2 = "";
        }
        c1849320y7DLJI.LJJIFFI("to_user_id", str2);
        c1849320y7DLJI.LJJIFFI("chat_type", "private");
        if (z) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        c1849320y7DLJI.LJJIFFI("is_inviter", str4);
        if (str3 == null) {
            str3 = "";
        }
        c1849320y7DLJI.LJJIFFI("conversation_id", str3);
        c1849320y7DLJI.LJJIFFI("status_code", statusCode);
        mobEvent.onEventV3("incentive_chat_fail_reason", c1849320y7DLJI.builder());
    }

    public static void LIZLLL(String key, long j, boolean z, IncentiveContent content, int i) {
        String str;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(content, "content");
        Map<String, String> logExt = content.getLogExt();
        String str5 = null;
        if (logExt != null) {
            str = logExt.get("click_time");
        } else {
            str = null;
        }
        long jLJ = C522410KUa.LJ(str);
        Map<String, String> logExt2 = content.getLogExt();
        if (logExt2 != null) {
            str2 = logExt2.get("request_arrive_time");
        } else {
            str2 = null;
        }
        long jLJ2 = C522410KUa.LJ(str2);
        Map<String, String> logExt3 = content.getLogExt();
        if (logExt3 != null) {
            str3 = logExt3.get("send_message_time");
        } else {
            str3 = null;
        }
        long jLJ3 = C522410KUa.LJ(str3);
        if (jLJ > 0 && jLJ2 > 0 && jLJ3 > 0) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
            C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
            c1849320y7DLJI.LJIJJLI(j - jLJ, "total_cost");
            c1849320y7DLJI.LJIJJLI(jLJ2 - jLJ, "request_cost");
            c1849320y7DLJI.LJIJJLI(jLJ3 - jLJ2, "server_cost");
            c1849320y7DLJI.LJIJJLI(j - jLJ3, "push_msg_cost");
            c1849320y7DLJI.LJJIFFI("chat_type", "private");
            Map<String, String> logExt4 = content.getLogExt();
            if (logExt4 != null) {
                str5 = logExt4.get(Scene.SCENE_SERVICE);
            }
            c1849320y7DLJI.LJJIFFI(Scene.SCENE_SERVICE, str5);
            if (z) {
                str4 = ProfileManager.VERSION;
            } else {
                str4 = "0";
            }
            c1849320y7DLJI.LJJIFFI("sender", str4);
            c1849320y7DLJI.LJIL(i, "source");
            mobEvent.onEventV3(key, c1849320y7DLJI.builder());
        }
    }

    public static void LJ(String key, long j, boolean z, ImBulletViewContent content, int i) {
        String str;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(content, "content");
        Map<String, String> bulletLogParams = content.getBulletLogParams();
        String str5 = null;
        if (bulletLogParams != null) {
            str = bulletLogParams.get("click_time");
        } else {
            str = null;
        }
        long jLJ = C522410KUa.LJ(str);
        Map<String, String> bulletLogParams2 = content.getBulletLogParams();
        if (bulletLogParams2 != null) {
            str2 = bulletLogParams2.get("request_arrive_time");
        } else {
            str2 = null;
        }
        long jLJ2 = C522410KUa.LJ(str2);
        Map<String, String> bulletLogParams3 = content.getBulletLogParams();
        if (bulletLogParams3 != null) {
            str3 = bulletLogParams3.get("send_message_time");
        } else {
            str3 = null;
        }
        long jLJ3 = C522410KUa.LJ(str3);
        if (jLJ > 0 && jLJ2 > 0 && jLJ3 > 0) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
            C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
            c1849320y7DLJI.LJIJJLI(j - jLJ, "total_cost");
            c1849320y7DLJI.LJIJJLI(jLJ2 - jLJ, "request_cost");
            c1849320y7DLJI.LJIJJLI(jLJ3 - jLJ2, "server_cost");
            c1849320y7DLJI.LJIJJLI(j - jLJ3, "push_msg_cost");
            c1849320y7DLJI.LJJIFFI("chat_type", "private");
            Map<String, String> bulletLogParams4 = content.getBulletLogParams();
            if (bulletLogParams4 != null) {
                str5 = bulletLogParams4.get(Scene.SCENE_SERVICE);
            }
            c1849320y7DLJI.LJJIFFI(Scene.SCENE_SERVICE, str5);
            if (z) {
                str4 = ProfileManager.VERSION;
            } else {
                str4 = "0";
            }
            c1849320y7DLJI.LJJIFFI("sender", str4);
            c1849320y7DLJI.LJIL(i, "source");
            mobEvent.onEventV3(key, c1849320y7DLJI.builder());
        }
    }
}
