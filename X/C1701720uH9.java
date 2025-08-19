package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IAnchorService;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.AnchorServiceImpl;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uH9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1701720uH9 implements IAnchorService {
    public static final C1701720uH9 LIZIZ = new C1701720uH9();
    public final /* synthetic */ IAnchorService LIZ;

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IAnchorService
    public final boolean LIZ(VideoItemParams videoItemParams, QUIModuleBusinessScene businessScene) {
        Intrinsics.checkNotNullParameter(businessScene, "businessScene");
        return this.LIZ.LIZ(videoItemParams, businessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IAnchorService
    public final void LIZIZ() {
        this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IAnchorService
    public final boolean LIZJ(QModel qModel) {
        return this.LIZ.LIZJ(qModel);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IAnchorService
    public final boolean LIZLLL(QModel qModel) {
        return this.LIZ.LIZLLL(qModel);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IAnchorService
    public final void LJ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ.LJ(scene);
    }

    public C1701720uH9() {
        IAnchorService iAnchorServiceLJFF;
        Lazy<AtomicBoolean> lazy = AnchorServiceImpl.LIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAnchorService.class, false);
        if (serviceFromMap != null) {
            iAnchorServiceLJFF = (IAnchorService) serviceFromMap;
        } else {
            iAnchorServiceLJFF = AnchorServiceImpl.LJFF();
        }
        this.LIZ = iAnchorServiceLJFF;
    }
}
