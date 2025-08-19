package X;

import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.log.model.GlobalLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* renamed from: X.0AuC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281690AuC extends AbstractC1816306xC<GlobalLog> {
    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map<String, String> map) {
        String str;
        int iLIZ;
        String definition;
        super.filter(map);
        C277790Anu.LIZIZ().getClass();
        boolean z = C277790Anu.LIZLLL;
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("is_first_start", str);
        map.put("net_quality", String.valueOf(C277790Anu.LIZIZ().LIZ()));
        InterfaceC276940AmX interfaceC276940AmX = C277790Anu.LIZIZ().LIZJ;
        if (interfaceC276940AmX == null) {
            iLIZ = -1;
        } else {
            iLIZ = interfaceC276940AmX.LIZ();
        }
        map.put("downstream_throughput_kbps", String.valueOf(iLIZ));
        InterfaceC281700AuD interfaceC281700AuD = C277790Anu.LIZIZ().LIZ;
        if (interfaceC281700AuD == null) {
            definition = "";
        } else {
            definition = interfaceC281700AuD.getDefinition();
        }
        map.put("definition", definition);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(FoldScreenUtils.LIZ());
        sb.append("");
        map.put("fold_state", StringBuilderCache.release(sb));
        if (!FoldScreenUtils.LJFF()) {
            str2 = "0";
        }
        map.put("is_fold", str2);
    }
}
