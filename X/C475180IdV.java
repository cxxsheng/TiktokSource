package X;

import com.bytedance.bdp.app.miniapp.business.security.SecurityPageCacheManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IdV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C475180IdV {
    public final HashSet<InterfaceC475250Idc> LIZ = new HashSet<>();
    public final HashSet<InterfaceC475250Idc> LIZIZ = new HashSet<>();

    public final void LIZ(List<String> businessScenes) {
        InterfaceC475250Idc next;
        Intrinsics.checkNotNullParameter(businessScenes, "businessScenes");
        synchronized (this.LIZ) {
            for (String str : businessScenes) {
                Iterator<InterfaceC475250Idc> it = this.LIZIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(next.LIZ(), str)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                InterfaceC475250Idc interfaceC475250Idc = next;
                if (interfaceC475250Idc != null) {
                    this.LIZ.add(interfaceC475250Idc);
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("待检测任务：");
            sb.append(this.LIZ);
            BdpLogger.d("SecurityCheckService", StringBuilderCache.release(sb));
        }
    }

    public final void LIZIZ(String pageId, SecurityPageCacheManager cacheManager) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Intrinsics.checkNotNullParameter(cacheManager, "cacheManager");
        synchronized (this.LIZ) {
            Iterator<InterfaceC475250Idc> it = this.LIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "toCheckTaskSet.iterator()");
            while (it.hasNext()) {
                if (cacheManager.LIZ(pageId, it.next().LIZ())) {
                    it.remove();
                }
            }
        }
    }
}
