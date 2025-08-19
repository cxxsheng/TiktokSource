package X;

import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.minigame.merge.miniapp.ad.context.AdContextService;
import com.minigame.merge.miniapp.game.DiversionTool;
import java.util.HashMap;

/* renamed from: X.0Isq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C484690Isq extends AbsContextServiceFetcher {
    public static final /* synthetic */ int LIZ = 0;

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final HashMap getContextServiceImplClassMap() {
        HashMap map = new HashMap();
        map.put(DiversionTool.class, DiversionTool.class);
        map.put(AdContextService.class, AdContextService.class);
        return map;
    }

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final Class getContextServiceImplClass(String str) {
        str.getClass();
        if (!str.equals("com.minigame.merge.miniapp.ad.context.AdContextService")) {
            if (!str.equals("com.minigame.merge.miniapp.game.DiversionTool")) {
                return null;
            }
            return DiversionTool.class;
        }
        return AdContextService.class;
    }
}
