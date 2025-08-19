package X;

import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.aweme.learning.api.ILearningService;
import com.bytedance.ies.ugc.aweme.learning.service.LearningServiceDouyinImpl;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.lego.Lego;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AI0, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AI0 implements ILearningService {
    public static final C1AI0 LIZIZ = new C1AI0();
    public final /* synthetic */ ILearningService LIZ;

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public final void addLearningCacheTask(Lego.Transaction transaction) {
        this.LIZ.addLearningCacheTask(transaction);
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public final Fragment getFeedLearningFragment() {
        return this.LIZ.getFeedLearningFragment();
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public final AbsGlobalNitaView getFeedLearningFragmentNitaView() {
        return this.LIZ.getFeedLearningFragmentNitaView();
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public final Map<String, Object> getLearningCrossPlatformMethod(IESJsBridge iESJsBridge) {
        return this.LIZ.getLearningCrossPlatformMethod(iESJsBridge);
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public final C19258610Fx getRouteParams() {
        return this.LIZ.getRouteParams();
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public final void playVideoAndTriggerActivity(String str, long j) {
        this.LIZ.playVideoAndTriggerActivity(str, j);
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public final void setLoading(C1AIX vhContext) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.LIZ.setLoading(vhContext);
    }

    public C1AI0() {
        ILearningService iLearningServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILearningService.class, false);
        if (serviceFromMap != null) {
            iLearningServiceLIZ = (ILearningService) serviceFromMap;
        } else {
            iLearningServiceLIZ = LearningServiceDouyinImpl.LIZ();
        }
        this.LIZ = iLearningServiceLIZ;
    }
}
