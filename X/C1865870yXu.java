package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.zoom.IMViewZoomHelper;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yXu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865870yXu {
    public static final C1865870yXu LIZ = new C1865870yXu();
    public static final Map<String, C1020220cXx> LIZIZ = new LinkedHashMap();
    public static boolean LIZJ;

    public static View LIZ(Activity activity, int i, String viewTag) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewTag, "viewTag");
        Map<String, C1020220cXx> map = LIZIZ;
        C1020220cXx c1020220cXx = (C1020220cXx) ((LinkedHashMap) map).get(viewTag);
        if (c1020220cXx == null) {
            c1020220cXx = new C1020220cXx(viewTag, 0);
            map.put(viewTag, c1020220cXx);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("yyyyyyyyyyyyyyyyyyyy_preload ImLog_Perf getView tag 1 = ");
        sb.append(viewTag);
        sb.append(' ');
        sb.append(c1020220cXx.LIZIZ);
        sb.append(' ');
        sb.append(c1020220cXx.LIZ);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (c1020220cXx.LIZIZ < c1020220cXx.LIZ) {
            Nita nita = Nita.INSTANCE;
            if (nita.hasNitaView(viewTag)) {
                c1020220cXx.LIZIZ++;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ImLog_Perf getView tag 2 = ");
                sb2.append(viewTag);
                sb2.append(' ');
                sb2.append(c1020220cXx.LIZIZ);
                sb2.append(' ');
                sb2.append(c1020220cXx.LIZ);
                IMLog.LIZ(StringBuilderCache.release(sb2));
                AbsGlobalNitaView absGlobalNitaView = (AbsGlobalNitaView) nita.getNitaView(viewTag);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ImLog_Perf getView tag 3 = ");
                sb3.append(viewTag);
                sb3.append(' ');
                sb3.append(c1020220cXx.LIZIZ);
                sb3.append(' ');
                sb3.append(c1020220cXx.LIZ);
                IMLog.LIZ(StringBuilderCache.release(sb3));
                return absGlobalNitaView.getReuseViewWithActvity(i, activity, true);
            }
            return null;
        }
        return null;
    }

    public static void LIZIZ(int i, Context context, int i2, String tag) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (!C470940ISb.LIZ() && IMViewZoomHelper.LIZJ() && !(context instanceof Activity)) {
            return;
        }
        C1846930y3M c1846930y3M = C1846930y3M.LIZ;
        Map<String, C1020220cXx> map = LIZIZ;
        C1020220cXx c1020220cXx = (C1020220cXx) ((LinkedHashMap) map).get(tag);
        if (c1020220cXx != null) {
            int i3 = c1020220cXx.LIZ - c1020220cXx.LIZIZ;
            int i4 = i2 - i3;
            if (i4 <= 0) {
                return;
            }
            C1865880yXv c1865880yXv = new C1865880yXv(i4, tag, new int[]{i});
            map.put(tag, new C1020220cXx(tag, i4 + i3));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("yyyyyyyyyyyyyyyyyyyy_preload cretea tag = ");
            sb.append(tag);
            sb.append(" preloadCount = ");
            sb.append(i4);
            sb.append(" remain = ");
            sb.append(i3);
            IMLog.LIZ(StringBuilderCache.release(sb));
            Nita nita = Nita.INSTANCE;
            nita.addNitaView(c1865880yXv);
            Context contextLJIILL = ZoomUtils.LJIILL(context, c1846930y3M, false);
            PlatformAbility.LIZIZ.getAwemeMain().T0();
            nita.preCreateView(c1865880yXv.a, c1865880yXv.c, new C12ZZ(contextLJIILL, R.style.__res_0x7f1200b0));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("yyyyyyyyyyyyyyyyyyyy_preload nita is null cretea tag = ");
        sb2.append(tag);
        sb2.append(" preloadCount = ");
        sb2.append(i2);
        IMLog.LIZ(StringBuilderCache.release(sb2));
        C1865880yXv c1865880yXv2 = new C1865880yXv(i2, tag, new int[]{i});
        map.put(tag, new C1020220cXx(tag, i2));
        Nita nita2 = Nita.INSTANCE;
        nita2.addNitaView(c1865880yXv2);
        Context contextLJIILL2 = ZoomUtils.LJIILL(context, c1846930y3M, false);
        PlatformAbility.LIZIZ.getAwemeMain().T0();
        nita2.preCreateView(c1865880yXv2.a, c1865880yXv2.c, new C12ZZ(contextLJIILL2, R.style.__res_0x7f1200b0));
    }
}
