package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0eML, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1089900eML implements ActivityStack.OnAppBackGroundListener {
    public static boolean b;
    public static long c;
    public static long d;
    public static long e;
    public static long f;
    public static long g;
    public static long h;
    public static long i;
    public static long j;
    public static boolean l;

    /* renamed from: m, reason: collision with root package name */
    public static boolean f2932m;
    public static boolean n;
    public static final C1089900eML a = new C1089900eML();
    public static String k = "";

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        l = true;
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
    }

    @JvmStatic
    public static final void LIZIZ() {
        if (c > 0 && i > 0) {
            j = SystemClock.uptimeMillis();
            a.LIZ();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clickStartTime=");
        sb.append(c);
        sb.append(", funcLoadEndTime=");
        sb.append(i);
        IMLog.LIZJ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZLLL() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (c <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadStartTime=");
            sb.append(c);
            IMLog.LIZJ(StringBuilderCache.release(sb));
            return;
        }
        d = jUptimeMillis;
    }

    public final void LIZ() {
        long j2 = g;
        if (j2 > 0 || f2932m) {
            long j3 = j;
            if (j3 > 0 || n) {
                if (c > 0 && d > 0) {
                    long jMax = Math.max(j3, j2);
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJIJJLI(jMax - c, "total_duration");
                    c1849320y7D.LJIJJLI(d - c, "click_button_duration");
                    c1849320y7D.LJIJJLI(h - d, "create_panel_duration");
                    c1849320y7D.LJIJJLI(j - c, "function_total_duration");
                    c1849320y7D.LJIJJLI(i - h, "function_load_duration");
                    c1849320y7D.LJIJJLI(j - i, "function_render_duration");
                    c1849320y7D.LJIJJLI(g - c, "contact_total_duration");
                    c1849320y7D.LJIJJLI(f - e, "contact_load_duration");
                    c1849320y7D.LJIJJLI(g - f, "contact_render_duration");
                    c1849320y7D.LJIL(!f2932m ? 1 : 0, "has_contact");
                    c1849320y7D.LJIL(!n ? 1 : 0, "has_func");
                    c1849320y7D.LJJIFFI("enter_from", k);
                    c1849320y7D.LJIL(l ? 1 : 0, "enter_background");
                    C1866710yZG.LJFF("share_panel_load_duration", c1849320y7D.builder());
                    c = 0L;
                    d = 0L;
                    e = 0L;
                    f = 0L;
                    g = 0L;
                    h = 0L;
                    i = 0L;
                    j = 0L;
                    k = "";
                    l = false;
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("clickStartTime=");
                sb.append(c);
                sb.append(", startShowPanelTime=");
                sb.append(d);
                IMLog.LIZJ(StringBuilderCache.release(sb));
            }
        }
    }

    @JvmStatic
    public static final void LIZJ(String str) {
        if (!b) {
            b = true;
            ActivityStack.addAppBackGroundListener(a);
        }
        if (str == null) {
            str = "";
        }
        k = str;
        c = SystemClock.uptimeMillis();
        l = false;
    }
}
