package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.openplatform.manager.MetricManager;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IbB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C473740IbB {
    public static Keva LIZIZ() {
        return MetricManager.LJIJ.getValue();
    }

    public static String LIZ(long j) {
        String str;
        if (j <= 0) {
            return "null";
        }
        SimpleDateFormat simpleDateFormat = MetricManager.LJIJI;
        synchronized (simpleDateFormat) {
            str = simpleDateFormat.format(new Date(j));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        return str;
    }
}
