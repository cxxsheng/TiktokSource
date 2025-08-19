package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01gG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C437301gG {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            if (StringsKt__StringsKt.contains$default((CharSequence) "storage_space_exclean", (CharSequence) "__", false, 2, (Object) null)) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("storage_space_exclean");
            sb.append("__");
            sb.append(System.currentTimeMillis());
            String strRelease = StringBuilderCache.release(sb);
            Keva repo = Keva.getRepo("disk_external_applog");
            if (repo == null) {
                return;
            }
            try {
                repo.storeString(strRelease, GsonUtil.toJson(params));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto1.dis21", "saveEvent$settings_release", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("can storeGsonObject ");
                sb2.append(Map.class.getSimpleName());
                sb2.append(", key=");
                sb2.append(strRelease);
                ALog.w("CommonKevaUtils", StringBuilderCache.release(sb2), e);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sto1.dis21", "saveEvent$settings_release", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
