package X;

import com.bytedance.keva.Keva;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mQI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1399870mQI {
    public static String LIZ;
    public static String LIZIZ;
    public static int LIZJ;
    public static final Map<String, Boolean> LIZLLL = new LinkedHashMap();
    public static final Keva LJ;

    static {
        Keva repo = Keva.getRepo("slide_guide_repo");
        LJ = repo;
        String string = repo.getString("record_date", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZ = string;
        String str = new SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        LIZIZ = str;
        LIZJ = repo.getInt("show_guide_times", 0);
    }
}
