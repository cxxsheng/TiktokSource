package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.api.IHomeDataHandler;
import com.ss.android.ugc.aweme.homepage.tab.HomeDataHandlerImpl;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.IHandler;

/* renamed from: X.0iIu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241530iIu implements IHomeDataHandler {
    public static final C1241530iIu LIZIZ = new C1241530iIu();
    public final /* synthetic */ IHomeDataHandler LIZ;

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataHandler
    public final IHandler LIZ() {
        return this.LIZ.LIZ();
    }

    public C1241530iIu() {
        IHomeDataHandler iHomeDataHandlerLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomeDataHandler.class, false);
        if (serviceFromMap != null) {
            iHomeDataHandlerLIZIZ = (IHomeDataHandler) serviceFromMap;
        } else {
            iHomeDataHandlerLIZIZ = HomeDataHandlerImpl.LIZIZ();
        }
        this.LIZ = iHomeDataHandlerLIZIZ;
    }
}
