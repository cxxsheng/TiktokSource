package X;

import com.bytedance.bdp.app.miniapp.reader.host.ReaderDataStorageService;
import com.bytedance.bdp.app.miniapp.reader.host.ReaderPageFactoryService;
import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import java.util.HashMap;

/* renamed from: X.0JJb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C494080JJb extends AbsContextServiceFetcher {
    public static final /* synthetic */ int LIZ = 0;

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final HashMap getContextServiceImplClassMap() {
        HashMap map = new HashMap();
        map.put(ReaderDataStorageService.class, ReaderDataStorageService.class);
        map.put(ReaderPageFactoryService.class, ReaderPageFactoryService.class);
        return map;
    }

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final Class getContextServiceImplClass(String str) {
        str.getClass();
        if (!str.equals("com.bytedance.bdp.app.miniapp.reader.host.ReaderPageFactoryService")) {
            if (!str.equals("com.bytedance.bdp.app.miniapp.reader.host.ReaderDataStorageService")) {
                return null;
            }
            return ReaderDataStorageService.class;
        }
        return ReaderPageFactoryService.class;
    }
}
