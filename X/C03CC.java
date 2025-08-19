package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.badge.DuxBadgeView;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemepaas_adapt.douyin.StoryFlowFlavorServiceImpl;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.IStoryFlowFlavorService;

/* renamed from: X.03CC, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03CC implements IStoryFlowFlavorService {
    public static final C03CC LIZIZ = new C03CC();
    public final /* synthetic */ IStoryFlowFlavorService LIZ;

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IStoryFlowFlavorService
    public final void LIZ(DuxBadgeView duxBadgeView) {
        this.LIZ.LIZ(duxBadgeView);
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IStoryFlowFlavorService
    public final String LIZIZ(FragmentActivity fragmentActivity) {
        return this.LIZ.LIZIZ(fragmentActivity);
    }

    public C03CC() {
        IStoryFlowFlavorService iStoryFlowFlavorServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IStoryFlowFlavorService.class, false);
        if (serviceFromMap != null) {
            iStoryFlowFlavorServiceLIZJ = (IStoryFlowFlavorService) serviceFromMap;
        } else {
            iStoryFlowFlavorServiceLIZJ = StoryFlowFlavorServiceImpl.LIZJ();
        }
        this.LIZ = iStoryFlowFlavorServiceLIZJ;
    }
}
