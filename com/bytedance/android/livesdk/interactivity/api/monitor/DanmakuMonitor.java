package com.bytedance.android.livesdk.interactivity.api.monitor;

import X.C1598110ra2;
import X.C944890aaS;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityTraceMonitor;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DanmakuMonitor {
    public static final C1598110ra2 LIZ = new SettingKey<C1598110ra2>() { // from class: X.0ra1
        {
            new C1598110ra2();
            new C1598110ra2();
        }
    }.getValue();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(255));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(256));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(254));

    public static void LIZ(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (!LIZ.LIZIZ) {
            return;
        }
        C944890aaS c944890aaS = new C944890aaS(0L, status, 0, null, 13);
        c944890aaS.LIZIZ(InteractivityTraceMonitor.Event.CarnivalModelDownload);
        ALogger.i("ttlive_danmaku_carnival_model_download", c944890aaS.toString());
    }

    @JvmStatic
    public static final void LIZJ(boolean z) {
        String str;
        if (!LIZ.LIZ) {
            return;
        }
        Lazy lazy = LIZIZ;
        if (((List) lazy.getValue()).isEmpty()) {
            return;
        }
        int i = 0;
        if (z) {
            str = "portrait";
        } else {
            str = "landscape";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("receive", lazy.getValue().toString());
        linkedHashMap.put("show", LIZJ.getValue().toString());
        linkedHashMap.put("drop", LIZLLL.getValue().toString());
        C944890aaS c944890aaS = new C944890aaS(0L, str, i, linkedHashMap, 5);
        c944890aaS.LIZIZ(InteractivityTraceMonitor.Event.PrivilegeDanmakuShow);
        LIZLLL(10086, null);
        ALogger.i("ttlive_danmaku_privilege_message_summary", c944890aaS.toString());
    }

    public static void LIZIZ(String status, String str) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (!LIZ.LIZJ) {
            return;
        }
        int i = 0;
        long j = 0;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null) {
            linkedHashMap.put("extraInfo", str);
        }
        C944890aaS c944890aaS = new C944890aaS(j, status, i, linkedHashMap, 5);
        c944890aaS.LIZIZ(InteractivityTraceMonitor.Event.CarnivalOpenContour);
        ALogger.i("ttlive_danmaku_carnival_open_contour", c944890aaS.toString());
    }

    @JvmStatic
    public static final void LIZLLL(int i, Long l) {
        if (!LIZ.LIZ) {
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 10086) {
                        ((List) LIZIZ.getValue()).clear();
                        ((List) LIZJ.getValue()).clear();
                        ((List) LIZLLL.getValue()).clear();
                        return;
                    }
                    return;
                }
                if (l == null) {
                    return;
                }
                ((List) LIZLLL.getValue()).add(Long.valueOf(l.longValue()));
                return;
            }
            if (l == null) {
                return;
            }
            ((List) LIZJ.getValue()).add(Long.valueOf(l.longValue()));
            return;
        }
        if (l == null) {
            return;
        }
        ((List) LIZIZ.getValue()).add(Long.valueOf(l.longValue()));
    }
}
