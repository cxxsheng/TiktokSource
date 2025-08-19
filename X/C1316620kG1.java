package X;

import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.util.FastTimeManagerRemindHelper;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform;

/* renamed from: X.0kG1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316620kG1 {
    public static BaseUserMaskLayout LIZ;
    public static BaseUserMaskLayout LIZIZ;

    public static C1316670kG6 LIZ(boolean z) {
        C1316630kG2 c1316630kG2LIZIZ;
        C1316630kG2 c1316630kG2LIZIZ2;
        C1316630kG2 c1316630kG2LIZIZ3;
        C1316640kG3 c1316640kG3LIZIZ = null;
        if (!z) {
            AntiAddictionNoticeComponent.a.getClass();
            C1317600kHb c1317600kHb = AntiAddictionNoticeComponent.i.LIZLLL;
            c1317600kHb.LIZ();
            C1316650kG4 c1316650kG4 = c1317600kHb.LJJIJ;
            if (c1316650kG4 != null && (c1316630kG2LIZIZ3 = c1316650kG4.LIZIZ()) != null) {
                c1316640kG3LIZIZ = c1316630kG2LIZIZ3.LIZ();
            }
            return C1316660kG5.LIZIZ(c1316640kG3LIZIZ, "休息一下吧！", "你已经使用抖音{}啦", "");
        }
        Platform.LIZ.getClass();
        if (FastTimeManagerRemindHelper.LIZIZ(System.currentTimeMillis())) {
            AntiAddictionNoticeComponent.a.getClass();
            C1317600kHb c1317600kHb2 = AntiAddictionNoticeComponent.i.LIZLLL;
            c1317600kHb2.LIZ();
            C1316650kG4 c1316650kG42 = c1317600kHb2.LJJIJ;
            if (c1316650kG42 != null && (c1316630kG2LIZIZ2 = c1316650kG42.LIZIZ()) != null) {
                c1316640kG3LIZIZ = c1316630kG2LIZIZ2.LIZJ();
            }
            return C1316660kG5.LIZIZ(c1316640kG3LIZIZ, "该睡啦，做个好梦", "你设置的睡觉时间到", "{}后提醒我");
        }
        AntiAddictionNoticeComponent.a.getClass();
        C1317600kHb c1317600kHb3 = AntiAddictionNoticeComponent.i.LIZLLL;
        c1317600kHb3.LIZ();
        C1316650kG4 c1316650kG43 = c1317600kHb3.LJJIJ;
        if (c1316650kG43 != null && (c1316630kG2LIZIZ = c1316650kG43.LIZIZ()) != null) {
            c1316640kG3LIZIZ = c1316630kG2LIZIZ.LIZIZ();
        }
        return C1316660kG5.LIZIZ(c1316640kG3LIZIZ, "到点啦，好好休息", "你设置的睡觉时间到", "{}后提醒我");
    }
}
