package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.privacy.service.IPrivacyLocalizeService;
import com.ss.android.ugc.aweme.service.PrivacyLocalizeService;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.114I, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C114I implements IPrivacyLocalizeService {
    public static final C114I LIZIZ = new C114I();
    public final /* synthetic */ IPrivacyLocalizeService LIZ;

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyLocalizeService
    public final Map<String, List<String>> LIZ(List<String> uidList, C114J params) {
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        Intrinsics.checkNotNullParameter(params, "params");
        return this.LIZ.LIZ(uidList, params);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyLocalizeService
    public final boolean LIZIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.LIZ.LIZIZ(scene);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyLocalizeService
    public final void LIZJ(C114H struct) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        this.LIZ.LIZJ(struct);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyLocalizeService
    public final boolean LIZLLL(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.LIZ.LIZLLL(scene);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyLocalizeService
    public final void LJ(C114H struct) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        this.LIZ.LJ(struct);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyLocalizeService
    public final void LJFF(C114H struct) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        this.LIZ.LJFF(struct);
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyLocalizeService
    public final void LJI(C114H struct) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        this.LIZ.LJI(struct);
    }

    public C114I() {
        IPrivacyLocalizeService iPrivacyLocalizeServiceLJII;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPrivacyLocalizeService.class, false);
        if (serviceFromMap != null) {
            iPrivacyLocalizeServiceLJII = (IPrivacyLocalizeService) serviceFromMap;
        } else {
            iPrivacyLocalizeServiceLJII = PrivacyLocalizeService.LJII();
        }
        this.LIZ = iPrivacyLocalizeServiceLJII;
    }
}
