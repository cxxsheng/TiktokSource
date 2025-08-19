package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.ies.tools.prefetch.IConfigProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0g8e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1158290g8e implements IConfigProvider {
    @Override // com.bytedance.ies.tools.prefetch.IConfigProvider
    public final List<String> getConfigString() {
        ArrayList arrayList = new ArrayList();
        Context appContext = LuckyCatConfigManager.getInstance().getAppContext();
        ArrayList arrayList2 = new ArrayList();
        if (appContext != null) {
            String defaultGeckoKey = C1156280g5P.b.getDefaultGeckoKey();
            if (TextUtils.isEmpty(defaultGeckoKey)) {
                C1161900gET.LIZ("790726a9aad935da182d7f2de6d4140e", arrayList2);
                C1161900gET.LIZ("5732db7721bbec6f51a3dde6714837a2", arrayList2);
            } else {
                C1161900gET.LIZ(defaultGeckoKey, arrayList2);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("gecko config list.size is ");
            sb.append(arrayList2.size());
            C1160410gC4.LIZJ("PrefetchConfigProvider", StringBuilderCache.release(sb));
        }
        if (!arrayList2.isEmpty()) {
            arrayList.addAll(arrayList2);
        }
        List<String> prefetchConfigs = LuckyCatConfigManager.getInstance().getPrefetchConfigs();
        if (prefetchConfigs != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("app prefetch config list.size is ");
            sb2.append(prefetchConfigs.size());
            C1160410gC4.LIZJ("PrefetchConfigProvider", StringBuilderCache.release(sb2));
            arrayList.addAll(prefetchConfigs);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getConfigStr list.size is ");
        sb3.append(arrayList.size());
        C1160410gC4.LIZJ("PrefetchConfigProvider", StringBuilderCache.release(sb3));
        return arrayList;
    }
}
