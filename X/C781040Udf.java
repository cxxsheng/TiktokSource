package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Udf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781040Udf {
    public static long LIZ(String name) {
        boolean z;
        Intrinsics.checkNotNullParameter(name, "name");
        if (name.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return 0L;
        }
        Keva repo = Keva.getRepo("input_action_bar");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("action_bar_button_clike_time_new_");
        sb.append(name);
        return repo.getLong(StringBuilderCache.release(sb), 0L);
    }

    public static void LIZIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (name.length() == 0) {
            return;
        }
        try {
            Keva.getRepo("input_action_bar").storeLong("action_bar_button_clike_time_new_".concat(name), System.currentTimeMillis());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.act2.dat7.bas160", "saclti", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e(e);
        }
    }
}
