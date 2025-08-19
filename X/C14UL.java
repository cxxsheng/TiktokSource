package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.ChatPushDialogFrequencySetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.OpenPushPopupWindowSetting;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideScene;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14UL, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14UL {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(PushGuideScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (scene == PushGuideScene.DEFAULT) {
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            c1754050vdYLJ.LIZ.storeLong("key_guide_last_show_time", System.currentTimeMillis());
        } else {
            C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
            String strName = scene.name();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Keva keva = c1754050vdYLJ2.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_guide_last_show_time");
            sb.append(strName);
            keva.storeLong(StringBuilderCache.release(sb), jCurrentTimeMillis);
        }
        if (scene == PushGuideScene.FIRST_CHAT) {
            C1754050vdY.LJ().LIZIZ.storeLong("key_guide_center_guide_interval", Long.valueOf(((Number) OpenPushPopupWindowSetting.LIZJ.getValue()).longValue()).longValue());
        } else {
            if (scene != PushGuideScene.CHAT) {
                return;
            }
            Long l = 86400000L;
            C1754050vdY.LJ().LIZIZ.storeLong("key_guide_center_guide_interval", l.longValue());
        }
    }

    public static boolean LIZ(PushGuideScene scene) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (scene == PushGuideScene.DEFAULT) {
            lValueOf = Long.valueOf(C1754050vdY.LJ().LIZ.getLong("key_guide_last_show_time", 0L));
        } else {
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            String strName = scene.name();
            Keva keva = c1754050vdYLJ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_guide_last_show_time");
            sb.append(strName);
            lValueOf = Long.valueOf(keva.getLong(StringBuilderCache.release(sb), 0L));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNull(lValueOf);
        int iCalculateIntervalDayCount = TimeUtils.calculateIntervalDayCount(lValueOf.longValue(), jCurrentTimeMillis);
        int i = C14UM.LIZ[scene.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (iCalculateIntervalDayCount > 1) {
                    return true;
                }
                return false;
            }
            LIZIZ(jCurrentTimeMillis, lValueOf.longValue());
            Long l = 86400000L;
            if (jCurrentTimeMillis - lValueOf.longValue() > Long.valueOf(C1754050vdY.LJ().LIZIZ.getLong("key_guide_center_guide_interval", l.longValue())).longValue()) {
                return true;
            }
            return false;
        }
        LIZIZ(jCurrentTimeMillis, lValueOf.longValue());
        if (jCurrentTimeMillis - lValueOf.longValue() > ((Number) ChatPushDialogFrequencySetting.LIZ.getValue()).intValue() * 1000 * 60 * 60) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(long j, long j2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" GuideDialogController Chat hour interval is ");
        sb.append((j - j2) / 3600000);
        sb.append(", lastShowTime is ");
        sb.append(j2);
        sb.append(", currentTime is ");
        sb.append(j);
        sb.append(' ');
        IMLog.LIZ(StringBuilderCache.release(sb));
    }
}
