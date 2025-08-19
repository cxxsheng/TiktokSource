package X;

import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.minigame.merge.miniapp.game.live.IGameLiveService;
import java.util.HashMap;

/* renamed from: X.0JHj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C493640JHj extends AbsContextServiceFetcher {
    public static final /* synthetic */ int LIZ = 0;

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final HashMap getContextServiceImplClassMap() {
        HashMap map = new HashMap();
        map.put(IGameLiveService.class, GameLiveServiceImpl.class);
        return map;
    }

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final Class getContextServiceImplClass(String str) {
        str.getClass();
        if (!str.equals("com.minigame.merge.miniapp.game.live.IGameLiveService")) {
            return null;
        }
        return GameLiveServiceImpl.class;
    }
}
