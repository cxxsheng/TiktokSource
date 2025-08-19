package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.alog.middleware.ALogService;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15ay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20590915ay {
    public static final Keva LIZ = Keva.getRepo("article_bar_radical_ask_dialog");
    public static final Keva LIZIZ = Keva.getRepo("open_target_app");

    public static boolean LIZ(String key) throws ParseException {
        Date date;
        Intrinsics.checkNotNullParameter(key, "key");
        String string = LIZIZ.getString(key, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        SimpleDateFormat simpleDateFormat = C20591015az.LIZ;
        String str = simpleDateFormat.format(Long.valueOf(jCurrentTimeMillis));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        if (string != null) {
            try {
                Date date2 = simpleDateFormat.parse(string);
                if (date2 != null && (date = simpleDateFormat.parse(str)) != null) {
                    Integer numValueOf = Integer.valueOf((int) ((date.getTime() - date2.getTime()) / 86400000));
                    if (numValueOf != null) {
                        int iIntValue = numValueOf.intValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[isOpenTargetAppToday] dataStr = ");
                        sb.append(string);
                        sb.append(", between = ");
                        sb.append(iIntValue);
                        ALogService.LIZLLL("FeedBottomArticleBarCacheManager", StringBuilderCache.release(sb));
                        if (iIntValue < 1) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            } catch (ParseException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.h.TimeUtil", "getDaysBetween", "java/text/ParseException", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }
}
