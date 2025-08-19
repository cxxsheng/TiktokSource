package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareBigFontImpl;
import com.ss.android.ugc.aweme.share.service.IShareBigFontService;

/* renamed from: X.15k5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20647415k5 implements IShareBigFontService {
    public static final C20647415k5 LIZIZ = new C20647415k5();
    public final /* synthetic */ IShareBigFontService LIZ;

    @Override // com.ss.android.ugc.aweme.share.service.IShareBigFontService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareBigFontService
    public final boolean enable() {
        return this.LIZ.enable();
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareBigFontService
    public final boolean enableElderMode() {
        return this.LIZ.enableElderMode();
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareBigFontService
    public final float getBigFontScale() {
        return this.LIZ.getBigFontScale();
    }

    public C20647415k5() {
        IShareBigFontService iShareBigFontServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IShareBigFontService.class, false);
        if (serviceFromMap != null) {
            iShareBigFontServiceLIZIZ = (IShareBigFontService) serviceFromMap;
        } else {
            iShareBigFontServiceLIZIZ = ShareBigFontImpl.LIZIZ();
        }
        this.LIZ = iShareBigFontServiceLIZIZ;
    }
}
