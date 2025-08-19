package X;

import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.open.common.cpapi.innerability.InnerLoadOfflineScriptService;
import com.bytedance.open.common.cpapi.innerability.InnerLoadOfflineScriptServiceImpl;
import java.util.HashMap;

/* renamed from: X.1BzE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2227011BzE extends AbsContextServiceFetcher {
    public static final /* synthetic */ int LIZ = 0;

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final HashMap getContextServiceImplClassMap() {
        HashMap map = new HashMap();
        map.put(InnerLoadOfflineScriptService.class, InnerLoadOfflineScriptServiceImpl.class);
        return map;
    }

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final Class getContextServiceImplClass(String str) {
        str.getClass();
        if (!str.equals("com.bytedance.open.common.cpapi.innerability.InnerLoadOfflineScriptService")) {
            return null;
        }
        return InnerLoadOfflineScriptServiceImpl.class;
    }
}
