package X;

import android.os.Bundle;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.service.IDuoshanMobService;
import com.ss.android.ugc.aweme.service.defaultimpl.DuoshanMobServiceDefaultImpl;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CYZ, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1CYZ implements IDuoshanMobService {
    public static final C1CYZ LIZIZ = new C1CYZ();
    public final /* synthetic */ IDuoshanMobService LIZ;

    @Override // com.ss.android.ugc.aweme.service.IDuoshanMobService
    public final Map<String, String> LIZ(Bundle bundle) {
        return this.LIZ.LIZ(bundle);
    }

    @Override // com.ss.android.ugc.aweme.service.IDuoshanMobService
    public final void LIZIZ(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ.LIZIZ(aweme, eventType);
    }

    @Override // com.ss.android.ugc.aweme.service.IDuoshanMobService
    public final void LIZJ(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ.LIZJ(aweme, eventType);
    }

    @Override // com.ss.android.ugc.aweme.service.IDuoshanMobService
    public final void LIZLLL() {
        this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.service.IDuoshanMobService
    public final String LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.service.IDuoshanMobService
    public final void LJFF(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ.LJFF(map);
    }

    @Override // com.ss.android.ugc.aweme.service.IDuoshanMobService
    public final Integer getFollowFromType(String str) {
        return this.LIZ.getFollowFromType(str);
    }

    public C1CYZ() {
        IDuoshanMobService iDuoshanMobServiceLJI;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDuoshanMobService.class, false);
        if (serviceFromMap != null) {
            iDuoshanMobServiceLJI = (IDuoshanMobService) serviceFromMap;
        } else {
            iDuoshanMobServiceLJI = DuoshanMobServiceDefaultImpl.LJI();
        }
        this.LIZ = iDuoshanMobServiceLJI;
    }
}
