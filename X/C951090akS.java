package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0akS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C951090akS {
    public final Keva LIZ;
    public boolean LIZIZ;

    public C951090akS() {
        Keva repo = Keva.getRepo("special_plus_keva_v2");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LIZ = repo;
    }

    public static boolean LIZ(long j, long j2) {
        try {
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);
            String str = simpleDateFormat.format(Long.valueOf(j));
            String str2 = simpleDateFormat2.format(Long.valueOf(j2));
            calendar.setTime(simpleDateFormat.parse(str));
            calendar2.setTime(simpleDateFormat2.parse(str2));
            if (calendar.get(0) != calendar2.get(0) || calendar.get(1) != calendar2.get(1)) {
                return false;
            }
            if (calendar.get(6) != calendar2.get(6)) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.uti2.DateUtils", "isSameDay", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
