package X;

import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.bdp.appbase.service.protocol.shortcut.ShortcutService;
import com.bytedance.bdp.appbase.service.shortcut.ShortcutServiceImpl;
import java.util.HashMap;

/* renamed from: X.0JJa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C494070JJa extends AbsContextServiceFetcher {
    public static final /* synthetic */ int LIZ = 0;

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final HashMap getContextServiceImplClassMap() {
        HashMap map = new HashMap();
        map.put(ShortcutService.class, ShortcutServiceImpl.class);
        return map;
    }

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final Class getContextServiceImplClass(String str) {
        str.getClass();
        if (!str.equals("com.bytedance.bdp.appbase.service.protocol.shortcut.ShortcutService")) {
            return null;
        }
        return ShortcutServiceImpl.class;
    }
}
