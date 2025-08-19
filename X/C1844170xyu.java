package X;

import android.os.SystemClock;
import androidx.collection.RenamedLruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xyu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844170xyu implements ActivityStack.OnAppBackGroundListener {
    public static boolean b;
    public static long c;
    public static long d;
    public static long e;
    public static long f;
    public static int g;
    public static boolean i;
    public static final C1844170xyu a = new C1844170xyu();
    public static String h = "";
    public static final RenamedLruCache<String, Long> j = new RenamedLruCache<>(8);

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        i = true;
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
    }

    @JvmStatic
    public static final boolean LIZ() {
        if (c > 0 && d > 0 && e > 0 && f > 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZIZ(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (c > 0 && d > 0) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, "panel_show");
            c1849320y7D.LJIJJLI(d - c, "cost_dialog_show");
            c1849320y7D.LJIJJLI(jUptimeMillis - d, "cost_dialog_load");
            c1849320y7D.LJIJJLI(f - e, "relation_data_load_cost");
            c1849320y7D.LJIJJLI(jUptimeMillis - c, "cost_total");
            c1849320y7D.LJIL(g, "use_cache_data");
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            c1849320y7D.LJIL(platformAbility.getShare().getActionCacheCount(), "action_cache_count");
            c1849320y7D.LJIL(platformAbility.getShare().getFriendCacheCount(), "friend_cache_count");
            c1849320y7D.LJIL(2, "panel_exp_value");
            c1849320y7D.LJJIFFI("enter_from", h);
            c1849320y7D.LJIL(i ? 1 : 0, "enter_background");
            c1849320y7D.LJJIFFI("panel_status", status);
            C1866710yZG.LJFF("share_panel_perf", c1849320y7D.builder());
            c = 0L;
            d = 0L;
            e = 0L;
            f = 0L;
            g = 0;
            h = "";
            i = false;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadStartTime=");
        sb.append(c);
        sb.append(", loadDialogShowTime=");
        sb.append(d);
        sb.append(", relationDataLoadStartTime=");
        sb.append(e);
        sb.append(", relationDataLoadEndTime=");
        sb.append(f);
        IMLog.LIZJ(StringBuilderCache.release(sb));
    }
}
