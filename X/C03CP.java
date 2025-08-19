package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoCommentConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.awemepaas_adapt.douyin.Story2FeedInteractionFlavorServiceImpl;
import com.ss.android.ugc.aweme.interaction.awemepaas_adapt.service.IStory2FeedInteractionFlavorService;
import com.ss.android.ugc.aweme.interaction.waterfall.vm.Story2CommentPostViewModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03CP, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03CP implements IStory2FeedInteractionFlavorService {
    public static final C03CP LIZIZ = new C03CP();
    public final /* synthetic */ IStory2FeedInteractionFlavorService LIZ;

    @Override // com.ss.android.ugc.aweme.interaction.awemepaas_adapt.service.IStory2FeedInteractionFlavorService
    public final BravoCommentConfig LIZ(Aweme aweme, Story2CommentPostViewModel story2CommentPostViewModel) {
        return this.LIZ.LIZ(aweme, story2CommentPostViewModel);
    }

    @Override // com.ss.android.ugc.aweme.interaction.awemepaas_adapt.service.IStory2FeedInteractionFlavorService
    public final QIPresenter LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.interaction.awemepaas_adapt.service.IStory2FeedInteractionFlavorService
    public final void LIZJ(ArrayList<QUIModule> modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        this.LIZ.LIZJ(modules);
    }

    public C03CP() {
        IStory2FeedInteractionFlavorService iStory2FeedInteractionFlavorServiceLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IStory2FeedInteractionFlavorService.class, false);
        if (serviceFromMap != null) {
            iStory2FeedInteractionFlavorServiceLIZLLL = (IStory2FeedInteractionFlavorService) serviceFromMap;
        } else {
            iStory2FeedInteractionFlavorServiceLIZLLL = Story2FeedInteractionFlavorServiceImpl.LIZLLL();
        }
        this.LIZ = iStory2FeedInteractionFlavorServiceLIZLLL;
    }
}
