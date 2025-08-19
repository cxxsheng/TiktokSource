package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.main.screenburn.ScreenInBurnStrategyApiImpl;
import com.ss.android.ugc.aweme.main.screenburn.v5.IScreenInBurnStrategyApi;

/* renamed from: X.0XaX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C855540XaX implements IScreenInBurnStrategyApi {
    public static final C855540XaX LIZIZ = new C855540XaX();
    public final /* synthetic */ IScreenInBurnStrategyApi LIZ;

    @Override // com.ss.android.ugc.aweme.main.screenburn.v5.IScreenInBurnStrategyApi
    public final float LIZ() {
        return this.LIZ.LIZ();
    }

    public C855540XaX() {
        IScreenInBurnStrategyApi iScreenInBurnStrategyApiLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IScreenInBurnStrategyApi.class, false);
        if (serviceFromMap != null) {
            iScreenInBurnStrategyApiLIZIZ = (IScreenInBurnStrategyApi) serviceFromMap;
        } else {
            iScreenInBurnStrategyApiLIZIZ = ScreenInBurnStrategyApiImpl.LIZIZ();
        }
        this.LIZ = iScreenInBurnStrategyApiLIZIZ;
    }
}
