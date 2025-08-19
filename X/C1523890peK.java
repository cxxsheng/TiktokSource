package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.argus.plugin.SecLinkPluginHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0peK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1523890peK {
    public static boolean LIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            String value = SecLinkPluginHandler.LJ.getValue();
            if (value == null) {
                return false;
            }
            if (!StringsKt__StringsJVMKt.startsWith$default(url, value, false, 2, null)) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ar.plu.SecLinkPluginHandler$Companion", "isseclinpag", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get seclink host error: ");
            sb.append(e);
            C1524950pg2.LIZIZ("SecLinkPlugin", StringBuilderCache.release(sb), null, 12);
            return false;
        }
    }
}
