package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.dependence.beauty.BeautyLog;
import com.ss.android.ugc.aweme.tools.beauty.env.BeautyContext;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m9t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389700m9t {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String netStatus, String type, String toastStatus) {
        Intrinsics.checkNotNullParameter(netStatus, "netStatus");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(toastStatus, "toastStatus");
        BeautyLog beautyLog = BeautyLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobBeautyOptimizeToastShow netStatus:");
        sb.append(netStatus);
        sb.append(" type:");
        sb.append(type);
        sb.append(" toastStatus:");
        sb.append(toastStatus);
        String strRelease = StringBuilderCache.release(sb);
        beautyLog.getClass();
        BeautyLog.LIZIZ(strRelease);
        HashMap<String, String> map = new HashMap<>();
        map.put("net_status", netStatus);
        map.put("type", type);
        map.put("toast_status", toastStatus);
        InterfaceC1370620lf7 beautyDataMonitor = BeautyContext.INSTANCE.getBeautyDataMonitor();
        if (beautyDataMonitor != null) {
            beautyDataMonitor.LIZ("tools_record_beauty_optimize_toast_show", map);
        }
    }

    public static void LIZIZ(int i, String panel, String errorDesc) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(errorDesc, "errorDesc");
        if (C2314321Fbf.LIZIZ.LJIIJJI()) {
            return;
        }
        BeautyLog beautyLog = BeautyLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("monitorBeautyListFetch panel:");
        sb.append(panel);
        sb.append(" code:");
        sb.append(i);
        sb.append(" msg:");
        sb.append(errorDesc);
        String strRelease = StringBuilderCache.release(sb);
        beautyLog.getClass();
        BeautyLog.LIZIZ(strRelease);
        HashMap<String, String> map = new HashMap<>();
        map.put("panel", panel);
        map.put("msg", errorDesc);
        map.put("code", String.valueOf(i));
        InterfaceC1370620lf7 beautyDataMonitor = BeautyContext.INSTANCE.getBeautyDataMonitor();
        if (beautyDataMonitor != null) {
            beautyDataMonitor.LIZ("beauty_fetch_effect_list", map);
        }
    }

    public static void LIZJ(int i, ComposerBeauty composerBeauty, String errorDesc) {
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        Intrinsics.checkNotNullParameter(errorDesc, "errorDesc");
        HashMap<String, String> map = new HashMap<>();
        map.put("code", String.valueOf(i));
        map.put("msg", errorDesc);
        map.put("effect_id", composerBeauty.getEffect().getEffectId());
        map.put("effect_name", composerBeauty.getEffect().getName());
        map.put("unzip_path", composerBeauty.getEffect().getUnzipPath());
        InterfaceC1370620lf7 beautyDataMonitor = BeautyContext.INSTANCE.getBeautyDataMonitor();
        if (beautyDataMonitor != null) {
            beautyDataMonitor.LIZ("beauty_resource_unzip", map);
        }
    }
}
