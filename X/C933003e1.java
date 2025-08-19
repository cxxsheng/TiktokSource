package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemepaas_adapt.douyin.Story2FeedFlavorServiceImpl;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.IStory2FeedFlavorService;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03e1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C933003e1 implements IStory2FeedFlavorService {
    public static final C933003e1 LIZIZ = new C933003e1();
    public final /* synthetic */ IStory2FeedFlavorService LIZ;

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IStory2FeedFlavorService
    public final void addModulesForSlidesPhoto(List<QUIModule> modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        this.LIZ.addModulesForSlidesPhoto(modules);
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IStory2FeedFlavorService
    public final void addModulesForVideo(List<QUIModule> modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        this.LIZ.addModulesForVideo(modules);
    }

    public C933003e1() {
        IStory2FeedFlavorService iStory2FeedFlavorServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IStory2FeedFlavorService.class, false);
        if (serviceFromMap != null) {
            iStory2FeedFlavorServiceLIZ = (IStory2FeedFlavorService) serviceFromMap;
        } else {
            iStory2FeedFlavorServiceLIZ = Story2FeedFlavorServiceImpl.LIZ();
        }
        this.LIZ = iStory2FeedFlavorServiceLIZ;
    }
}
