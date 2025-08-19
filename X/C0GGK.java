package X;

import com.ss.android.ugc.aweme.services.external.draft.IDraftDeleteService;
import com.ss.android.ugc.aweme.services.external.draft.IDraftQueryService;
import com.ss.android.ugc.aweme.services.external.draft.IDraftSaveService;
import com.ss.android.ugc.aweme.services.external.draft.IDraftService;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftDeleteService;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftQueryService;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService;

/* renamed from: X.0GGK, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GGK implements IDraftService {
    public static final C0GGK LIZ = new C0GGK();
    public static final DraftSaveService LIZIZ = DraftSaveService.LIZ;
    public static final DraftQueryService LIZJ = new DraftQueryService();
    public static final DraftDeleteService LIZLLL = DraftDeleteService.LIZ;

    @Override // com.ss.android.ugc.aweme.services.external.draft.IDraftService
    public final IDraftDeleteService getDeleteService() {
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.services.external.draft.IDraftService
    public final IDraftQueryService getQueryService() {
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.services.external.draft.IDraftService
    public final IDraftSaveService getSaveService() {
        return LIZIZ;
    }
}
