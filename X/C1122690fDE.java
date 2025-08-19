package X;

import android.content.Context;
import android.net.Uri;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.goldbooster.preload.GoldBoosterPreloadServiceImpl;
import com.ss.android.ugc.aweme.goldbooster_api.preload.IGoldBoosterPreloadService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fDE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1122690fDE implements IGoldBoosterPreloadService {
    public static final C1122690fDE LIZIZ = new C1122690fDE();
    public final /* synthetic */ IGoldBoosterPreloadService LIZ;

    @Override // com.ss.android.ugc.aweme.goldbooster_api.preload.IGoldBoosterPreloadService
    public final String LIZ(String originSchema, String str) {
        Intrinsics.checkNotNullParameter(originSchema, "originSchema");
        return this.LIZ.LIZ(originSchema, str);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.preload.IGoldBoosterPreloadService
    public final int LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.preload.IGoldBoosterPreloadService
    public final void LIZJ(Context context, Uri uri, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ.LIZJ(context, uri, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.preload.IGoldBoosterPreloadService
    public final void LIZLLL(List<C5652022d> list) {
        this.LIZ.LIZLLL(list);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.preload.IGoldBoosterPreloadService
    public final void LJ() {
        this.LIZ.LJ();
    }

    public C1122690fDE() {
        IGoldBoosterPreloadService iGoldBoosterPreloadServiceLJFF;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGoldBoosterPreloadService.class, false);
        if (serviceFromMap != null) {
            iGoldBoosterPreloadServiceLJFF = (IGoldBoosterPreloadService) serviceFromMap;
        } else {
            iGoldBoosterPreloadServiceLJFF = GoldBoosterPreloadServiceImpl.LJFF();
        }
        this.LIZ = iGoldBoosterPreloadServiceLJFF;
    }
}
