package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.process.manager.base.ProcessStatusListener;
import com.tt.miniapphost.AppBrandLogger;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0IvH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C486200IvH {
    public static final Map<String, C486310IvS> LIZ = new ConcurrentHashMap();

    static {
        MiniGameLaunchInfoPool.LIZ(new ProcessStatusListener() { // from class: X.0IvI
            @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
            public final void onAlive(ProcessMonitor processMonitor) {
            }

            @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
            public final void onDied(List<String> list, ProcessMonitor processMonitor) {
                C486310IvS c486310IvS;
                if (list.size() > 0) {
                    for (String str : list) {
                        if (!TextUtils.isEmpty(str) && (c486310IvS = (C486310IvS) ((ConcurrentHashMap) C486200IvH.LIZ).get(str)) != null) {
                            c486310IvS.LIZIZ();
                        }
                    }
                }
                HostAppInfoUtil.getHostApplication();
                Iterator it = ((ConcurrentHashMap) C486200IvH.LIZ).entrySet().iterator();
                while (it.hasNext()) {
                    C486310IvS c486310IvS2 = (C486310IvS) ((Map.Entry) it.next()).getValue();
                    if (c486310IvS2 != null && MiniGameLaunchInfoPool.LJIIIIZZ(c486310IvS2.LIZ) == null) {
                        c486310IvS2.LIZIZ();
                        it.remove();
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMiniAppProcessDied: {event:");
                sb.append(((ConcurrentHashMap) C486200IvH.LIZ).size());
                sb.append("}");
                AppBrandLogger.d("tmg_InnerMiniProcessLogHelper", StringBuilderCache.release(sb));
            }
        });
    }
}
