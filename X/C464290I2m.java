package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import java.io.PrintStream;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I2m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464290I2m {
    public static void LIZ(List crashPluginPackages) {
        Intrinsics.checkNotNullParameter(crashPluginPackages, "crashPluginPackages");
        Iterator it = crashPluginPackages.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            OldPluginService.createIPluginServicebyMonsterPlugin(false).uninstallPlugin(str, false);
            PrintStream printStream = System.out;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("uninstall plugin:");
            sb.append(str);
            printStream.println(StringBuilderCache.release(sb));
        }
        C464300I2n.LIZJ.erase("fast_boot_plugin_crash_package");
    }
}
