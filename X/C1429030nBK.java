package X;

import com.bytedance.android.live.broadcastgame.api.interactgame.IAudienceGameDataService;

/* renamed from: X.0nBK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1429030nBK extends C1460760o0V implements IAudienceGameDataService {
    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IAudienceGameDataService
    public long getCurrentGameId() {
        InterfaceC1162704Zy<C1464280o6B> interfaceC1162704ZyJl1;
        C1464280o6B value;
        C1929207aJ c1929207aJ = (C1929207aJ) C183P.LJ(C1929207aJ.class, "InteractGameContext");
        if (c1929207aJ != null && (interfaceC1162704ZyJl1 = c1929207aJ.jl1()) != null && (value = interfaceC1162704ZyJl1.getValue()) != null) {
            return value.LJIILL();
        }
        return 0L;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IAudienceGameDataService
    public String getCurrentGameName() {
        InterfaceC1162704Zy<C1464280o6B> interfaceC1162704ZyJl1;
        C1464280o6B value;
        String strLJIILLIIL;
        C1929207aJ c1929207aJ = (C1929207aJ) C183P.LJ(C1929207aJ.class, "InteractGameContext");
        if (c1929207aJ == null || (interfaceC1162704ZyJl1 = c1929207aJ.jl1()) == null || (value = interfaceC1162704ZyJl1.getValue()) == null || (strLJIILLIIL = value.LJIILLIIL()) == null) {
            return "";
        }
        return strLJIILLIIL;
    }
}
