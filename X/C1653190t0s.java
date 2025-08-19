package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.interaction.api.comment.IInteractionCommentService;
import com.ss.android.ugc.aweme.interaction.comment.service.InteractionCommentServiceImpl;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;

/* renamed from: X.0t0s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1653190t0s implements IInteractionCommentService {
    public static final C1653190t0s LIZIZ = new C1653190t0s();
    public final /* synthetic */ IInteractionCommentService LIZ;

    @Override // com.ss.android.ugc.aweme.interaction.api.comment.IInteractionCommentService
    public final QUIModule LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.comment.IInteractionCommentService
    public final long LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.comment.IInteractionCommentService
    public final void LJFF(String str) {
        this.LIZ.LJFF(str);
    }

    public C1653190t0s() {
        IInteractionCommentService iInteractionCommentServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IInteractionCommentService.class, false);
        if (serviceFromMap != null) {
            iInteractionCommentServiceLIZJ = (IInteractionCommentService) serviceFromMap;
        } else {
            iInteractionCommentServiceLIZJ = InteractionCommentServiceImpl.LIZJ();
        }
        this.LIZ = iInteractionCommentServiceLIZJ;
    }
}
