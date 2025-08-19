package X;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aN7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936620aN7 {
    public static final /* synthetic */ int LIZ = 0;

    public static long LIZ(long j, long j2) {
        long jAbs = Math.abs(new Date(j2).getTime() - new Date(j).getTime());
        if (j2 > j) {
            return TimeUnit.HOURS.convert(jAbs, TimeUnit.MILLISECONDS);
        }
        return -TimeUnit.HOURS.convert(jAbs, TimeUnit.MILLISECONDS);
    }

    public static boolean LIZIZ(MotionEvent event, View view) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(view, "view");
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int i = iArr[0];
        return new Rect(i, iArr[1], view.getWidth() + i, iArr[1] + view.getHeight()).contains((int) event.getRawX(), (int) event.getRawY());
    }
}
