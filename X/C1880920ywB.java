package X;

import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.api.ligo.api.cache.ViewCacheWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ywB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1880920ywB implements InterfaceC1880930ywC {
    public final ConcurrentHashMap<String, List<ViewCacheWrapper>> LIZ = new ConcurrentHashMap<>();

    @Override // X.InterfaceC1880930ywC
    public final List<ViewCacheWrapper> LIZIZ(String str) {
        String str2;
        boolean z;
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ItemCacheCenter");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get view cache for ");
        sb.append(str);
        sb.append(", has view = ");
        ConcurrentHashMap<String, List<ViewCacheWrapper>> concurrentHashMap = this.LIZ;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        if (concurrentHashMap.get(str2) != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        if (str == null || str.length() <= 0) {
            return null;
        }
        return this.LIZ.get(str);
    }

    public final void LIZJ(String str) {
        if (str != null && str.length() > 0) {
            List<ViewCacheWrapper> list = this.LIZ.get(str);
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    C2214561Bf9.LIZ(((ViewCacheWrapper) it.next()).getView());
                }
            }
            this.LIZ.remove(str);
            return;
        }
        Iterator<Map.Entry<String, List<ViewCacheWrapper>>> it2 = this.LIZ.entrySet().iterator();
        while (it2.hasNext()) {
            Iterator<T> it3 = it2.next().getValue().iterator();
            while (it3.hasNext()) {
                C2214561Bf9.LIZ(((ViewCacheWrapper) it3.next()).getView());
            }
        }
        this.LIZ.clear();
    }

    @Override // X.InterfaceC1880930ywC
    public final void LIZ(String uniqueKey, List<ViewCacheWrapper> viewsWrapper) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(viewsWrapper, "viewsWrapper");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ItemCacheCenter");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set view cache for ");
        sb.append(uniqueKey);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        this.LIZ.put(uniqueKey, viewsWrapper);
    }
}
