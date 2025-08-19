package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.sdk.webview.GeckoCleanAk;
import com.ss.android.sdk.webview.GeckoResourceCleanGroups;
import com.ss.android.ugc.aweme.requesttask.idle.LiveGeckoPreRegister;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.io.File;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q5O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1540670q5O {
    public static final AtomicBoolean LIZ = new AtomicBoolean();

    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!LIZ.compareAndSet(false, true)) {
            return;
        }
        Map map = (Map) GeckoResourceCleanGroups.LIZIZ.getValue();
        Map map2 = (Map) GeckoCleanAk.LIZIZ.getValue();
        if ((map != null && map.containsKey("5fb33cde3ebff01c8433ddc22aac0816")) || (map2 != null && map2.containsKey("5fb33cde3ebff01c8433ddc22aac0816"))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath());
            String str = File.separator;
            sb.append(str);
            sb.append("offlineX");
            sb.append(str);
            sb.append("5fb33cde3ebff01c8433ddc22aac0816");
            sb.append(str);
            sb.append("metaDataNew.json");
            if (new File(StringBuilderCache.release(sb)).exists()) {
                GeckoGlobalManager.inst().registerGecko(new LiveGeckoPreRegister());
            }
        }
        GeckoUtils.initGeckoGlobal();
        GeckoUtils.syncGeckoSettings();
    }
}
