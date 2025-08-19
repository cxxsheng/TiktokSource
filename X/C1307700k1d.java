package X;

import android.view.ViewGroup;
import com.bytedance.keva.Keva;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k1d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307700k1d {
    public static String LIZJ;
    public static String LIZLLL;
    public final ViewGroup LIZ;
    public boolean LIZIZ;

    static {
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA).format(new Date(System.currentTimeMillis()));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        LIZJ = str;
        String string = Keva.getRepo("check_guide_showed").getString("last_show_date", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZLLL = string;
    }

    public C1307700k1d(ViewGroup guideGroup) {
        Intrinsics.checkNotNullParameter(guideGroup, "guideGroup");
        this.LIZ = guideGroup;
    }
}
