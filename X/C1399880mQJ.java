package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mQJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1399880mQJ {
    public static String LIZ;
    public static int LIZIZ;
    public static final boolean LIZJ;
    public static final String LIZLLL;
    public static final Keva LJ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("slide_guide_repo");
        String uid = C10W6.LIZJ().getUid();
        if (uid == null) {
            uid = "";
        }
        sb.append(uid);
        String strRelease = StringBuilderCache.release(sb);
        LIZ = "";
        LIZIZ = -1;
        Keva repo = Keva.getRepo(strRelease);
        LJ = repo;
        String string = repo.getString("record_date", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZ = string;
        LIZIZ = repo.getInt("show_guide_times", 0);
        LIZJ = repo.getBoolean("has_used_left_slide_guide", false);
        String str = new SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        LIZLLL = str;
    }
}
